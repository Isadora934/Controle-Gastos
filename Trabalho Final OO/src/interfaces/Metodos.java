package interfaces;

import excecoes.CategoriaNaoDefinidaException;
import excecoes.NomeInvalidoOuNuloException;
import excecoes.SaldoInsuficienteException;
import excecoes.ValorInvalidoException;
import RegrasNegocio.Titular;

public interface Metodos {
    public int bemVindo(Titular titular) throws NomeInvalidoOuNuloException, SaldoInsuficienteException, ValorInvalidoException, CategoriaNaoDefinidaException;
}
