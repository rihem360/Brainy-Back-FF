package com.Backend.Net4Molly.Repository;
import com.Backend.Net4Molly.models.ImageProfil;
import com.Backend.Net4Molly.models.Post;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ImageRepository extends JpaRepository<ImageProfil, Long> {
    @Transactional
    @Query("SELECT i FROM ImageProfil i WHERE i.user.clientId = ?1")
    ImageProfil findImageProfileclientId(long id );
    void deleteByName(String name);
    @Query("SELECT i FROM ImageProfil i WHERE i.user.clientId = ?1")
    Optional<ImageProfil> findByclientid(long id);
//@Query("SELECT i FROM ImageProfil i WHERE i.post.id = ?1")
//    List<ImageProfil> findAllByPost(long id);
//@Query("SELECT i FROM ImageProfil i WHERE i.post.id = ?1")
//Post findByPost(long id);

}
