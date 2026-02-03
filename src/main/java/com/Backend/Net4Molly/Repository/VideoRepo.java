package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VideoRepo extends JpaRepository<Video, Long> {

}
