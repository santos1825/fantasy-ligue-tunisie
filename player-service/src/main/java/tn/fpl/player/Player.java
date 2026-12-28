package tn.fpl.player;

import jakarta.persistence.*;

@Entity
public class Player {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
    String name;
    String poste;   // GK, DEF, MID, FWD
    double price;   // en millions
    int points;
    @ManyToOne(optional = false) Club club;
}
