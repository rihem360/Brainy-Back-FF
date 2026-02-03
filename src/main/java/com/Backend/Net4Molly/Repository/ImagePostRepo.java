package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.ImagePost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface ImagePostRepo extends JpaRepository<ImagePost, Long> {
    List<ImagePost> findAll();
}
