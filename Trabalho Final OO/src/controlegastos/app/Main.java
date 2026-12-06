package controlegastos.app;
import controlegastos.excecoes.*;
import controlegastos.menu.ControladorMenu;
import controlegastos.menu.ControladorMenuConsole;
import controlegastos.regrasnegocio.Titular;
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         ControladorMenu controlador = new ControladorMenuConsole();
         Titular titular = null;
         do {
             String nome = controlador.menuInicial(sc);
             try {
                 titular = new Titular(nome);
             } catch (NomeInvalidoOuNuloException e) {
                 System.out.println(e.getMessage());
             }
         } while (titular == null);

         int escolha;

         do {
             // O usuário escolhe o que deseja fazer
             escolha = controlador.menuPrincipal(titular, sc);
         } while (escolha != 0); //Enquanto o usuário não digita 0 o ciclo se repete
     }
}