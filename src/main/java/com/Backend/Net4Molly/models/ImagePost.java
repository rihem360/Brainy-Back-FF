package com.Backend.Net4Molly.models;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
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
public class ImagePost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Lob
    @JsonSubTypes.Type(value = byte[].class, name = "byte[]")
    private byte[] imageData;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Post_id", referencedColumnName = "id")
    @JsonBackReference
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private Post post ;

    public ImagePost(byte[] imageData){
        this.imageData = imageData;
    }
    public ImagePost(byte[] imageData, Post post){
        this.imageData = imageData;
        this.post = post;
    }


}
