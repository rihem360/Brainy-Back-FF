package com.Backend.Net4Molly.Repository;
import com.Backend.Net4Molly.models.Reaction;
import com.Backend.Net4Molly.models.ReactionId;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
@Repository
public interface ReactionsRepo extends JpaRepository<Reaction, ReactionId> {
    int countAllByPost_Id(long id);
    @Query("SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END FROM Reaction r WHERE r.post.id = ?1 AND r.user.clientId = ?2")
    boolean existsByPost_IdAndUser_Id(long idPost, long idClient);
    @Transactional
    @Modifying
    @Query("DELETE FROM Reaction r WHERE r.post.id = ?1 AND r.user.clientId = ?2")
    void deleteByPost_IdAndUser_Id(long idPost, long idClient);





}
