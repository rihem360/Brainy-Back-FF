package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
@Repository
public interface PostRepository  extends JpaRepository<Post, Long> {
    @Query("SELECT p FROM Post p WHERE p.user.clientId = ?1")
    List<Post> findAllByClientId(Long id);
    Post findPostById(Long id);
    @Query("SELECT p FROM Post p WHERE p.type = ?1")
    Collection<Post> findAllByType(String post);
    @Query("SELECT p FROM Post p WHERE p.categorie = ?1 AND (p.isExpired = false OR p.isExpired = null)")
    List<Post> findAllByCategorie(String categorie);
    @Query("SELECT p FROM Post p WHERE p.categorie = ?1 AND p.type = ?2")
    int getNumberOfPosts();
    @Query("SELECT Count(*)  FROM Post p WHERE p.type = ?1")
    int getNumberOfPostsByType(String post);
    //get most reacted posts
    @Query("SELECT p FROM Post p JOIN p.reactions r GROUP BY p.id ORDER BY COUNT(r) DESC")
    List<Post> getMostReactedPosts();
    @Query("SELECT p FROM Post p JOIN p.comments c GROUP BY p.id ORDER BY COUNT(c) DESC")
    List<Post> findMostCommentedPosts();
    @Query("SELECT p FROM Post p JOIN p.participants pt GROUP BY p.id ORDER BY COUNT(pt) DESC")
    List<Post> findMostParticipatedCourses();
    @Query("SELECT p FROM Post p JOIN p.user user Group BY user.clientId ORDER BY COUNT(p) DESC ")
    List<User> findUsersByTheirNumberOfPosts();}
