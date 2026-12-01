package RegrasNegocio;

import excecoes.CategoriaNaoDefinidaException;
import excecoes.NomeInvalidoOuNuloException;
import excecoes.SaldoInsuficienteException;
import excecoes.ValorInvalidoException;
import Transacoes.Categoria;
import Transacoes.Transacoes;
import Transacoes.Receita;
import Transacoes.Despesa;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Conta {

    protected BigDecimal saldo;
    public List <Transacoes> extrato;
    private final Scanner sc;

    public Conta(Scanner sc) {
        this.extrato = new  ArrayList();
        saldo = BigDecimal.ZERO;
        this.sc = sc;
    }


    public BigDecimal getSaldo() {
        return saldo;
    }
    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public void corrigirSaldo(BigDecimal valor, Transacoes t) {
        BigDecimal mult = BigDecimal.valueOf(2);
        if(t instanceof Receita){
            saldo = saldo.add(valor.multiply(mult));
        }else if(t instanceof Despesa){
            saldo = saldo.subtract(valor.multiply(mult));
        }
    }

    public void corrigirSaldo(BigDecimal valorAntigo, BigDecimal valorNovo, Transacoes t) {
        if(t instanceof Receita){
         saldo = saldo.subtract(valorAntigo);
         saldo = saldo.add(valorNovo);
        } else if(t instanceof Despesa){
         saldo = saldo.add(valorAntigo);
         saldo = saldo.subtract(valorNovo);
        }
    }

    public Transacoes adicionarTransacao(int escolha) throws NomeInvalidoOuNuloException, ValorInvalidoException {
        if (escolha == 1) {
            return cadastroTransacoes(1);
        } else {
            return cadastroTransacoes(2);
        }
    }

    protected Transacoes cadastroTransacoes(int tipo) throws NomeInvalidoOuNuloException, ValorInvalidoException {

        System.out.println("Nome: ");
        String nomeTransacao = sc.nextLine();
        System.out.println("Descricao: ");
        String descricaoTransacao = sc.nextLine();
        System.out.println("Categoria: ");
         // mostrar possiveis categorias

        String descricaoCategoria = sc.nextLine();
        System.out.println("Valor: ");
        BigDecimal valorTransacao = new BigDecimal(sc.nextLine());

        if(valorTransacao.compareTo(BigDecimal.ZERO) == 0){
            throw new ValorInvalidoException("recusada; saldo continua R$ " +
                    saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
        }
        if (valorTransacao.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValorInvalidoException("recusada; saldo continua R$ " +
                    saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
        }

        if (tipo == 1) {
            Categoria categoria = new Categoria(descricaoCategoria);
            Receita receita = new Receita(nomeTransacao, descricaoTransacao, valorTransacao, categoria);
            saldo = saldo.add(valorTransacao);
            return receita;
        } else {
            Categoria categoria = new Categoria(descricaoCategoria);
            Despesa despesa = new Despesa(nomeTransacao, descricaoTransacao, valorTransacao, categoria);
            saldo = saldo.subtract(valorTransacao);
            return despesa;
        }

    }

    public void imprimeExtrato(List<Transacoes> extrato, Titular titular) {
        titular.infoExtrato();
        BigDecimal saldoAtual = BigDecimal.ZERO;
        for (Transacoes t : extrato) {
            saldoAtual = saldoAtual.add(t.calcularEfeitoSaldo());
            System.out.print(t); //chama o tostring especifico
            System.out.printf("    %-5.2f\n", saldoAtual);
        }
    }

    public void mudarTransacao(int indice, int modificacao, List<Transacoes> extrato) throws NomeInvalidoOuNuloException,
            ValorInvalidoException, SaldoInsuficienteException, CategoriaNaoDefinidaException {

        switch (modificacao) {
            case 1:
                System.out.println("Defina novo nome:");
                String nomeTransacao = sc.nextLine();
                extrato.get(indice).setNomeTrans(nomeTransacao);
                if(nomeTransacao == null || nomeTransacao.isBlank()) {
                    throw new NomeInvalidoOuNuloException("Recusada, aperte 0 e insira um nome válido" +
                            "- saldo continua R$ " + saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
                }
                break;
            case 2:
                System.out.println("Defina novo valor:");
                BigDecimal valorTransacao = sc.nextBigDecimal();
                sc.nextLine();
                for(Transacoes t : extrato) {
                    if (extrato.get(indice).getValor().compareTo(BigDecimal.ZERO) <= 0) {
                        throw new ValorInvalidoException("Recusada, aperte 0 e insira um valor válido " +
                                "- saldo continua R$ " + saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
                    }
                    if (saldo.subtract(extrato.get(indice).getValor()).compareTo(BigDecimal.ZERO) <= 0) {
                        throw new SaldoInsuficienteException("Recusada, aperte 0 e insira um valor válido " +
                                "- saldo continua R$ " + saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
                    }
                corrigirSaldo(extrato.get(indice).getValor(), valorTransacao, extrato.get(indice));
                extrato.get(indice).atualizar(valorTransacao);

                }
                break;
            case 3:
                System.out.println("Defina nova categoria:");
                String novoNome =  sc.nextLine();
                if(novoNome == null || novoNome.isBlank()) {
                    throw new CategoriaNaoDefinidaException("Preencha o nome da transação. \n");
                }
                extrato.get(indice).setPlanoDeContas(novoNome);
                break;
            case 4:
                for (Transacoes t : extrato) {
                    if (saldo.subtract(extrato.get(indice).getValor()).compareTo(BigDecimal.ZERO) <= 0) {
                        throw new SaldoInsuficienteException("Recusada, aperte 0 e insira um valor válido " +
                            "- saldo continua R$ " + saldo.setScale(2, RoundingMode.HALF_UP) + "\n");

                }
            }
                extrato.set(indice, atualizarDados(extrato.get(indice)));
                corrigirSaldo(extrato.get(indice).getValor(), extrato.get(indice));
        }
    }

    public Transacoes atualizarDados(Transacoes antiga) throws NomeInvalidoOuNuloException {
        Transacoes nova;
        if(antiga instanceof Receita) {
            nova = new Despesa(antiga.getNome(), antiga.getDescricao(), antiga.getValor(), antiga.getPlanoDeContas());
            nova.setIdentificador(antiga.getIdentificador());
            return nova;
        }else if (antiga instanceof Despesa) {
            nova = new Receita(antiga.getNome(), antiga.getDescricao(), antiga.getValor(), antiga.getPlanoDeContas());
            nova.setIdentificador(antiga.getIdentificador());
            return nova;
        }
        return null;
    }

    public void atualizaSaldoPosRemocao(Transacoes t)throws ValorInvalidoException, SaldoInsuficienteException{
        if(t instanceof Receita) {
            saldo = saldo.subtract(t.getValor());
        }else if (t instanceof Despesa) {
           saldo = saldo.add(t.getValor());
        }

        if (t.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("Recusada, aperte 0 e insira um valor válido - saldo continua R$ " +
                    saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
        }
        if (saldo.subtract(t.getValor()).compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoInsuficienteException("Recusada, aperte 0 e insira um valor válido - saldo continua R$ " +
                    saldo.setScale(2,RoundingMode.HALF_UP) + "\n");
        }

    }


}