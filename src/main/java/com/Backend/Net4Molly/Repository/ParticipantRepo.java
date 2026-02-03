package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Participant;
import com.Backend.Net4Molly.models.ReactionId;
import com.Backend.Net4Molly.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipantRepo extends JpaRepository<Participant, ReactionId> {
@Query("select u.firstName from Participant p join p.user u where p.post.id = ?1")
    List<String> getAllUsernameByPostId(long postId);
@Query("delete  from Participant p where p.post.id = ?1")
    void deleteAllByPostId(Long postId);
@Query("select p from Participant p where p.post.id = ?1")
    List<Participant> findByPostId(Long id);
//getAll participant by post id
    @Query("select p.user from Participant p where p.post.id = ?1")
    List<User> getAllByPostId(Long idCourse);
}
