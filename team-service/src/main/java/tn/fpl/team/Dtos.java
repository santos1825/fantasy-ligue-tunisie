package tn.fpl.team;

import java.util.List;

public final class Dtos {
    public record TeamRequest(String name, List<Long> playerIds, Long captainId) {}
    public record PlayerInfo(Long id, String name, String poste, double price, int points, String club) {}
    public record TeamView(Long id, String name, String owner, Long captainId, int totalPoints, List<PlayerInfo> players) {}
    public record TeamEvent(String owner, String teamName) {}
}
