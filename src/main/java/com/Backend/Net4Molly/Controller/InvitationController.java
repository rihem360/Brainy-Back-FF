package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.InvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invitation")
@CrossOrigin
@RequiredArgsConstructor
public class InvitationController {
    private final InvitationService invitationService ;
    @PostMapping("/sendInvitation/{id}/{friendId}")
    public void sendInvitation(@PathVariable Long id,
                               @PathVariable Long friendId){
        invitationService.sendInvitation(id, friendId);
    }
    @PutMapping("/acceptInvitation/{idInvitation}")
    public void acceptInvitation(@PathVariable Long idInvitation){
        invitationService.acceptInvitation(idInvitation);
    }
    @DeleteMapping("/declineInvitation/{idInvitation}")
    public void declineInvitation(@PathVariable Long idInvitation){
        invitationService.declineInvitation(idInvitation);
    }

    @DeleteMapping("/deleteInvitation/{idInvitation}")
    public void deleteInvitation(@PathVariable Long idInvitation){
        invitationService.deleteInvitation(idInvitation);
    }



}
