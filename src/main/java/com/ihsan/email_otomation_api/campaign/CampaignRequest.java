package com.ihsan.email_otomation_api.campaign;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CampaignRequest(
        @NotBlank @Size(max = 150) String subject,
        @NotBlank @Size(max = 10_000) String body,
        @NotEmpty List<@NotBlank @Email String> recipients,
        @NotNull Integer delaySeconds
) {
}
