package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.FriendsListService;
import com.Backend.Net4Molly.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/friendsList")
@CrossOrigin
@RequiredArgsConstructor
public class FriendsListController {
    private final FriendsListService friendsListService ;

    @GetMapping("/getFriendsList/{id}")
    public ResponseEntity<Collection<User>> getFriendsList(@PathVariable Long id){
        return ResponseEntity.ok(friendsListService.getFriendsList(id));
        }
        @GetMapping("/getAllNamesOfFriends/{id}")
        public ResponseEntity<Collection<String>> getAllNamesOfFriends(@PathVariable Long id){
            return ResponseEntity.ok(friendsListService.getAllNamesOfFriends(id));
        }
}
