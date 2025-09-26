package com.mwu.maincode.service;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;

public interface ChatHistoryService {
    void loadChatHistoryToMemory(long appId, MessageWindowChatMemory chatMemory, int i);

    void addChatMessage(long appId, String aiResponse, String value, Long id);
}
