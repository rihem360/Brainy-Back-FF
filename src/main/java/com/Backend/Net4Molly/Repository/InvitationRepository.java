package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Invitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InvitationRepository extends JpaRepository<Invitation, Long> {

@Query("SELECT i FROM Invitation i WHERE i.senderId.clientId = ?1 AND i.receiverId.clientId = ?2")
    Optional<Object> findBySenderIdAndReceiverId(Long id, Long friendId);
}
