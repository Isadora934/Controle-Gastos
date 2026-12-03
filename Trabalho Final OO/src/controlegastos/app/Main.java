package controlegastos.app;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.menu.ControladorMenu;
import controlegastos.regrasnegocio.Titular;
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         Titular titular = null;
         do {
             String nome = ControladorMenu.menuInicial(sc);
             try {
                 titular = new Titular(nome);
             } catch (NomeInvalidoOuNuloException e) {
                 System.out.println(e.getMessage());
             }
         } while (titular == null);

         int escolha;

         do {
             // O usuário escolhe o que deseja fazer
             escolha = ControladorMenu.menuPrincipal(titular, sc);
         } while (escolha != 0); //Enquanto o usuário não digita 0 o ciclo se repete
     }
}