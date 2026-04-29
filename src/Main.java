import orcamento.MenuTerminal;
import orcamento.Orcamento;

import java.util.Scanner;

/**
 * Ponto de entrada do Monitor de Orçamento Pessoal.
 *
 * Estrutura do projeto:
 * <pre>
 *   Main.java                    ← entrada, pede a meta inicial
 *   orcamento/
 *     Categoria.java             ← enum: tipos de gasto
 *     Gasto.java                 ← modelo imutável de um gasto
 *     Orcamento.java             ← regras de negócio e cálculos
 *     Painel.java                ← renderização no terminal (barra, alertas)
 *     MenuTerminal.java          ← I/O e tratamento de exceções
 * </pre>
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\033[1m\033[36m");
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   💰  MONITOR DE ORÇAMENTO PESSOAL  v1.0    ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("\033[0m");

        double meta = 0;
        while (meta <= 0) {
            System.out.print("  Defina sua meta de gastos mensal (R$): ");
            String entrada = sc.nextLine().trim().replace(",", ".");
            try {
                meta = Double.parseDouble(entrada);
                if (meta <= 0) System.out.println("  ⚠  A meta deve ser um valor positivo.");
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Valor inválido. Use números (ex: 3000.00 ou 3000,00).");
            }
        }

        Orcamento orcamento    = new Orcamento(meta);
        MenuTerminal menu      = new MenuTerminal(orcamento);
        menu.iniciar();
    }
}
