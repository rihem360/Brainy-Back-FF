package com.Backend.Net4Molly.models.Message;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class Message {
    @Id
    @GeneratedValue
    private long id;
    private String senderName;
    private String targetUserName;
    private String message;
    private String date;

}
