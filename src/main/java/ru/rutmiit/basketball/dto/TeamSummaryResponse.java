package ru.rutmiit.basketball.dto;

import java.util.UUID;

public record TeamSummaryResponse(UUID id, String name, String city, String description) {
}
