package orcamento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Núcleo do sistema: mantém a meta mensal e a lista de gastos.
 * Centraliza todos os cálculos e regras de alerta.
 */
public class Orcamento {

    /** Percentual a partir do qual o alerta amarelo é emitido. */
    public static final double LIMITE_ALERTA  = 0.80;

    /** Percentual a partir do qual o alerta vermelho (estourado) é emitido. */
    public static final double LIMITE_CRITICO = 1.00;

    private double             metaMensal;
    private final List<Gasto>  gastos = new ArrayList<>();

    // ---------------------------------------------------------------- construtor

    public Orcamento(double metaMensal) {
        setMetaMensal(metaMensal);
    }

    // ---------------------------------------------------------------- meta

    public void setMetaMensal(double meta) {
        if (meta <= 0)
            throw new IllegalArgumentException("A meta deve ser maior que zero.");
        this.metaMensal = meta;
    }

    public double getMetaMensal() { return metaMensal; }

    // ---------------------------------------------------------------- gastos

    public void adicionarGasto(Gasto g) {
        gastos.add(g);
    }

    public void removerGasto(int indice) {
        if (indice < 0 || indice >= gastos.size())
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        gastos.remove(indice);
    }

    /** Retorna uma visão somente-leitura dos gastos (cópia defensiva). */
    public List<Gasto> getGastos() {
        return Collections.unmodifiableList(gastos);
    }

    // ---------------------------------------------------------------- cálculos

    public double getTotalGasto() {
        return gastos.stream().mapToDouble(Gasto::getValor).sum();
    }

    public double getSaldo() {
        return metaMensal - getTotalGasto();
    }

    /** Retorna o percentual gasto (0.0 – N.N, podendo ultrapassar 1.0). */
    public double getPercentual() {
        if (metaMensal == 0) return 0;
        return getTotalGasto() / metaMensal;
    }

    public boolean estaEmAlerta()   { return getPercentual() >= LIMITE_ALERTA  && !estaEstourado(); }
    public boolean estaEstourado()  { return getPercentual() >= LIMITE_CRITICO; }

    /** Mapa de totais agrupados por categoria. */
    public Map<Categoria, Double> getTotalPorCategoria() {
        return gastos.stream().collect(
            Collectors.groupingBy(Gasto::getCategoria,
                                  Collectors.summingDouble(Gasto::getValor)));
    }
}
