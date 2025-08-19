package com.youtube.kipper.live.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductDtoRequest(@NotBlank String name, @NotNull int priceInCents) {
}
