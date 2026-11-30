package Interfaces;

import Excecoes.CategoriaNaoDefinidaException;
import Excecoes.NomeInvalidoOuNuloException;
import Excecoes.SaldoInsuficienteException;
import Excecoes.ValorInvalidoException;
import RegrasNegocio.Titular;

public interface Metodos {
    public int bemVindo(Titular titular) throws NomeInvalidoOuNuloException, SaldoInsuficienteException, ValorInvalidoException, CategoriaNaoDefinidaException;
}
