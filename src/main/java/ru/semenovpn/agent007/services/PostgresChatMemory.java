package ru.semenovpn.agent007.services;

import lombok.Builder;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.semenovpn.agent007.model.Chat;
import ru.semenovpn.agent007.model.ChatEntry;
import ru.semenovpn.agent007.repository.ChatRepository;
import javax.validation.constraints.Max;
import java.util.Comparator;
import java.util.List;

@Builder
public class PostgresChatMemory implements ChatMemory {

    private ChatRepository chatMemoryRepository;

    private int maxMessages;

    @Override
    public void add(String conversationId, List<Message> messages) {
        Chat chat = chatMemoryRepository.findById(Long.valueOf(conversationId)).orElseThrow();
        messages.forEach(message -> {
            chat.addChatEntry(ChatEntry.toChatEntry(message));
        });
        chatMemoryRepository.save(chat);

    }

    @Override
    public List<Message> get(String conversationId) {
        Chat chat = chatMemoryRepository.findById(Long.valueOf(conversationId)).orElseThrow();
        long messagesToSkip = Math.max(0, chat.getHistory().size() - maxMessages);
        return chat.getHistory().stream()
              //  .sorted(Comparator.comparing(ChatEntry::getCreatedAt))
                .skip(messagesToSkip)
                .map(ChatEntry::toMessage)
              //  .limit(maxMessages)
                .toList();
    }

    @Override
    public void clear(String conversationId) {
        //mot implemented
    }
}
