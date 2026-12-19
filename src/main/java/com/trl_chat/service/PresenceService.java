package com.trl_chat.service;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.security.Principal;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PresenceService {

    private final Set<String> onlineUsers = ConcurrentHashMap.newKeySet();

   
    @EventListener
    public void onConnect(SessionConnectedEvent event) {
        Principal user = event.getUser();
        if (user != null) {
            onlineUsers.add(user.getName());
            System.out.println("🟢 ONLINE: " + user.getName() + " | Total online: " + onlineUsers.size());
        }
    }

    
    @EventListener
    public void onDisconnect(SessionDisconnectEvent event) {
        Principal user = event.getUser();
        if (user != null) {
            onlineUsers.remove(user.getName());
            System.out.println("⚪ OFFLINE: " + user.getName() + " | Total online: " + onlineUsers.size());
        }
    }

    public Set<String> getOnlineUsers() {
        return onlineUsers;
    }
}