package com.trl_chat.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.trl_chat.entity.ChatMessage;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

   
    @Query("""
        SELECT m FROM ChatMessage m 
        WHERE (m.senderUsername = :user1 AND m.recipientUsername = :user2) 
           OR (m.senderUsername = :user2 AND m.recipientUsername = :user1) 
        ORDER BY m.timestamp ASC
    """)
    List<ChatMessage> findConversation(@Param("user1") String user1, @Param("user2") String user2);
    @Modifying
    @Transactional
    @Query("""
        DELETE FROM ChatMessage m 
        WHERE (m.senderUsername = :user1 AND m.recipientUsername = :user2) 
           OR (m.senderUsername = :user2 AND m.recipientUsername = :user1)
    """)
    void deleteConversation(@Param("user1") String user1, @Param("user2") String user2);
}