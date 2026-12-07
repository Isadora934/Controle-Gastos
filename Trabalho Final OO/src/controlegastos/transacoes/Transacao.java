package controlegastos.transacoes;

import controlegastos.excecoes.*;
import controlegastos.regrasnegocio.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Transacao {
    private static int contador = 0; //

    //protected para as clases filhas conseguirem acessar
    int identificador;
    String nomeTrans;
    String descricao;
    String data;
    Categoria categoria;
    BigDecimal valor;

    public Transacao(String nome, String descricao, BigDecimal valor){
        //faltam as exceções, mas acho que isso pode ficar na classe de exceções
        contador++; //aqui contador recebe 1 toda vez que uma nova Transação é criada
        identificador = contador;
        nomeTrans = nome;
        this.descricao = descricao;
        this.valor = valor;

        LocalDate dataHoje = LocalDate.now();
        DateTimeFormatter dataCorreta = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        data = dataHoje.format(dataCorreta);

    }

    public Transacao(Transacao transacao){
        identificador = transacao.getIdentificador();
        nomeTrans = transacao.getNome();
        descricao = transacao.getDescricao();
        valor = transacao.getValor();
        data = transacao.getData();
    }

    public static void validarTransacao(int tipo, String nome, String descricao, int categoria, BigDecimal valor)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {

        ValidarDados.ValidarNome(nome);
        ValidarDados.ValidarDescricao(descricao);
        Categoria.validarCategoria(tipo, categoria);
        validarValor(valor);
    }

    //apenas valor usa set, pois é o único que deve ser mudado

    public int getIdentificador() {
        return identificador;
    }
    public String getNome() {
        return nomeTrans;
    }
    public String getDescricao() {
        return descricao;
    }
    public String getData() {
        return data;
    }
    public BigDecimal getValor() {
        return valor;
    }

    public void setNome(String nomeTrans) throws NomeInvalidoOuNuloException {
        ValidarDados.ValidarNome(nomeTrans);
        this.nomeTrans = nomeTrans;
    }

    public void setValor(BigDecimal valorNovo, Conta conta) throws ValorInvalidoException, SaldoInsuficienteException {
        validarValor(valorNovo);
        conta.corrigirSaldo(valor, valorNovo, this);
        valor = valorNovo;
    }

    public void setDescricao(String descricao) throws NomeInvalidoOuNuloException {
        ValidarDados.ValidarDescricao(descricao);
        this.descricao = descricao;
    }

    public void setCategoria(int opcao) throws CategoriaNaoDefinidaException {
    }

    public Categoria getTipoCategoria() {
        return categoria;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    private static void validarValor(BigDecimal valor) throws ValorInvalidoException {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("Por favor, digite um valor maior que 0. ");
        }
    }

    public abstract BigDecimal calcularEfeitoSaldo();
}
