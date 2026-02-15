package com.Sethu.CodeClash.Config;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

@Component
public class InboundMessageLogger implements ChannelInterceptor {
    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);
        StompCommand command = accessor.getCommand();

        if (command != null) {
            System.out.println("\n========== INBOUND STOMP MESSAGE ==========");
            System.out.println("Command: " + command);
            System.out.println("SessionId: " + accessor.getSessionId());
            System.out.println("User (simpleUser): " + accessor.getUser());

            if (command == StompCommand.SUBSCRIBE) {
                System.out.println("SUBSCRIBE Destination: " + accessor.getDestination());
            } else if (command == StompCommand.SEND) {
                System.out.println("SEND Destination: " + accessor.getDestination());
            } else if (command == StompCommand.CONNECT) {
                System.out.println("CONNECT initiated by user: " + accessor.getUser());
            } else if (command == StompCommand.DISCONNECT) {
                System.out.println("DISCONNECT by user: " + accessor.getUser());
            }
            System.out.println("==========================================\n");
        }
        return message;
    }
}

