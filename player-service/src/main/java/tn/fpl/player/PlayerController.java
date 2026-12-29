package tn.fpl.player;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerService service;
    PlayerController(PlayerService service) { this.service = service; }
    @PostMapping("/gameweek")
    List<PlayerDto> gameweek() { return service.gameweek(); }
    @GetMapping List<PlayerDto> all() { return service.all(); }
    @GetMapping("/{id}") PlayerDto one(@PathVariable("id") Long id) { return service.one(id); }
    @PutMapping("/{id}/points")
    PlayerDto points(@PathVariable("id") Long id, @RequestParam("value") int value) { return service.addPoints(id, value); }
}
