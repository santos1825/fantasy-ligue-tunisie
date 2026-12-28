package tn.fpl.notification;

import java.util.List;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
public class NotificationController {
    public record TeamEvent(String owner, String teamName) {}
    private final NotificationRepository repo;
    NotificationController(NotificationRepository repo) { this.repo = repo; }

    /** Consommateur RabbitMQ : crée une notification persistée en base. */
    @RabbitListener(queues = "team.created")
    void onTeamCreated(TeamEvent event) {
        var n = new Notification();
        n.owner = event.owner();
        n.message = "Bienvenue ! Votre équipe « " + event.teamName() + " » est créée.";
        repo.save(n);
    }

    @GetMapping("/api/notifications")
    List<Notification> mine(@AuthenticationPrincipal Jwt jwt) { return repo.findByOwner(jwt.getClaimAsString("preferred_username")); }
}
