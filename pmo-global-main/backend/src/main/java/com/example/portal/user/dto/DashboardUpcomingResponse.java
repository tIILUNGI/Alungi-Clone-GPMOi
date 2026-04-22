package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta dos próximos eventos do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Próximos eventos e lembretes do usuário")
public class DashboardUpcomingResponse {
    
    @Schema(description = "Próximas sessões de exame")
    private List<UpcomingExamSession> examSessions;
    
    @Schema(description = "Prazos de certificação")
    private List<CertificationDeadline> certificationDeadlines;
    
    @Schema(description = "Lembretes configurados")
    private List<ReminderItem> reminders;
}