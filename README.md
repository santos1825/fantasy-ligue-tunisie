# Fantasy League (Spring Boot 4.2.0, Spring Cloud 2026.0.0, Java 25)
1. `docker compose up -d`
2. Lancer dans cet ordre : discovery, config, gateway, player, team, notification
   (`mvn -pl discovery-service spring-boot:run`, etc., un terminal par service)
3. Ouvrir http://localhost:8080 (player/player123 ou admin/admin123)
4. Ou tester avec `test.http` (extension REST Client de VS Code)

Inscription : http://localhost:8180/realms/fpl/account (lien « Register »)
