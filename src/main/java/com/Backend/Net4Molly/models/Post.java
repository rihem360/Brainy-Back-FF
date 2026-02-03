package com.Backend.Net4Molly.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.Collection;
import java.util.List;
@Entity
public class Post  {
  public Post(){}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    private String type ;
    private String label ;
    private String date_publication ;
    private String content ;
    private String categorie ;
    @Column(nullable = true)
    private boolean isExpired;

    public Post(long id, String type, String label, String date_publication, String content, String categorie, boolean isExpired, User user, Collection<Comments> comments, Collection<Reaction> reactions, @Nullable Collection<ImagePost> imagePost, Collection<Participant> participants) {
        this.id = id;
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.categorie = categorie;
        this.isExpired = isExpired;
        this.user = user;
        this.comments = comments;
        this.reactions = reactions;
        this.imagePost = imagePost;
        this.participants = participants;
    }

    public boolean isExpired() {
        return isExpired;
    }

    public void setExpired(boolean expired) {
        isExpired = expired;
    }

    public String getCategorie() {
        return categorie;
    }
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
    public Post(long id, String type, String label, String date_publication, String content, String categorie, User user, Collection<Comments> comments, Collection<Reaction> reactions, Collection<ImagePost> imagePost, Collection<Video> video, Collection<Participant> participants) {
        this.id = id;
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.categorie = categorie;
        this.user = user;
        this.comments = comments;
        this.reactions = reactions;
        this.imagePost = imagePost;
        this.video = video;
        this.participants = participants;
    }

    public Post(String type, String label, String date_publication, String content, String categorie, User user, Collection<Comments> comments, Collection<Reaction> reactions, Collection<ImagePost> imagePost, Collection<Video> video, Collection<Participant> participants) {
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.categorie = categorie;
        this.user = user;
        this.comments = comments;
        this.reactions = reactions;
        this.imagePost = imagePost;
        this.video = video;
        this.participants = participants;
    }

    public void setComments(Collection<Comments> comments) {
        this.comments = comments;
    }

    public void setReactions(Collection<Reaction> reactions) {
        this.reactions = reactions;
    }

    public void setImagePost(@Nullable Collection<ImagePost> imagePost) {
        this.imagePost = imagePost;
    }

    public void setVideo(@Nullable Collection<Video> video) {
        this.video = video;
    }

    public void setParticipants(Collection<Participant> participants) {
        this.participants = participants;
    }

    @ManyToOne
    @JoinColumn(name = "clientId", referencedColumnName = "clientId")
    @JsonManagedReference
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user ;

    public Collection<Reaction> getReactions() {
        return reactions;
    }

    @Nullable
    public Collection<ImagePost> getImagePost() {
        return imagePost;
    }

    @Nullable
    public Collection<Video> getVideo() {
        return video;
    }

    public Collection<Participant> getParticipants() {
        return participants;
    }

    @OneToMany(mappedBy = "post")
    @JsonManagedReference
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Collection<Comments> comments ;
    @OneToMany(mappedBy = "post",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JsonManagedReference
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private Collection<Reaction> reactions ;
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "post")
    @JsonManagedReference
    @Nullable
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Collection<ImagePost> imagePost ;
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "post")
    @Nullable
    @JsonManagedReference
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Collection<Video> video;

    @OneToMany(mappedBy = "post")
    @JsonManagedReference
    @JsonIgnore
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Collection<Participant> participants;


    public Post(String type, String label, String date_publication, String content, User user, Collection<Comments> comments, Collection<Reaction> reactions, Collection<ImagePost> imagePost, Collection<Video> video) {
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.user = user;
        this.comments = comments;
        this.reactions = reactions;
        this.imagePost = imagePost;
        this.video = video;
    }
    public Post(String type, String label, String date_publication, String content, List<Comments> comments, User user, Collection<ImagePost> image) {
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.comments = comments;
        this.user = user;
        this.imagePost = image;
    }
    public Post(long id, String type, String label, String date_publication, String content, List<Comments> comments, User user, List<ImagePost> image) {
        this.id = id;
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.comments = comments;
        this.user = user;
        this.imagePost = image;
    }
    public Post(String type, String label, String date_publication, String content, List<ImagePost> image, List<Comments> comments, User user) {
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.imagePost = image;
        this.comments = comments;
        this.user = user;
    }
    public Post(long id, String type, String label, String date_publication, String content, List<ImagePost> image, List<Comments> comments, User user) {
        this.id = id;
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.imagePost = image;
        this.comments = comments;
        this.user = user;
    }
    public Post(String type, String label, String date_publication, String content, User user, Collection<Comments> comments, Collection<Reaction> reactions, Collection<ImagePost> imagePost) {
        this.type = type;
        this.label = label;
        this.date_publication = date_publication;
        this.content = content;
        this.user = user;
        this.comments = comments;
        this.reactions = reactions;
        this.imagePost = imagePost;
    }
    public void setId(long id) {
        this.id = id;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    public void setDate_publication(String date_publication) {
        this.date_publication = date_publication;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public void setComments(List<Comments> comments) {
        this.comments = comments;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public long getId() {
        return id;
    }
    public String getType() {
        return type;
    }
    public String getLabel() {
        return label;
    }
    public String getDate_publication() {
        return date_publication;
    }
    public String getContent() {
        return content;
    }
    public Collection<Comments> getComments() {
        return comments;
    }
    public User getUser() {
        return user;
    }
}
