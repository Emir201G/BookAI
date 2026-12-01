package com.app.bookai.whatsapp.application.service;

import com.app.bookai.ai.domain.port.in.ChatUseCase;
import com.app.bookai.conversation.domain.model.Conversation;
import com.app.bookai.conversation.domain.port.in.GetOrCreateConversationUseCase;
import com.app.bookai.user.domain.model.UserIdentity;
import com.app.bookai.user.domain.port.in.IdentifyUserUseCase;
import com.app.bookai.whatsapp.domain.port.in.ProcessIncomingWhatsAppMessageUseCase;
import com.app.bookai.whatsapp.domain.port.in.SendWhatsAppMessageUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessIncomingWhatsAppMessageService implements ProcessIncomingWhatsAppMessageUseCase {

    private final ChatUseCase chatUseCase;
    private final SendWhatsAppMessageUseCase sendWhatsAppMessageUseCase;
    private final GetOrCreateConversationUseCase getOrCreateConversationUseCase;
    private final IdentifyUserUseCase identifyUserUseCase;

    @Override
    public void process(String phoneNumber, String message) {


        UserIdentity userIdentity =
                identifyUserUseCase.identify(phoneNumber);
        System.out.println("Teléfono recibido: " + phoneNumber);
        System.out.println("Rol identificado: " + userIdentity.role());

        var authentication =
                new UsernamePasswordAuthenticationToken(
                        userIdentity,
                        null,
                        List.of(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + userIdentity.role().name()
                                )
                        )
                );

        SecurityContext context = SecurityContextHolder.createEmptyContext();


        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        try {
            Conversation conversation =
                    getOrCreateConversationUseCase.execute(phoneNumber);

            String response = chatUseCase.sendMessage(
                    message,
                    conversation.getId(),
                    userIdentity
            );

            sendWhatsAppMessageUseCase.sendMessage(
                    phoneNumber,
                    response
            );
        }finally {
            SecurityContextHolder.clearContext();
        }
    }
}
