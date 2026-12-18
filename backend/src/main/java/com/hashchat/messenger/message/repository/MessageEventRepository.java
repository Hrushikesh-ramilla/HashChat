package com.hashchat.messenger.message.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hashchat.messenger.message.domain.MessageEvent;

public interface MessageEventRepository extends JpaRepository<MessageEvent, Long> {
}
