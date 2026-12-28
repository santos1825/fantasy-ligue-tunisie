package tn.fpl.notification;

public interface NotificationRepository extends org.springframework.data.jpa.repository.JpaRepository<Notification, Long> {
    java.util.List<Notification> findByOwner(String owner);
}
