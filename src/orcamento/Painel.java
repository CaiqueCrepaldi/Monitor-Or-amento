package orcamento;

import java.util.List;
import java.util.Map;

/**
 * Responsável por toda a renderização no terminal.
 * Separa a camada de exibição da lógica de negócio.
 */
public class Painel {

    // ── Códigos ANSI ────────────────────────────────────────────────────────
    private static final String RESET   = "\033[0m";
    private static final String BOLD    = "\033[1m";
    private static final String RED     = "\033[31m";
    private static final String YELLOW  = "\033[33m";
    private static final String GREEN   = "\033[32m";
    private static final String CYAN    = "\033[36m";
    private static final String WHITE   = "\033[97m";
    private static final String BG_RED  = "\033[41m";
    private static final String BG_YEL  = "\033[43m";

    private static final int    BARRA_TAMANHO = 35; // blocos da barra de progresso
    private static final String SEP = "═".repeat(62);
    private static final String sep = "─".repeat(62);

    private final Orcamento orcamento;

    public Painel(Orcamento orcamento) {
        this.orcamento = orcamento;
    }

    // ---------------------------------------------------------------- público

    /** Exibe o painel completo com barra, alertas e resumo. */
    public void exibir() {
        System.out.println();
        cabecalho();
        barraProgresso();
        alertas();
        resumoFinanceiro();
        System.out.println(SEP);
    }

    /** Exibe a tabela de gastos registrados. */
    public void exibirGastos() {
        List<Gasto> lista = orcamento.getGastos();
        System.out.println("\n" + BOLD + CYAN + "  GASTOS REGISTRADOS" + RESET);
        System.out.println("  " + sep);

        if (lista.isEmpty()) {
            System.out.println("  Nenhum gasto registrado ainda.\n");
            return;
        }

        System.out.printf("  %-4s %-22s %-14s %10s  %s%n",
                "#", "Descrição", "Categoria", "Valor", "Data/Hora");
        System.out.println("  " + sep);

        for (int i = 0; i < lista.size(); i++) {
            Gasto g = lista.get(i);
            System.out.printf("  %-4d %s%n", i + 1, g);
        }
        System.out.println();
    }

    /** Exibe mini-gráfico de barras por categoria. */
    public void exibirGraficoCategoria() {
        Map<Categoria, Double> mapa = orcamento.getTotalPorCategoria();
        if (mapa.isEmpty()) {
            System.out.println("\n  Nenhum dado para exibir.\n");
            return;
        }

        double maximo = mapa.values().stream().mapToDouble(v -> v).max().orElse(1);

        System.out.println("\n" + BOLD + CYAN + "  GASTOS POR CATEGORIA" + RESET);
        System.out.println("  " + sep);

        mapa.entrySet().stream()
            .sorted(Map.Entry.<Categoria, Double>comparingByValue().reversed())
            .forEach(e -> {
                int blocos = (int) (e.getValue() / maximo * 20);
                System.out.printf("  %-12s %s%s%s R$ %.2f%n",
                        e.getKey().getDescricao(),
                        GREEN, "█".repeat(blocos), RESET,
                        e.getValue());
            });
        System.out.println();
    }

    // ---------------------------------------------------------------- privado

    private void cabecalho() {
        System.out.println(BOLD + CYAN + SEP);
        System.out.println("      💰  MONITOR DE ORÇAMENTO PESSOAL");
        System.out.println(SEP + RESET);
    }

    private void barraProgresso() {
        double pct = orcamento.getPercentual();
        int preenchido = (int) Math.min(pct * BARRA_TAMANHO, BARRA_TAMANHO);
        int vazio      = BARRA_TAMANHO - preenchido;

        String corBarra = GREEN;
        if      (orcamento.estaEstourado()) corBarra = RED;
        else if (orcamento.estaEmAlerta())  corBarra = YELLOW;

        StringBuilder barra = new StringBuilder();
        barra.append("  [");
        barra.append(corBarra).append("█".repeat(preenchido)).append(RESET);
        barra.append("░".repeat(vazio));
        barra.append("] ");
        barra.append(corBarra).append(BOLD)
             .append(String.format("%6.1f%%", pct * 100))
             .append(RESET);

        System.out.println(barra);
        System.out.printf("  Meta: R$ %.2f   |   Gasto: %sR$ %.2f%s   |   Saldo: %sR$ %.2f%s%n",
                orcamento.getMetaMensal(),
                corBarra, orcamento.getTotalGasto(), RESET,
                orcamento.getSaldo() >= 0 ? GREEN : RED,
                orcamento.getSaldo(), RESET);
    }

    private void alertas() {
        if (orcamento.estaEstourado()) {
            System.out.println();
            System.out.println(BOLD + BG_RED + WHITE +
                    "  ⛔  ORÇAMENTO ESTOURADO! Você ultrapassou 100% da sua meta mensal!  " + RESET);
            System.out.println(BOLD + RED +
                    "  Revise seus gastos e ajuste seu orçamento o quanto antes." + RESET);
        } else if (orcamento.estaEmAlerta()) {
            System.out.println();
            System.out.println(BOLD + BG_YEL + "  " +
                    "⚠️   ATENÇÃO! Você já utilizou mais de 80% do orçamento mensal!" +
                    "  " + RESET);
            System.out.println(BOLD + YELLOW +
                    "  Fique atento: o saldo restante é de apenas R$ " +
                    String.format("%.2f", orcamento.getSaldo()) + "." + RESET);
        }
    }

    private void resumoFinanceiro() {
        System.out.printf("%n  Total de lançamentos: %d%n", orcamento.getGastos().size());
    }
}
