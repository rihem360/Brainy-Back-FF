package com.Backend.Net4Molly.Repository;
import com.Backend.Net4Molly.models.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface CommentsRepository extends JpaRepository<Comments,Long> {

    @Query("SELECT c FROM Comments c WHERE c.post.id = ?1")
    List<Comments> findAllByPostId(Long id);





}
