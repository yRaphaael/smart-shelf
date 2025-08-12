package victor.raphael.smartshelf.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProductDto(@NotNull String name, int quantity, @NotNull double weight, @NotBlank String description, double price) {
}
