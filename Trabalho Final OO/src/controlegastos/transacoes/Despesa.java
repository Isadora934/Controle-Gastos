package controlegastos.transacoes;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import java.math.BigDecimal;

public class Despesa  extends Transacao {

    public Despesa(String nome, String descricao, BigDecimal valor, int categoria) {
        super(nome, descricao, valor); //super() pega as informações do construtor pai (Transacoes)
        this.categoria = Categoria.getCategoria(categoria, TipoTransacao.DESPESA);
    }

    public Despesa(Transacao transacao){
        super(transacao);
        categoria = Categoria.OUTRO;
    }

    public void setCategoria(int opcao) throws CategoriaNaoDefinidaException {
        Categoria.validarCategoria(opcao, TipoTransacao.DESPESA);
        categoria =  Categoria.getCategoria(opcao, TipoTransacao.DESPESA);
    }

    @Override
    public BigDecimal calcularEfeitoSaldo() {
        return this.valor.negate(); //retorna o valor negativo, metodo negate() de BigDecimal
    }

    @Override
    public String toString() {
        return String.format("%-4d DESPESA   %-25s %-15s -%7.2f",
                identificador, nomeTrans, categoria.getNome(), valor);
    }
}
