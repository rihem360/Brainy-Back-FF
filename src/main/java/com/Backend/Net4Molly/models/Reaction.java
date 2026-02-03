package com.Backend.Net4Molly.models;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "reacts")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@IdClass(ReactionId.class)
public class Reaction {
      @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Post_id", referencedColumnName = "id")
    @JsonBackReference
    private Post post ;

      private String date ;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "clientId")
    private User user ;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPost(Post postById) {
       this.post = postById;
    }

   public void setUser(User clientById) {
        this.user = clientById;
   }
}
