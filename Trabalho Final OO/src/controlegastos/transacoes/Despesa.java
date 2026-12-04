package controlegastos.transacoes;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import java.math.BigDecimal;

public class Despesa  extends Transacao {

    public Despesa(String nome, String descricao, BigDecimal valor, int categoria) {
        super(nome, descricao, valor); //super() pega as informações do construtor pai (Transacoes)
        this.categoria = Categoria.getCategoria(categoria, TipoTransacao.DESPESA);
    }

    public Despesa(Transacao transacao, int categoriaNova) throws CategoriaNaoDefinidaException {
        super(transacao);
        setCategoria(categoriaNova);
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
        return String.format("%-13s %-4d DESPESA   %-25S %-25s %-15S +%7.2f",
                data, identificador, nomeTrans, descricao, categoria.getNome(), valor);
    }

    @Override
    public int getTipo(){
        return 2;
    }
}
