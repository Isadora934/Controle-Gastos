package Transacoes;
import RegrasNegocio.Titular;
import jdk.swing.interop.SwingInterOpUtils;

import javax.swing.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {

    Scanner sc = new Scanner(System.in);
    List<Transacoes> extrato = new ArrayList<>();
    Transacoes[] transacoes = new Transacoes[10];
    int escolha;

    Titular titular = new Titular();
    titular.abrirConta();
    titular.verificarCadastro();


    do {
        titular.menuInicial();
        escolha = sc.nextInt();
        int contador = 0;
        switch (escolha) {
            case 1:
                int opcao = titular.menuTransacoes();
                if (opcao == 1) {
                    transacoes[contador] = titular.conta.adicionarTransacao(1);
                    extrato.add(transacoes[contador]);
                    contador++;
                    if (contador == transacoes.length) {
                        transacoes = aumentarVetor(transacoes, contador);
                    }
                } else if (opcao == 2) {
                    transacoes[contador] = titular.conta.adicionarTransacao(2);
                    extrato.add(transacoes[contador]);
                    contador++;
                    if (contador == transacoes.length) {
                        transacoes = aumentarVetor(transacoes, contador);
                    }
                }
                break;
            case 2:
                System.out.println("Digite o ID da transação que você deseja alterar:");

                imprimeExtrato(extrato, titular);
                int id2 = sc.nextInt();
                id2-=1;

                int modificar = titular.menuModificacao();
                mudarTransacao(id2, modificar, extrato);

                break;
            case 3:
                System.out.println("Digite o ID da transação que você deseja remover");
                imprimeExtrato(extrato, titular);

                int id = sc.nextInt();
                id -= 1;
                BigDecimal valorRetirar = remover(id, extrato);

                if(extrato.get(id).planoDeContas.getTipo().equalsIgnoreCase("RECEITA")) {
                    titular.conta.saldo = titular.conta.saldo.subtract(valorRetirar);
                    System.out.println("Saldo atual: " + titular.conta.saldo);
                }else if (extrato.get(id).planoDeContas.getTipo().equalsIgnoreCase("DESPESA")) {
                    titular.conta.saldo = titular.conta.saldo.add(valorRetirar);
                    System.out.println("Saldo atual: " + titular.conta.saldo);
                }
                extrato.remove(id);
                break;
            case 4:
                titular.menuSaldo();
                break;
            case 5:
                titular.InicioExtrato();
                imprimeExtrato(extrato, titular);
                titular.menuSaldo(1);
                System.out.println("seu saldo atual é: " + titular.conta.getSaldo());
                break;

        }
    } while (escolha != 0);
}

public static Transacoes[] aumentarVetor(Transacoes[] transacoes, int a) {
    int b = 2 * a;
    Transacoes[] vetorMaior = new Transacoes[b];
    for (int i = 0; i < transacoes.length; i++) {
        vetorMaior[i] = transacoes[i];
    }

    return vetorMaior;
}

public static void imprimeExtrato(List<Transacoes> extrato, Titular titular) {
    for (Transacoes t : extrato) {
        System.out.println(t + "  " + titular.conta.saldo); //chama o tostring especifico
    }

}
    public static BigDecimal remover(int id, List<Transacoes> extrato){
        BigDecimal valorRetirar = extrato.get(id).valor;
        return valorRetirar;
    }

protected static void mudarTransacao(int id, int modificacao, List<Transacoes> extrato) {
        Scanner sc = new Scanner(System.in);
        switch (modificacao) {
            case 1:
                System.out.println("Defina novo nome:");
                 extrato.get(id).nomeTrans = sc.nextLine();
                 break;
            case 2:
                System.out.println("Defina nova descrição:");
                extrato.get(id).descricao =  sc.nextLine();
                break;
            case 3:
            System.out.println("Defina novo valor:");
            extrato.get(id).valor = sc.nextBigDecimal();
                break;
            case 4:
                System.out.println("Defina nova categoria:");
                String novoNome =  sc.nextLine();
                extrato.get(id).planoDeContas.setNomeCat(novoNome);
        }

    }

}
