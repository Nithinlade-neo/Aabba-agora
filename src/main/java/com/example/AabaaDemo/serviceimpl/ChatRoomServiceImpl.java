package com.example.AabaaDemo.serviceimpl;

import com.example.AabaaDemo.enitity.AppUser;
import com.example.AabaaDemo.enitity.ChatRoom;
import com.example.AabaaDemo.model.CreateChatRoomRequest;
import com.example.AabaaDemo.model.CreateChatRoomResponse;
import com.example.AabaaDemo.repository.ChatRoomRepository;
import com.example.AabaaDemo.repository.UserRepository;
import com.example.AabaaDemo.service.ChatRoomService;
import org.springframework.stereotype.Service;

@Service
public class ChatRoomServiceImpl implements ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;

    public ChatRoomServiceImpl(
            ChatRoomRepository chatRoomRepository,
            UserRepository userRepository) {

        this.chatRoomRepository = chatRoomRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CreateChatRoomResponse createChatRoom(
            CreateChatRoomRequest request) {

        AppUser sender = userRepository
                .findByUserId(request.getSenderUserId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Sender not found"));

        AppUser receiver = userRepository
                .findByUserId(request.getReceiverUserId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Receiver not found"));

        String senderUserId = sender.getUserId();
        String receiverUserId = receiver.getUserId();

        String first = senderUserId.compareTo(receiverUserId) < 0
                ? senderUserId
                : receiverUserId;

        String second = senderUserId.compareTo(receiverUserId) < 0
                ? receiverUserId
                : senderUserId;

        String channelName = first + "_" + second;

        ChatRoom chatRoom = ChatRoom.builder()
                .senderUserId(senderUserId)
                .receiverUserId(receiverUserId)
                .channelName(channelName)
                .build();

        chatRoomRepository.save(chatRoom);

        return CreateChatRoomResponse.builder()
                .channelName(channelName)
                .build();
    }

}