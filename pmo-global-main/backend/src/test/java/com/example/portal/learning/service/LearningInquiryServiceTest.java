package com.example.portal.learning.service;

import com.example.portal.learning.dto.LearningProgrammeRequest;
import com.example.portal.learning.dto.LearningSessionRequest;
import com.example.portal.mail.MailService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LearningInquiryServiceTest {

    @Mock
    private MailService mailService;

    @InjectMocks
    private LearningInquiryService service;

    @Test
    @DisplayName("Deve enviar email formatado para solicitações de sessões")
    void handleSessionRequestSendsEmail() {
        doNothing().when(mailService).sendHtml(anyString(), anyString(), anyString());

        LearningSessionRequest request = new LearningSessionRequest(
                "Ana Oliveira",
                "ana.oliveira@example.com",
                "+351 912 222 333",
                "Portugal",
                "Lisboa",
                "10",
                "InovaTech",
                "Tecnologia",
                "Senior Manager",
                "PgMP"
        );

        service.handleSessionRequest(request);

        verify(mailService, times(1)).sendHtml(
                anyString(),
                argThat(subject -> subject.contains("Ana Oliveira")),
                argThat(body -> body.contains("Ana Oliveira") && body.contains("PgMP"))
        );
    }

    @Test
    @DisplayName("Deve enviar email formatado para solicitações de programas")
    void handleProgrammeRequestSendsEmail() {
        doNothing().when(mailService).sendHtml(anyString(), anyString(), anyString());

        LearningProgrammeRequest request = new LearningProgrammeRequest(
                "Bruno Costa",
                "bruno.costa@example.com",
                "+55 11 98888-7777",
                "Brasil",
                "São Paulo",
                "7",
                "PMO Brasil",
                "Serviços",
                "Program Manager"
        );

        service.handleProgrammeRequest(request);

        verify(mailService, times(1)).sendHtml(
                anyString(),
                argThat(subject -> subject.contains("Bruno Costa")),
                argThat(body -> body.contains("Bruno Costa") && body.contains("Program Manager"))
        );
    }
}
