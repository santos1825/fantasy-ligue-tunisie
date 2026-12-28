package tn.fpl.team;

public interface TeamRepository extends org.springframework.data.jpa.repository.JpaRepository<FantasyTeam, Long> {
    java.util.Optional<FantasyTeam> findByOwner(String owner);
    boolean existsByOwner(String owner);
}
