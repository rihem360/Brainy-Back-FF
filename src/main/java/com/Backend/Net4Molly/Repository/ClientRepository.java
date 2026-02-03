package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<User, Long> {

    User findClientByclientId(Long id);
    User findByEmail(String email);
  void deleteClientByClientId(Long id)  ;

  User findByPhoneNumber(String phoneNumber) ;
  List<User> findAllByFirstName(String firstName);

    @Query(value = "SELECT COUNT(*) FROM client", nativeQuery = true)
    int getNumberOfUsers();
@Query(value = "SELECT * FROM client WHERE first_name = ?1 AND last_name = ?2", nativeQuery = true)
    User findUserByFirstNameAndLastName(String firstName, String lastName);

}
