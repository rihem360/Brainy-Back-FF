package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface NotificationRepo extends JpaRepository<Notification, Long> {
@Query("SELECT n FROM Notification n WHERE n.user.clientId = ?1")
    Collection<Notification> findAllByUserId(long id_client);

    void deleteByIdInvitation(Long id);
}
