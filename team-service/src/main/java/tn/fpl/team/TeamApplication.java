package tn.fpl.team;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Point d'entrée du team-service. */
@SpringBootApplication
@org.springframework.cloud.openfeign.EnableFeignClients
public class TeamApplication {
    public static void main(String[] args) { SpringApplication.run(TeamApplication.class, args); }
}
