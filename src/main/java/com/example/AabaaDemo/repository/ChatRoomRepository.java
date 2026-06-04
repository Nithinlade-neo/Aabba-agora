package com.example.AabaaDemo.repository;



import com.example.AabaaDemo.enitity.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChatRoomRepository
        extends JpaRepository<ChatRoom, Long> {

    Optional<ChatRoom> findByChannelName(String channelName);
}
