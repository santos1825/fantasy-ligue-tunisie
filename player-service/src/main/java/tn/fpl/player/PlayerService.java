package tn.fpl.player;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class PlayerService {
    private final PlayerRepository repo;
    PlayerService(PlayerRepository repo) { this.repo = repo; }

    public List<PlayerDto> all() { return repo.findAll().stream().map(PlayerDto::of).toList(); }
    public PlayerDto one(Long id) { return PlayerDto.of(find(id)); }

    /** Ajoute les points d'une journée (action réservée à l'admin). */
    public PlayerDto addPoints(Long id, int points) {
        Player p = find(id);
        p.points += points;
        return PlayerDto.of(repo.save(p));
    }
    public List<PlayerDto> gameweek() {
        var random = java.util.concurrent.ThreadLocalRandom.current();
        var players = repo.findAll();
        for (Player p : players) {
            int butPoints = p.poste.equals("FWD") ? 4 : p.poste.equals("MID") ? 5 : 6;
            int buts = random.nextInt(10) < 7 ? 0 : 1;
            int passes = random.nextInt(10) < 7 ? 0 : 1;
            p.points += 2 + buts * butPoints + passes * 3; // 2 = présence
        }
        return repo.saveAll(players).stream().map(PlayerDto::of).toList();
    }
    private Player find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable"));
    }
}
