package event.manager.telegrambot.openai;

import lombok.Builder;
import event.manager.telegrambot.openai.api.Message;

import java.util.List;

@Builder
public record ChatHistory(
        List<Message> chatMessages
) {
}
