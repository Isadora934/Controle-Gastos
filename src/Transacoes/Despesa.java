package Transacoes;

import java.math.BigDecimal;

public class Despesa  extends Transacoes {

    public Despesa(String nome, String descricao, BigDecimal valor, Categoria categoria) {
        super(nome, descricao, valor, categoria); //super() pega as informações do construtor pai (Transacoes)
    }

    @Override
    public BigDecimal calcularEfeitoSaldo() {
        return this.valor.negate(); //retorna o valor negativo, metodo negate() de BigDecimal
    }

    @Override
    public String toString() {
        return String.format("%-4d DESPESA   %-25s %-15s -%10.2f",
                identificador, nomeTrans, planoDeContas.getNomeCat(), valor);
    }

}