package com.Backend.Net4Molly.models;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageProfil  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type;
    @OneToOne
    @JoinColumn(name = "client_id")
    @JsonIgnore
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;
    @Lob
    private byte[] imageData;

    public ImageProfil(long id ,String name, String type, byte[] imageData) {
        this.id = id ;
        this.name = name;
        this.type = type;
        this.imageData = imageData;
    }
    public ImageProfil(String name, String type, byte[] imageData, User user) {
        this.name = name;
        this.type = type;
        this.imageData = imageData;
        this.user = user ;
    }
    public ImageProfil(String name, String type, byte[] imageData) {
        this.name = name;
        this.type = type;
        this.imageData = imageData;

    }
}
