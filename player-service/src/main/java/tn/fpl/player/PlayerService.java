package tn.fpl.player;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/** Couche métier : manipule les entités et retourne des DTO. */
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
    private Player find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable"));
    }
}
