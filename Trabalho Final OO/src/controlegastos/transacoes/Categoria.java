package controlegastos.transacoes;

import controlegastos.excecoes.CategoriaNaoDefinidaException;

enum TipoTransacao {
    RECEITA, DESPESA, QUALQUER
}

enum Categoria {
    SALARIO(1, "Salario", TipoTransacao.RECEITA),
    HONORARIO(2, "Honorário", TipoTransacao.RECEITA),
    RENDIMENTO(3, "Rendimento", TipoTransacao.RECEITA),
    DECIMO_TERCEIRO(4, "Decimo Terceiro", TipoTransacao.RECEITA),
    HORAS_EXTRAS(5, "Horas extras", TipoTransacao.RECEITA),
    BONUS(6, "Bonus", TipoTransacao.RECEITA),
    PENSAO(7, "Pensão", TipoTransacao.RECEITA),
    COMISSAO(8, "Comissão", TipoTransacao.RECEITA),
    MESADA(9, "Mesada", TipoTransacao.RECEITA),

    LUZ(1, "Luz" , TipoTransacao.DESPESA),
    MORADIA(2, "Moradia", TipoTransacao.DESPESA),
    AGUA(3, "Agua", TipoTransacao.DESPESA),
    COMUNICACAO(4, "Comunicação", TipoTransacao.DESPESA),
    ALIMENTACAO(5, "Alimentação", TipoTransacao.DESPESA),
    TRANSPORTE(6, "Transporte", TipoTransacao.DESPESA),
    SAUDE(7, "Saúde", TipoTransacao.DESPESA),
    EDUCACAO(8, "Educação", TipoTransacao.DESPESA),
    LAZER(9, "Luz", TipoTransacao.DESPESA),

    OUTRO_RECEITA(10, "Outros", TipoTransacao.RECEITA),
	OUTRO_DESPESA(10, "Outros", TipoTransacao.DESPESA);

    private final int opcao;
    private final String nome;
    private final TipoTransacao tipoTransacao;

    Categoria(int opcao, String nome, TipoTransacao tipoTransacao) {
        this.opcao = opcao;
        this.nome = nome;
        this.tipoTransacao = tipoTransacao;
    }

    //Validação se a categoria pertence ao tipo da transação
    public static void validarCategoria(int tipo, int opcao) throws CategoriaNaoDefinidaException {
        TipoTransacao tipoTransacao;

        if (tipo == 1) { tipoTransacao = TipoTransacao.RECEITA;
        } else {
            tipoTransacao = TipoTransacao.DESPESA;
        }

        for (Categoria categoria : Categoria.values()) {
            if (categoria.opcao == opcao && categoria.tipoTransacao == tipoTransacao) {
            return;
            }
        }

        throw new CategoriaNaoDefinidaException("Recusado; Categoria inválida");
    }

    public static void validarCategoria(int opcao, TipoTransacao tipoTransacao) throws CategoriaNaoDefinidaException {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.opcao == opcao && categoria.tipoTransacao == tipoTransacao) {
                return;
            }
        }
        throw new CategoriaNaoDefinidaException("Recusado; Categoria inválida");
    } //Validação se a categoria pertence ao tipo da transação

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public static int VerificarTipo(Transacao t){
        if(t.categoria.tipoTransacao == TipoTransacao.RECEITA){
            return 1;
        }else{
            return 2;
        }

    }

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
