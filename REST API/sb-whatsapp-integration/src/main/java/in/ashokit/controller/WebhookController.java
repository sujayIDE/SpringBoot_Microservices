
package in.ashokit.controller;

import in.ashokit.entity.MessageEntity;
import in.ashokit.service.MessageService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhook")
public class WebhookController {

    private final MessageService messageService;

    public WebhookController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping("/whatsapp")
    public ResponseEntity<String> receiveMessage(
            @RequestBody MessageEntity message) {

        System.out.println("========== RECEIVED MESSAGE ==========");
        System.out.println("Sender: " + message.getSenderPhone());
        System.out.println("Receiver: " + message.getReceiverPhone());
        System.out.println("Message: " + message.getMessage());
        System.out.println("Time: " + message.getMessageTime());
        System.out.println("Type: " + message.getMessageType());
        System.out.println("Status: " + message.getStatus());

        messageService.saveMessage(message);

        return ResponseEntity.ok("Message received successfully");
    }
}
