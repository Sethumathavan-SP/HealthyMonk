package com.Sethu.CodeClash.Config;

import org.springframework.web.socket.server.support.DefaultHandshakeHandler;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.http.server.ServerHttpRequest;

import java.security.Principal;
import java.util.Map;
import java.util.UUID;

public class CustomHandshakeHandler extends DefaultHandshakeHandler {

    @Override
    protected Principal determineUser(
            ServerHttpRequest request,
            WebSocketHandler wsHandler,
            Map<String, Object> attributes) {

        // Extract username from query parameter
        String username = request.getURI().getQuery() != null ?
            extractUsername(request.getURI().getQuery()) : null;

        if (username != null) {
            System.out.println("[HANDSHAKE] WebSocket connected with username: " + username);
            // Store the username in session attributes for later use
            attributes.put("username", username);
            return () -> username;
        }

        // Fallback: Generate a UUID if no username provided
        String sessionId = UUID.randomUUID().toString();
        System.out.println("[HANDSHAKE] No username in query, generated session ID: " + sessionId);
        attributes.put("sessionId", sessionId);
        return () -> sessionId;
    }

    private String extractUsername(String query) {
        if (query == null || query.isEmpty()) return null;

        String[] params = query.split("&");
        for (String param : params) {
            if (param.startsWith("username=")) {
                String extracted = param.substring("username=".length());
                try {
                    return java.net.URLDecoder.decode(extracted, "UTF-8");
                } catch (Exception e) {
                    return extracted;
                }
            }
        }
        return null;
    }
}
