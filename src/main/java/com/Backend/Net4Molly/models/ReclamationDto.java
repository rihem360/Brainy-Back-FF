package com.Backend.Net4Molly.models;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public  class ReclamationDto {
    private String description;
    private LocalDateTime date_reclamation;
    private long id_post;
    private long id_client;
}
