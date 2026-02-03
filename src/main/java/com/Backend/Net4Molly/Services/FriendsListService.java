package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.FriendsListRepository;
import com.Backend.Net4Molly.models.FriendsList;
import com.Backend.Net4Molly.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendsListService {
    private final FriendsListRepository friendsListRepository ;

    public Collection<User> getFriendsList(Long id){
        return friendsListRepository.getFriendsList(id);
    }

    public List<String> getAllNamesOfFriends(Long id) {
        return friendsListRepository.getAllNamesOfFriends(id);
    }


}
