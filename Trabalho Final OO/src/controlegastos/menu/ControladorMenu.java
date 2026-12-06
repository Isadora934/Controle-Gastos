package controlegastos.menu;
import controlegastos.regrasnegocio.Titular;
import java.util.Scanner;
public interface ControladorMenu {
   int menuPrincipal(Titular titular, Scanner sc);
   int menuNovaTransacao(Titular titular, Scanner sc);
   int menuAlterarTransacao(Titular titular, Scanner sc);
   int menuRemoverTransacao(Titular titular, Scanner sc);
   String menuInicial(Scanner sc);
}
