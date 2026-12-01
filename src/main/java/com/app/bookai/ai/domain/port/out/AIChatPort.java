package com.app.bookai.ai.domain.port.out;

import com.app.bookai.user.domain.model.UserIdentity;

public interface AIChatPort {
    String generateResponse(String message, Long conversationId, UserIdentity userIdentity);
}
