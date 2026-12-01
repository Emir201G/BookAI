package com.app.bookai.ai.domain.port.in;

import com.app.bookai.user.domain.model.UserIdentity;

public interface ChatUseCase {

    String sendMessage(String message, Long conversationIdm, UserIdentity userIdentity);
}
