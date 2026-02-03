package com.Backend.Net4Molly.Repository;

import com.Backend.Net4Molly.models.FriendsList;
import com.Backend.Net4Molly.models.FriendsListId;
import com.Backend.Net4Molly.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface FriendsListRepository extends JpaRepository<FriendsList, FriendsListId> {
    @Query("SELECT f.friend FROM FriendsList f WHERE f.user.clientId = ?1")
    Collection<User> getFriendsList(Long id);
    @Query("SELECT f.friend.email FROM FriendsList f WHERE f.user.clientId = ?1")
    List<String> getAllNamesOfFriends(Long id);
    }
