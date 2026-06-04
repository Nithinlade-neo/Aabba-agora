package com.example.AabaaDemo.model;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateChatRoomRequest {

    private String senderUserId;

    private String receiverUserId;
}
