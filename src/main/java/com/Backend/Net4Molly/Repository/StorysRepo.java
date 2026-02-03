package com.Backend.Net4Molly.Repository;
import com.Backend.Net4Molly.models.Storys;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface StorysRepo extends JpaRepository<Storys, Long> {
    @Transactional
    @Modifying
    @Query("delete from Storys s where s.dateTime < ?1")
    void deleteAllByDateTimeBefore(LocalDateTime minusDays);
    @Query("select s from Storys s where s.user.clientId = ?1")
    List<Storys> findAllByUserId(Long id);

@Query("select s from Storys s where s.dateTime < ?1")
    List<Storys> findByExpirationTimeBefore(LocalDateTime now);
@Query("select s from Storys s where s.user.clientId = ?1")
    Storys findByUserId(Long idStory);
@Query("select s from Storys s where s.user.clientId = ?1")
    Optional<Storys> getStorysByIdClient(long id);
}
