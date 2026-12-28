package tn.fpl.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Point d'entrée du discovery-service. */
@SpringBootApplication
@org.springframework.cloud.netflix.eureka.server.EnableEurekaServer
public class DiscoveryApplication {
    public static void main(String[] args) { SpringApplication.run(DiscoveryApplication.class, args); }
}
