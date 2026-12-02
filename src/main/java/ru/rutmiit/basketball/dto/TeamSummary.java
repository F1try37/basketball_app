package ru.rutmiit.basketball.dto;

import java.util.UUID;

public record TeamSummary(UUID id,
   String name,
   String city,
   String description,
   Integer foundedYear
) {
}
