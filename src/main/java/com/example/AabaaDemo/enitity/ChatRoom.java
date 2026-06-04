package com.example.AabaaDemo.enitity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chat_rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sender_user_id")
    private String senderUserId;

    @Column(name = "receiver_user_id")
    private String receiverUserId;

    @Column(name = "channel_name", unique = true)
    private String channelName;
}