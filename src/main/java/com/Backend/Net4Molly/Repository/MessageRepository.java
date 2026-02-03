package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Message.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message,Long> {
@Query("SELECT m FROM Message m WHERE (m.senderName = ?1 AND m.targetUserName = ?2) OR (m.senderName = ?2 AND m.targetUserName = ?1 ) ORDER BY m.id ASC")
    List<Message> findAllBySenderNameAndTargetUserName(String senderName, String targetUserName);
}
