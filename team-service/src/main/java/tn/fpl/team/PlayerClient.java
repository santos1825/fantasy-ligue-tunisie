package tn.fpl.team;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/** Communication SYNCHRONE vers player-service (nom résolu par Eureka). */
@FeignClient(name = "player-service")
public interface PlayerClient {
    @GetMapping("/api/players/{id}")
    Dtos.PlayerInfo get(@PathVariable("id") Long id);
}
