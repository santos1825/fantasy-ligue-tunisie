package tn.fpl.player;

import jakarta.persistence.*;

@Entity
public class Club {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
    String name;
}
