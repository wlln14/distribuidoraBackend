package br.com.distribuidora.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Insumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    @NotBlank
    private String categoria;

    private String tipo;

    @NotBlank
    private String tamanho;

    private String material;

    @NotNull
    private Integer quantidadeEstoque;

    @NotNull
    private Integer estoqueMinimo;

    @NotNull
    private LocalDate dataValidade;

    public boolean IsEstoqueBaixo() {

        if (quantidadeEstoque == null || estoqueMinimo == null) {
            return false;
        }

        return quantidadeEstoque <= estoqueMinimo;
    }
}
