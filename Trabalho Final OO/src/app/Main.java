package app;
import excecoes.CategoriaNaoDefinidaException;
import excecoes.NomeInvalidoOuNuloException;
import excecoes.SaldoInsuficienteException;
import excecoes.ValorInvalidoException;
import RegrasNegocio.Titular;
import Transacoes.Transacoes;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static final Scanner SC = new Scanner(System.in);

    static void main(String[] args) throws NomeInvalidoOuNuloException, SaldoInsuficienteException, CategoriaNaoDefinidaException, ValorInvalidoException {

    int escolha = -1;

    Titular titular = new Titular(Main.SC);
    titular.abrirConta();
    titular.verificarCadastro();

    do {
        try{
            escolha = titular.bemVindo(titular);

        }catch (NomeInvalidoOuNuloException | CategoriaNaoDefinidaException |
                    SaldoInsuficienteException | ValorInvalidoException ex){
                System.out.println(ex.getMessage());
            SC.nextLine();
        }
    } while (escolha != 0); //Enquanto o usuario não digita 0 o ciclo se repete

   }

    public static int acharTransacao(int id, List<Transacoes> extrato){
        int indice;
        for (Transacoes t : extrato){
            if (t.getIdentificador() == id) {
                indice = extrato.indexOf(t);
                return indice;
            }
        }
        return -1; // EXCEÇÃO
    }
}
