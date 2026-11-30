package Transacoes;
import Excecoes.CategoriaNaoDefinidaException;
import Excecoes.NomeInvalidoOuNuloException;
import RegrasNegocio.Conta;

import java.math.BigDecimal;

public class Despesa  extends Transacoes {

    String[] categorias = {"LUZ", "MORADIA", "ÁGUA", "COMUNICAÇÕES",
            "ALIMENTAÇÃO", "TRANSPORTE", "SAÚDE", "EDUCAÇÃO", "LAZER"};


    public Despesa(String nome, String descricao, BigDecimal valor, Categoria categoria)throws NomeInvalidoOuNuloException {
        super(nome, descricao, valor, categoria); //super() pega as informações do construtor pai (Transacoes)
    }

    public boolean verficarCategoria() throws CategoriaNaoDefinidaException{
    	Despesa despesa = this;
        for(int i = 0; i < categorias.length; i++){
            if(despesa.planoDeContas.getNomeCat().equalsIgnoreCase(categorias[i])) {
            	return true;
            } 
        }
        throw new CategoriaNaoDefinidaException("recusada; saldo continua R$ " + Conta.getSaldo());
    }

    @Override
    public BigDecimal calcularEfeitoSaldo() {
        return this.valor.negate(); //retorna o valor negativo, metodo negate() de BigDecimal
    }

    @Override
    public String toString() {
        return String.format("%-4d DESPESA   %-25s %-15s -%7.2f",
                identificador, nomeTrans, planoDeContas.getNomeCat(), valor);
    }

}