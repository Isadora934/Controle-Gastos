package Transacoes;
import Excecoes.CategoriaNaoDefinidaException;
import Excecoes.NomeInvalidoOuNuloException;
import Excecoes.SaldoInsuficienteException;
import Excecoes.ValorInvalidoException;
import RegrasNegocio.Titular;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws NomeInvalidoOuNuloException, SaldoInsuficienteException, CategoriaNaoDefinidaException, ValorInvalidoException {

    Scanner sc = new Scanner(System.in);
    int escolha;

    Titular titular = new Titular();
    titular.abrirConta();
    titular.verificarCadastro();

    do {
        // O usuário escolhe o que deseja fazer
        escolha = titular.bemVindo(titular);
    } while (escolha != 0); //Enquanto o usuario não digita 0 o ciclo se repete

   }

    public static Transacoes[] aumentarVetor(Transacoes[] transacoes, int a) {
        int b = 2 * a;
        Transacoes[] vetorMaior = new Transacoes[b];
        System.arraycopy(transacoes, 0, vetorMaior, 0, transacoes.length);
        return vetorMaior;
    } // Aumenta o vetor transacoes para que possa receber quantas o usuario quiser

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
