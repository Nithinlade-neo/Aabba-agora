package com.example.AabaaDemo.controller;



import com.example.AabaaDemo.model.CreateChatRoomRequest;
import com.example.AabaaDemo.model.CreateChatRoomResponse;
import com.example.AabaaDemo.service.ChatRoomService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatRoomController {

    private final ChatRoomService chatRoomService;

    public ChatRoomController(
            ChatRoomService chatRoomService) {
        this.chatRoomService = chatRoomService;
    }

    @PostMapping("/create-room")
    public CreateChatRoomResponse createChatRoom(
            @RequestBody CreateChatRoomRequest request) {

        return chatRoomService.createChatRoom(request);
    }
}