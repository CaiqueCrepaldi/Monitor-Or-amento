package orcamento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa um único gasto registrado pelo usuário.
 * Imutável após a criação — encapsula todos os dados de uma compra.
 */
public class Gasto {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String        descricao;
    private final double        valor;
    private final Categoria     categoria;
    private final LocalDateTime dataHora;

    public Gasto(String descricao, double valor, Categoria categoria) {
        if (descricao == null || descricao.isBlank())
            throw new IllegalArgumentException("A descrição não pode ser vazia.");
        if (valor <= 0)
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        if (categoria == null)
            throw new IllegalArgumentException("Categoria inválida.");

        this.descricao = descricao.trim();
        this.valor     = valor;
        this.categoria = categoria;
        this.dataHora  = LocalDateTime.now();
    }

    // ---------------------------------------------------------------- getters

    public String       getDescricao() { return descricao; }
    public double       getValor()     { return valor;     }
    public Categoria    getCategoria() { return categoria; }
    public LocalDateTime getDataHora() { return dataHora;  }

    public String getDataFormatada() {
        return dataHora.format(FMT);
    }

    // ---------------------------------------------------------------- display

    @Override
    public String toString() {
        return String.format("%-22s | %-14s | R$ %9.2f | %s",
                descricao.length() > 22 ? descricao.substring(0, 19) + "..." : descricao,
                categoria.getDescricao(),
                valor,
                getDataFormatada());
    }
}
