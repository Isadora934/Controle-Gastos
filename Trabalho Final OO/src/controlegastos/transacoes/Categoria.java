package controlegastos.transacoes;

import controlegastos.excecoes.CategoriaNaoDefinidaException;

enum TipoTransacao {
    RECEITA, DESPESA, QUALQUER
}

enum Categoria {
    SALARIO(1, "Salario", TipoTransacao.RECEITA),
    HONORARIO(2, "Honorário", TipoTransacao.RECEITA),
    RENDIMENTO(3, "Rendimento", TipoTransacao.RECEITA),
    LUZ(1, "Luz" , TipoTransacao.DESPESA),
    MORADIA(2, "Moradia", TipoTransacao.DESPESA),
    AGUA(3, "Agua", TipoTransacao.DESPESA),
    COMUNICACAO(4, "Comunicação", TipoTransacao.DESPESA),
    ALIMENTACAO(5, "Alimentação", TipoTransacao.DESPESA),
    TRANSPORTE(6, "Transporte", TipoTransacao.DESPESA),
    SAUDE(7, "Saúde", TipoTransacao.DESPESA),
    EDUCACAO(8, "Educação", TipoTransacao.DESPESA),
    LAZER(9, "Luz", TipoTransacao.DESPESA),
    OUTRO(0, "Outros", TipoTransacao.QUALQUER);

    private final int opcao;
    private final String nome;
    private final TipoTransacao tipoTransacao;

    Categoria(int opcao, String nome, TipoTransacao tipoTransacao) {
        this.opcao = opcao;
        this.nome = nome;
        this.tipoTransacao = tipoTransacao;
    }

    public static void validarCategoria(int tipo, int opcao) throws CategoriaNaoDefinidaException {
        TipoTransacao tipoTransacao;

        if (tipo == 1) { tipoTransacao = TipoTransacao.RECEITA;} else {tipoTransacao = TipoTransacao.DESPESA;}

        for (Categoria categoria : Categoria.values()) {
            if (categoria.opcao == opcao && categoria.tipoTransacao == tipoTransacao) {
                return;
            }
        }
        throw new CategoriaNaoDefinidaException("Recusado; Categoria inválida");
    } //Validação se a categoria pertence ao tipo da transação

    public static void validarCategoria(int opcao, TipoTransacao tipoTransacao) throws CategoriaNaoDefinidaException {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.opcao == opcao && categoria.tipoTransacao == tipoTransacao) {
                return;
            }
        }
        throw new CategoriaNaoDefinidaException("Recusado; Categoria inválida");
    } //Validação se a categoria pertence ao tipo da transação

    public  static Categoria getCategoria(int opcao, TipoTransacao tipoTransacao){
        for (Categoria categoria : Categoria.values()) {
            if (categoria.opcao == opcao && categoria.tipoTransacao == tipoTransacao) {
                return categoria;
            }
        }
        return null;
    }

    String getNome() {
        return nome;
    }
}
