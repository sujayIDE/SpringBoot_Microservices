package in.ashokit.service;

import in.ashokit.entity.MessageEntity;
import in.ashokit.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    // Save WhatsApp message
    public MessageEntity saveMessage(MessageEntity message) {
        return messageRepository.save(message);
    }

    // Get all messages
    public List<MessageEntity> getAllMessages() {
        return messageRepository.findAll();
    }

    // Get message by ID
    public Optional<MessageEntity> getMessageById(Long id) {
        return messageRepository.findById(id);
    }
}
