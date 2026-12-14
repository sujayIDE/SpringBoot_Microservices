package in.ashokit.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "whatsapp_messages")
@Data
public class MessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderPhone;

    private String receiverPhone;

    @Column(columnDefinition = "TEXT")
    private String message;

    private LocalDateTime messageTime;

    private String messageType;

    private String status;
}