package orcamento;

import java.util.Scanner;

/**
 * Interface de texto com o usuário.
 * Toda leitura de dados e tratamento de exceções de entrada ocorrem aqui.
 */
public class MenuTerminal {

    private static final String RESET  = "\033[0m";
    private static final String BOLD   = "\033[1m";
    private static final String GREEN  = "\033[32m";
    private static final String RED    = "\033[31m";
    private static final String CYAN   = "\033[36m";

    private final Orcamento orcamento;
    private final Painel    painel;
    private final Scanner   sc;

    public MenuTerminal(Orcamento orcamento) {
        this.orcamento = orcamento;
        this.painel    = new Painel(orcamento);
        this.sc        = new Scanner(System.in);
    }

    // ---------------------------------------------------------------- loop

    public void iniciar() {
        painel.exibir();

        boolean continuar = true;
        while (continuar) {
            exibirOpcoes();
            int opcao = lerInt("  Escolha: ", 0, 6);

            switch (opcao) {
                case 1 -> adicionarGasto();
                case 2 -> painel.exibirGastos();
                case 3 -> removerGasto();
                case 4 -> alterarMeta();
                case 5 -> painel.exibirGraficoCategoria();
                case 6 -> painel.exibir();
                case 0 -> continuar = false;
            }
        }

        System.out.println("\n  Sessão encerrada. Até logo! 👋\n");
        sc.close();
    }

    // ---------------------------------------------------------------- telas

    private void exibirOpcoes() {
        System.out.println("\n" + BOLD + CYAN + "  MENU" + RESET);
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("  [1] Adicionar gasto        [4] Alterar meta");
        System.out.println("  [2] Listar gastos          [5] Gráfico por categoria");
        System.out.println("  [3] Remover gasto          [6] Atualizar painel");
        System.out.println("  [0] Sair");
        System.out.println("  ─────────────────────────────────────────");
    }

    private void adicionarGasto() {
        System.out.println("\n  ─── NOVO GASTO ─────────────────────────");

        // Descrição
        sc.nextLine(); // limpa buffer pós-nextInt
        System.out.print("  Descrição: ");
        String desc = sc.nextLine().trim();
        if (desc.isEmpty()) {
            System.out.println(RED + "  Cancelado: descrição não pode ser vazia." + RESET);
            return;
        }

        // Valor — tratamento de exceção para entrada inválida
        double valor = lerDouble("  Valor (R$): ");

        // Categoria
        System.out.println("  Categorias disponíveis:");
        Categoria[] cats = Categoria.values();
        for (int i = 0; i < cats.length; i++) {
            System.out.printf("    [%d] %s%n", i + 1, cats[i].getDescricao());
        }
        int idx = lerInt("  Escolha a categoria: ", 1, cats.length) - 1;

        try {
            Gasto g = new Gasto(desc, valor, cats[idx]);
            orcamento.adicionarGasto(g);
            System.out.println(GREEN + "\n  ✔  Gasto adicionado com sucesso!" + RESET);
            painel.exibir();
        } catch (IllegalArgumentException e) {
            System.out.println(RED + "  Erro: " + e.getMessage() + RESET);
        }
    }

    private void removerGasto() {
        painel.exibirGastos();
        if (orcamento.getGastos().isEmpty()) return;

        int idx = lerInt("  Número do gasto a remover (0 = cancelar): ",
                         0, orcamento.getGastos().size());
        if (idx == 0) { System.out.println("  Cancelado."); return; }

        try {
            orcamento.removerGasto(idx - 1);
            System.out.println(GREEN + "  ✔  Gasto removido." + RESET);
            painel.exibir();
        } catch (Exception e) {
            System.out.println(RED + "  Erro: " + e.getMessage() + RESET);
        }
    }

    private void alterarMeta() {
        System.out.println("\n  Meta atual: R$ " +
                String.format("%.2f", orcamento.getMetaMensal()));
        double nova = lerDouble("  Nova meta (R$): ");
        try {
            orcamento.setMetaMensal(nova);
            System.out.println(GREEN + "  ✔  Meta atualizada." + RESET);
            painel.exibir();
        } catch (IllegalArgumentException e) {
            System.out.println(RED + "  Erro: " + e.getMessage() + RESET);
        }
    }

    // ---------------------------------------------------------------- input helpers

    /**
     * Lê um {@code int} dentro de [min, max], repetindo em caso de entrada inválida.
     * Trata {@link NumberFormatException} para evitar crash com texto.
     */
    private int lerInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.printf("  ⚠  Digite um número entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Entrada inválida — digite apenas números inteiros.");
            }
        }
    }

    /**
     * Lê um {@code double} positivo, repetindo em caso de entrada inválida.
     * Aceita vírgula ou ponto como separador decimal.
     * Trata {@link NumberFormatException} explicitamente.
     */
    private double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String entrada = sc.nextLine().trim().replace(",", ".");
            try {
                double v = Double.parseDouble(entrada);
                if (v > 0) return v;
                System.out.println("  ⚠  O valor deve ser positivo.");
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Valor inválido — use números (ex: 49.90 ou 49,90).");
            }
        }
    }
}
