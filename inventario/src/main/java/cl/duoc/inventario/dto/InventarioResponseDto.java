package cl.duoc.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class InventarioResponseDto {

    public InventarioResponseDto(Long id, String name, String description, int stock, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.price = price;
    }

    @NotNull
    Long id;
    @NotBlank
    String name;
    @NotBlank
    String description;
    @NotNull
    int stock;
    @NotNull
    double price;
    

}
