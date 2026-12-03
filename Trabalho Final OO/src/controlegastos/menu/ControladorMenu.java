package controlegastos.menu;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.TransacaoInvalidaException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.regrasnegocio.Titular;
import java.math.BigDecimal;
import java.util.Scanner;

public class ControladorMenu {
    public static int menuPrincipal(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuPrincipal(titular);   // Mostra o Menu
        int escolha = MenuConsole.lerInteiro(sc);  // O usuário escolhe o que deseja fazer
        switch (escolha) {
            case 0:
                break;
            case 1: // Nova transacao - pode ser Receita(1) ou Despesa(2)
                menuNovaTransacao(titular, sc);
                break;

            case 2: // Alteracao de Transacao - há várias opcoes dentro do metodo mudarTransacao ver linha 106
                menuAlterarTransacao(titular, sc);
                break;

            case 3: // Remove alguma Transacao e faz a atualizacao do saldo automaticamente
                menuRemoverTransacao(titular, sc);
                break;

            case 4: // Verificar saldo
                extracted(titular);
                break;

            case 5: //Imprimir saldo
                MenuConsole.imprimirExtrato(titular);
                break;

            default:
                System.out.println("Entrada incorreta, tente novamente!");
                break;
        }
        return escolha;
    }

    private static void extracted(Titular titular) {
        MenuConsole.mostrarMenuSaldo(titular);
    }

    public static void menuNovaTransacao(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuNovaTransacoes();
        int tipo = MenuConsole.lerInteiro(sc); // 1 cria receita; 2 cria despesa
        if (tipo == 1 || tipo == 2) {
            System.out.println("Nome: ");
            String nomeTransacao = sc.nextLine();
            System.out.println("Descrição: ");
            String descricaoTransacao = sc.nextLine();

            System.out.println("Categoria: ");
            int categoriaTransacao = MenuConsole.lerInteiro(sc);
            System.out.println("Valor: ");
            BigDecimal valorTransacao = MenuConsole.lerValor(sc);

            try {
                titular.getConta().adicionarTransacao(tipo, nomeTransacao, descricaoTransacao, categoriaTransacao, valorTransacao);
            } catch (CategoriaNaoDefinidaException | NomeInvalidoOuNuloException | ValorInvalidoException |
                     SaldoInsuficienteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void menuAlterarTransacao(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuAlterarTransacao(titular.getConta().extrato);
        int id = MenuConsole.lerInteiro(sc);
        int indice;
        try {
            indice = titular.getConta().pesquisarTransacao(id);
        } catch (TransacaoInvalidaException e){
            System.out.println(e.getMessage());
            return;
        }
        MenuConsole.mostraMenuEscolhaModificacao();
        int modificacao = MenuConsole.lerInteiro(sc);

        switch (modificacao) {
            case 1:
                System.out.println("Defina novo nome:");
                String nomeTransacao = sc.nextLine();
                try {
                    titular.getConta().extrato.get(indice).setNome(nomeTransacao);
                } catch (NomeInvalidoOuNuloException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 2:
                System.out.println("Defina novo valor:");
                BigDecimal valor = MenuConsole.lerValor(sc);
                try {
                    titular.getConta().extrato.get(indice).setValor(valor, titular.getConta());
                } catch (ValorInvalidoException | SaldoInsuficienteException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 3:
                System.out.println("Defina novo descricao:");
                String descricaoTransacao = sc.nextLine();
                try {
                    titular.getConta().extrato.get(indice).setDescricao(descricaoTransacao);
                } catch (NomeInvalidoOuNuloException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 4:
                System.out.println("Defina novo categoria:");
                int categoriaTransacao = MenuConsole.lerInteiro(sc);
                try {
                    titular.getConta().extrato.get(indice).setCategoria(categoriaTransacao);
                } catch (CategoriaNaoDefinidaException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 5:
               try {
                   titular.getConta().mudarTipoTransacao(titular.getConta().extrato.get(indice), indice);
               } catch (SaldoInsuficienteException e) {
                   System.out.println(e.getMessage());
               }
               break;
            default:
                System.out.println("Entrada incorreta, tente novamente!");
                break;
        }
    }

    public static void menuRemoverTransacao(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuRemoverTransacao(titular.getConta().extrato);
        int id = MenuConsole.lerInteiro(sc);
        try {
            titular.getConta().RemoverTransacao(id);
        } catch (TransacaoInvalidaException | SaldoInsuficienteException e){
            System.out.println(e.getMessage());
        }

    }

    public static String menuInicial(Scanner sc) {
        MenuConsole.menuCadastroUp();
        System.out.println("Informe seu nome: ");
        String nome = sc.nextLine();
        MenuConsole.menuCadastroDw();
        return nome;
    }
}
