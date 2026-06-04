package com.example.AabaaDemo.service;




import com.example.AabaaDemo.model.CreateChatRoomRequest;
import com.example.AabaaDemo.model.CreateChatRoomResponse;

public interface ChatRoomService {

    CreateChatRoomResponse createChatRoom(
            CreateChatRoomRequest request);
}