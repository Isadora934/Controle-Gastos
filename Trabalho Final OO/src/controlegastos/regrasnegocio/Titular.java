package controlegastos.regrasnegocio;

import controlegastos.excecoes.NomeInvalidoOuNuloException;

public class Titular {
    protected Conta conta = new Conta();
    private final String nome;

    public Titular(String nome) throws NomeInvalidoOuNuloException {
        ValidarDados.ValidarNome(nome);
        this.nome = nome;
    }

    public Conta getConta() {
        return conta;
    }

    public String getNome() {
        return nome;
    }

}