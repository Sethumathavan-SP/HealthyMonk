package com.Sethu.CodeClash.Config;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

@Component
public class OutboundMessageLogger implements ChannelInterceptor {
    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);
        StompCommand command = accessor.getCommand();

        if (command != null) {
            System.out.println("\n========== OUTBOUND STOMP MESSAGE ==========");
            System.out.println("Command: " + command);
            System.out.println("Destination: " + accessor.getDestination());
            System.out.println("SessionId: " + accessor.getSessionId());
            System.out.println("User (simpUser): " + accessor.getUser());
            System.out.println("Message Type: " + accessor.getMessageType());
            if (command == StompCommand.MESSAGE) {
                Object payload = message.getPayload();
                System.out.println("Payload type: " + payload.getClass().getSimpleName());
                System.out.println("Payload: " + payload);
            }
            System.out.println("=============================================\n");
        }
        return message;
    }
}