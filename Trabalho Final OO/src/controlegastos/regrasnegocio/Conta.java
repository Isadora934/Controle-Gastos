package controlegastos.regrasnegocio;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.excecoes.TransacaoInvalidaException;
import controlegastos.transacoes.Despesa;
import controlegastos.transacoes.Receita;
import controlegastos.transacoes.Transacao;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Conta {

    protected BigDecimal saldo;
    public List <Transacao> extrato;

    public Conta() {
        this.extrato = new  ArrayList<>();
        saldo = BigDecimal.ZERO;
    }


    public BigDecimal getSaldo() {
        return saldo;
    }

    public void corrigirSaldo(Transacao t) throws SaldoInsuficienteException {
        BigDecimal mult = BigDecimal.valueOf(2);
        if(t instanceof Receita){
            BigDecimal saldotemporario = saldo.subtract(t.getValor().multiply(mult));
            validarSaldo(saldotemporario);
            saldo = saldotemporario;
        }else if(t instanceof Despesa){
            BigDecimal saldoTemporario = saldo.add(t.getValor().multiply(mult));
            validarSaldo(saldoTemporario);
            saldo = saldoTemporario;
        }
    }

    public void corrigirSaldo(BigDecimal valorAntigo, BigDecimal valorNovo, Transacao t) throws SaldoInsuficienteException {
        if(t instanceof Receita){
         BigDecimal saldoTemporario = saldo.subtract(valorAntigo);
         saldoTemporario = saldoTemporario.add(valorNovo);
         validarSaldo(saldoTemporario);
         saldo = saldoTemporario;
        } else if(t instanceof Despesa){
         BigDecimal saldoTemporario = saldo.add(valorAntigo);
         saldoTemporario = saldoTemporario.subtract(valorNovo);
         validarSaldo(saldoTemporario);
         saldo = saldoTemporario;
        }
    }

    public void adicionarTransacao(int tipo, String nome, String descricao, int categoria, BigDecimal valor) throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException, SaldoInsuficienteException {
        Transacao.validarTransacao(tipo, nome, descricao, categoria, valor);
        if (tipo == 1){
            saldo = saldo.add(valor);
            Transacao receita = new Receita(nome, descricao, valor, categoria);
            extrato.add(receita);
        } else{
            validarSaldo(saldo.subtract(valor));
            saldo =  saldo.subtract(valor);
            Transacao despesa = new Despesa(nome, descricao, valor, categoria);
            extrato.add(despesa);
        }
    }

    public void mudarTipoTransacao(Transacao antiga, int indice) throws SaldoInsuficienteException {
        Transacao nova;
        if(antiga instanceof Receita) {
            corrigirSaldo(antiga);
            nova = new Despesa(antiga);
            nova.setIdentificador(antiga.getIdentificador());
            extrato.set(indice, nova);
        }else if (antiga instanceof Despesa) {
            corrigirSaldo(antiga);
            nova = new Receita(antiga);
            nova.setIdentificador(antiga.getIdentificador());
            extrato.set(indice, nova);
        }
    }

    private void atualizaSaldoPosRemocao(Transacao t)throws SaldoInsuficienteException{
        if(t instanceof Receita) {
            BigDecimal saldoTemporario = saldo.subtract(t.getValor());
            validarSaldo(saldoTemporario);
            saldo = saldoTemporario;
        }else if (t instanceof Despesa) {
            BigDecimal saldoTemporario = saldo.add(t.getValor());
            validarSaldo(saldoTemporario);
            saldo = saldoTemporario;
        }
    }

    private void validarSaldo(BigDecimal valor) throws SaldoInsuficienteException {
            if (valor.compareTo(BigDecimal.ZERO) >= 0) return;
            throw new SaldoInsuficienteException("recusada; saldo continua R$ " + saldo.setScale(2, RoundingMode.HALF_UP) + "\n");
    }

    public int pesquisarTransacao(int id) throws TransacaoInvalidaException {
        for (Transacao t : extrato){
            if (t.getIdentificador() == id){
                return extrato.indexOf(t);
            }
        }
        throw new TransacaoInvalidaException("Recusado; Índice inválido ou transação inexistente");
    }

    public void RemoverTransacao(int id) throws TransacaoInvalidaException, SaldoInsuficienteException {
        atualizaSaldoPosRemocao(extrato.get(pesquisarTransacao(id)));
        extrato.remove(pesquisarTransacao(id));
    }
}
