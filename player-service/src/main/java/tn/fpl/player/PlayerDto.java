package tn.fpl.player;

/** DTO exposé par l'API : l'entité JPA ne sort jamais du service. */
public record PlayerDto(Long id, String name, String poste, double price, int points, String club) {
    static PlayerDto of(Player p) { return new PlayerDto(p.id, p.name, p.poste, p.price, p.points, p.club.name); }
}
