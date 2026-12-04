package controlegastos.transacoes;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import java.math.BigDecimal;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, BigDecimal valor, int categoria){
        super(nome, descricao, valor); //super() pega as informações do construtor pai (Transações)
        this.categoria = Categoria.getCategoria(categoria, TipoTransacao.RECEITA);
    }

    public Receita(Transacao transacao, int categoriaNova) throws CategoriaNaoDefinidaException {
        super(transacao);
        setCategoria(categoriaNova);
    }

    public void setCategoria(int opcao) throws CategoriaNaoDefinidaException {
        Categoria.validarCategoria(opcao, TipoTransacao.RECEITA);
        categoria =  Categoria.getCategoria(opcao, TipoTransacao.RECEITA);
    }

    @Override //polimorfismo de sobrescrita
    public BigDecimal calcularEfeitoSaldo(){
        return this.valor;
    }


    //padronizar extrato, sem isso, as linhas podem ficar tortas
    @Override
    public String toString(){
        return String.format("%-13s %-4d RECEITA   %-25S %-25s %-15S +%7.2f",
                data, identificador, nomeTrans, descricao, categoria.getNome(), valor);
    }

    @Override
    public int getTipo(){
        return 1;
    }
    //O String.format formata como a String será mostrada no extrato, ele reserva, também, um espaço na memória para o seu correspondete. Exemplo:
    //%2d -> %2 reserva dois espaços de memória à direita; d -> decimal integer (int); referencia identificador
    // %-25 -> %-25 alinha o texto à esquerda, reserva 25 espaços na mémoria; s -> String; referencia nomeTrans
}
