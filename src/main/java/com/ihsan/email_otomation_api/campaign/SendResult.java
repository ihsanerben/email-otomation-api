package com.ihsan.email_otomation_api.campaign;

import java.util.List;

public record SendResult(int total, int sent, int failed, List<String> failedRecipients) {
}
