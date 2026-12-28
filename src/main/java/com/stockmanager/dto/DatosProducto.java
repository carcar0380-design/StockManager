package com.stockmanager.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;

// Datos que recibimos desde nuestra API.
public record DatosProducto(

        // El nombre es obligatorio y tiene un máximo de 100 caracteres.
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100)
        String nombre,

        // La categoría es obligatoria y tiene un máximo de 50 caracteres.
        @NotBlank(message = "La categoria es obligatoria")
        @Size(max = 50)
        String categoria,

        // El precio es obligatorio, no puede ser negativo y admite dos decimales.
        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.00", message = "El precio no puede ser negativo")
        @Digits(integer = 8, fraction = 2)
        BigDecimal precio,

        // Las existencias son obligatorias y no pueden ser negativas.
        @NotNull(message = "Las existencias son obligatorias")
        @PositiveOrZero(message = "Las existencias no pueden ser negativas")
        Integer existencias

) {
}
