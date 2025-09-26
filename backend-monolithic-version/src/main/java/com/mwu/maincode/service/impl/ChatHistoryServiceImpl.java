package com.mwu.maincode.service.impl;

import com.mwu.maincode.service.ChatHistoryService;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {
    @Override
    public void loadChatHistoryToMemory(long appId, MessageWindowChatMemory chatMemory, int i) {

    }

    @Override
    public void addChatMessage(long appId, String aiResponse, String value, Long id) {

    }
}
