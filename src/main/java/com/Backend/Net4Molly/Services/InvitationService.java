package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.ClientRepository;
import com.Backend.Net4Molly.Repository.FriendsListRepository;
import com.Backend.Net4Molly.Repository.InvitationRepository;
import com.Backend.Net4Molly.models.FriendsList;
import com.Backend.Net4Molly.models.FriendsListId;
import com.Backend.Net4Molly.models.Invitation;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InvitationService {
    private final InvitationRepository invitationRepository ;
    private final FriendsListRepository friendsListRepository ;
    private final ClientRepository clientRepository ;
    private final NotificationService notificationService ;

    public void sendInvitation(Long id, Long friendId){
        User sender = clientRepository.findById(id).get() ;
        User receiver = clientRepository.findById(friendId).get() ;
        if(invitationRepository.findBySenderIdAndReceiverId(id,friendId).isPresent()
                || friendsListRepository.findById(new FriendsListId(sender,receiver)).isPresent()
                || friendsListRepository.findById(new FriendsListId(receiver,sender)).isPresent()
        ){
            throw new IllegalStateException("You already sent an invitation to this user");
        }
        Invitation invitation = Invitation.builder()
                .senderId(sender)
                .receiverId(receiver)
                .status("pending")
                .build() ;
        invitationRepository.save(invitation) ;
        notificationService.addNotificationFriendRequest(id,friendId,invitation.getId());
    }
    @Transactional
    public void acceptInvitation(Long idInvitation){
        Invitation invitation = invitationRepository.findById(idInvitation).get() ;
      FriendsList friendsList = FriendsList.builder()
                .user(invitation.getSenderId())
                .friend(invitation.getReceiverId())
                .date(LocalDateTime.now().toString())
                .build() ;
        friendsListRepository.save(friendsList);
        invitationRepository.deleteById(idInvitation);
        notificationService.deleteNotificationByIdInvitation(invitation.getId());

    }
    @Transactional
    public void declineInvitation(Long idInvitation){
        invitationRepository.deleteById(idInvitation);
    }
@Transactional
    public void deleteInvitation(Long idInvitation) {
        invitationRepository.deleteById(idInvitation);
    }
}
