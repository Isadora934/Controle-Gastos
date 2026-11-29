package RegrasNegocio;

import Transacoes.Categoria;
import Transacoes.Transacoes;
import Transacoes.Receita;
import Transacoes.Despesa;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;


public class Conta {

    public BigDecimal saldo;
    Scanner sc = new Scanner(System.in);

    public Conta() {
        saldo = BigDecimal.ZERO;
    }

    public Transacoes adicionarTransacao(int escolha) {
        if (escolha == 1) {
            return cadastroTransacoes(1);
        } else {
            return cadastroTransacoes(2);
        }
    }

    protected Transacoes cadastroTransacoes(int tipo) {

        System.out.println("Nome: ");
        String nomeTransacao = sc.nextLine();
        System.out.println("Categoria: ");
        String descricaoTransacao = sc.nextLine();
        System.out.println("Valor: ");
        BigDecimal valorTransacao = sc.nextBigDecimal();
        sc.nextLine();

        if (tipo == 1) {
            Categoria categoria = new Categoria(descricaoTransacao, "RECEITA");
            Receita receita = new Receita(nomeTransacao, descricaoTransacao, valorTransacao, categoria);
            saldo = saldo.add(valorTransacao);
            return receita;
        } else {
            Categoria categoria = new Categoria(descricaoTransacao, "DESPESA");
            Despesa despesa = new Despesa(nomeTransacao, descricaoTransacao, valorTransacao, categoria);
            saldo = saldo.subtract(valorTransacao);
            return despesa;
        }

    }

    public BigDecimal getSaldo() {
        return saldo;
    }

}
//
//    public void setSaldo(BigDecimal saldo) {
//        this.saldo = saldo;
//    }
//
//    public void imprimirExtrato(){}
//
//    public void atualizarTrans(BigDecimal valor){
//    }
//
//    public void remover(int id){}

