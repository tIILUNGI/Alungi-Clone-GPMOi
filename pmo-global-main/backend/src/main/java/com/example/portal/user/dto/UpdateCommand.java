package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "User update command DTO")
public class UpdateCommand {
    
    @Schema(description = "User name", example = "John Doe")
    private String name;
    
    @Schema(description = "User locale", example = "en_US")
    private String locale;
    
    @Schema(description = "User timezone", example = "America/New_York")
    private String timezone;
    
    @Schema(description = "Avatar URL", example = "https://example.com/avatar.jpg")
    private String avatarUrl;
}