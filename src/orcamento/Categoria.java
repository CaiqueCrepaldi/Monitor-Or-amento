package orcamento;

/**
 * Categorias disponíveis para classificar um gasto.
 */
public enum Categoria {
    ALIMENTACAO("Alimentação"),
    TRANSPORTE ("Transporte"),
    SAUDE      ("Saúde"),
    LAZER      ("Lazer"),
    EDUCACAO   ("Educação"),
    MORADIA    ("Moradia"),
    OUTROS     ("Outros");

    private final String descricao;

    Categoria(String descricao) { this.descricao = descricao; }

    public String getDescricao() { return descricao; }

    @Override
    public String toString() { return descricao; }
}
