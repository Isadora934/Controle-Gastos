package Transacoes;

import excecoes.NomeInvalidoOuNuloException;
import excecoes.ValorInvalidoException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Transacoes{
    private static int contador = 0; //

    //protected para as clases filhas conseguirem acessar
    protected  int identificador;
    protected  String nomeTrans;
    protected  String descricao;
    protected  String data;
    protected  Categoria planoDeContas;
    protected  BigDecimal valor;

    public Transacoes(String nome, String descricao, BigDecimal valor, Categoria categoria) throws NomeInvalidoOuNuloException {
        //faltam as exceções, mas acho que isso pode ficar na classe de exceções
        contador++; //aqui contador recebe 1 toda que uma nova Transação é criada
        this.identificador = contador;
        this.nomeTrans = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.planoDeContas = categoria;

        LocalDate dataHoje = LocalDate.now();
        DateTimeFormatter dataCorreta = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        data = dataHoje.format(dataCorreta);

        if (nomeTrans == null || nomeTrans.isBlank()) {
            throw new NomeInvalidoOuNuloException("Preencha o nome da transacao. \n");
        }
        if (descricao == null || descricao.isBlank()){
            throw new NomeInvalidoOuNuloException("Preencha a descricao da transacao. \n");
        }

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
    public  Categoria getPlanoDeContas() {
        return planoDeContas;
    }

    public void setNomeTrans(String nomeTrans) {
        this.nomeTrans = nomeTrans;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPlanoDeContas(String nomeCategoria) {
        this.planoDeContas.setNomeCat(nomeCategoria);
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public void atualizar(BigDecimal valor) {
        this.valor = valor;

    }
    void setValor(BigDecimal valor) throws ValorInvalidoException {
        // unico atributo que pode ter o valor alterado
        this.valor = valor;

        if (valor.compareTo(valor) <= 0) {
            throw new ValorInvalidoException("Por favor, digite um valor maior que 0. ");
        }
    }


    public abstract BigDecimal calcularEfeitoSaldo();
}