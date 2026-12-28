package tn.fpl.team;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class FantasyTeam {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
    String name;
    String owner;     // utilisateur Keycloak
    Long captainId;   // ses points comptent double
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "team_player", joinColumns = @JoinColumn(name = "team_id"))
    @Column(name = "player_id")
    List<Long> playerIds;
}
