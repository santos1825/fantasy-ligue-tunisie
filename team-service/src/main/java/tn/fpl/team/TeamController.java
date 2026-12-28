package tn.fpl.team;

import feign.FeignException;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
    private static final double BUDGET = 45.0;
    private final TeamRepository repo;
    private final PlayerClient players;
    private final RabbitTemplate rabbit;
    TeamController(TeamRepository repo, PlayerClient players, RabbitTemplate rabbit) {
        this.repo = repo; this.players = players; this.rabbit = rabbit;
    }

    /** Règles : 5 joueurs distincts, 1 gardien, 2 max par club, budget 45 M, capitaine dans l'équipe. */
    @RequestMapping(method = {RequestMethod.POST, RequestMethod.PUT}) // PUT = transferts
    Dtos.TeamView create(@RequestBody Dtos.TeamRequest r, @AuthenticationPrincipal Jwt jwt) {
        String owner = jwt.getClaimAsString("preferred_username");
        var existing = repo.findByOwner(owner);
        check(r.name() != null && !r.name().isBlank(), "Nom obligatoire");
        check(r.playerIds() != null && r.playerIds().size() == 5 && new HashSet<>(r.playerIds()).size() == 5, "Il faut 5 joueurs distincts");
        check(r.playerIds().contains(r.captainId()), "Le capitaine doit être dans l'équipe");
        var squad = r.playerIds().stream().map(this::fetch).toList();
        check(squad.stream().filter(p -> p.poste().equals("GK")).count() == 1, "Il faut exactement 1 gardien");
        check(squad.stream().collect(Collectors.groupingBy(Dtos.PlayerInfo::club, Collectors.counting()))
                .values().stream().allMatch(n -> n <= 2), "Maximum 2 joueurs par club");
        check(squad.stream().mapToDouble(Dtos.PlayerInfo::price).sum() <= BUDGET, "Budget dépassé");

        var team = existing.orElseGet(FantasyTeam::new);
        team.name = r.name(); team.owner = owner; team.captainId = r.captainId(); team.playerIds = new ArrayList<>(r.playerIds());
        repo.save(team);
        // Communication ASYNCHRONE : team-service est le producteur
        if (existing.isEmpty()) rabbit.convertAndSend("team.created", new Dtos.TeamEvent(owner, team.name));
        return view(team);
    }

    /** Classement général. */
    @GetMapping("/ranking")
    List<Dtos.TeamView> ranking() {
        return repo.findAll().stream().map(this::view)
                .sorted(Comparator.comparingInt(Dtos.TeamView::totalPoints).reversed()).toList();
    }

    private Dtos.TeamView view(FantasyTeam t) {
        var squad = t.playerIds.stream().map(this::fetch).toList();
        int total = squad.stream().mapToInt(p -> p.id().equals(t.captainId) ? 2 * p.points() : p.points()).sum();
        return new Dtos.TeamView(t.id, t.name, t.owner, t.captainId, total, squad);
    }
    private Dtos.PlayerInfo fetch(Long id) {
        try { return players.get(id); }
        catch (FeignException.NotFound e) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Joueur inexistant : " + id); }
    }
    private void check(boolean ok, String message) {
        if (!ok) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
