package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface ReclamationRepo extends JpaRepository<Reclamation, Long> {
    @Query("SELECT r FROM Reclamation r WHERE r.user.clientId = ?1")
    Collection<Reclamation> findByUserId(long id);
    @Query("SELECT r FROM Reclamation r WHERE r.status = false ")
    List<Reclamation> findAllByStatus();
}
