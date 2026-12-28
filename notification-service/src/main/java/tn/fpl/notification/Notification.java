package tn.fpl.notification;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    public String owner;
    public String message;
    public LocalDateTime createdAt = LocalDateTime.now();
}
