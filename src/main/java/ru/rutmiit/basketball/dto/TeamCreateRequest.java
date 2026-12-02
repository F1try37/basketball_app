package ru.rutmiit.basketball.dto;

import jakarta.validation.constraints.*;

public record TeamCreateRequest(
        @NotBlank(message = "Введите название комманды") @Size(max = 100, message = "Не более 100 символов") String name,
        @NotBlank(message = "Введите город") @Size(max = 100, message = "Не более 100 символов") String city,
        @NotBlank(message = "Введите описание") @Size(min = 10, max = 2000, message = "Описание должно содержать от 10 до 2000 символов") String description,
        @NotNull(message = "Введите год основания") @DecimalMin(value = "0.01", message = "Бюджет должен быть больше нуля")
        @Digits(integer = 17, fraction = 2, message = "Не более 17 цифр до точки и 2 после неё")
        @Min(value = 1891, message = "Год не ранее 1891")
        @Max(value = 2026, message = "Год не позже текущего")
        Integer foundedYear
) {
    public TeamCreateRequest {
        name = name == null ? null : name.trim();
        city = city == null ? null : city.trim();
        description = description == null ? null : description.trim();
    }
}
