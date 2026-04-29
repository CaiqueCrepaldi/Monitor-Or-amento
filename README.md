# 💰 Monitor de Orçamento Pessoal

Sistema em Java com POO para controle de gastos mensais com alertas visuais no terminal.

---

## 📁 Estrutura do Projeto

```
MonitorOrcamento/
└── src/
    ├── Main.java                  ← Ponto de entrada (pede a meta inicial)
    └── orcamento/
        ├── Categoria.java         ← Enum: tipos de gasto (Alimentação, Saúde…)
        ├── Gasto.java             ← Modelo imutável de um gasto
        ├── Orcamento.java         ← Regras de negócio e cálculos
        ├── Painel.java            ← Renderização no terminal (barra + alertas)
        └── MenuTerminal.java      ← I/O e tratamento de exceções
```

---

## ▶️ Como Compilar e Executar

### Pré-requisito
- Java JDK 17 ou superior

### Compilar
```bash
cd MonitorOrcamento/src
javac -d ../out orcamento/Categoria.java orcamento/Gasto.java orcamento/Orcamento.java orcamento/Painel.java orcamento/MenuTerminal.java Main.java
```

### Executar
```bash
cd MonitorOrcamento/out
java Main
```

---

## 🎮 Funcionalidades

| Opção | Ação |
|-------|------|
| `1` | Adicionar novo gasto (descrição, valor, categoria) |
| `2` | Listar todos os gastos registrados |
| `3` | Remover um gasto da lista |
| `4` | Alterar a meta mensal |
| `5` | Gráfico de barras por categoria |
| `6` | Atualizar painel principal |
| `0` | Encerrar |

---

## 📊 Sistema de Alertas

| Uso do Orçamento | Status |
|-----------------|--------|
| 0% – 79%        | ✅ Normal — barra verde |
| 80% – 99%       | ⚠️ Alerta — barra amarela + aviso em destaque |
| 100%+           | ⛔ Estourado — barra vermelha + alerta crítico |

---

## 🧱 Conceitos de POO Utilizados

| Conceito | Onde é aplicado |
|----------|----------------|
| **Encapsulamento** | Atributos `private` + getters em todas as classes |
| **Imutabilidade** | `Gasto` não pode ser alterado após criação |
| **Enum** | `Categoria` tipifica as categorias sem usar Strings soltas |
| **Responsabilidade Única** | Cada classe faz apenas uma coisa |
| **Tratamento de Exceções** | `NumberFormatException` e `IllegalArgumentException` tratados em `MenuTerminal` |
| **ArrayList + Streams** | `Orcamento` usa streams para somar e agrupar gastos |
| **Separação de Camadas** | Modelo → Negócio → Exibição → I/O |

---

## 💡 Exemplo de Saída

```
══════════════════════════════════════════════════════════════
      💰  MONITOR DE ORÇAMENTO PESSOAL
══════════════════════════════════════════════════════════════
  [████████████████████░░░░░░░░░░░░░░░]   85.4%
  Meta: R$ 3000.00   |   Gasto: R$ 2562.00   |   Saldo: R$ 438.00

  ⚠️  ATENÇÃO! Você já utilizou mais de 80% do orçamento mensal!
  Fique atento: o saldo restante é de apenas R$ 438.00.

  Total de lançamentos: 7
══════════════════════════════════════════════════════════════
```
