
import UserInterface.Form.MainForm;
import UserInterface.Form.SplashScreenForm;
import Infrastucture.tvCMD;
import Infrastucture.Tools.CMDColor; 
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Iniciar();
    }
    public static void Iniciar() {
             Scanner tvScanner = new Scanner(System.in);
            int tvIntentos = 3;
            boolean tvEsValido = false;
            System.out.println(CMDColor.CYAN + "=========================================" + CMDColor.RESET);
            System.out.println(CMDColor.BOLD_CYAN + "    SISTEMA DE SEGURIDAD EXOTROOPER      " + CMDColor.RESET);
            System.out.println(CMDColor.CYAN + "=========================================" + CMDColor.RESET);
            
        while (tvIntentos > 0) {
            System.out.print(CMDColor.YELLOW + "Ingrese Usuario: " + CMDColor.RESET);
            String tvUsuario = tvScanner.nextLine();

            System.out.print(CMDColor.YELLOW + "Ingrese Clave: " + CMDColor.RESET);
            String tvClave = tvScanner.nextLine();

            if (tvUsuario.equals("patmic") && tvClave.equals("123")) {
                tvCMD.tvWriteLog(CMDColor.GREEN +"Acceso concedido para usuario: " + tvUsuario, "GOOD"+ CMDColor.RESET);
                tvEsValido = true;
                break;
            } else {
                tvIntentos--;
                tvCMD.tvWriteLog(CMDColor.BOLD_RED +"Acceso denegado. Intentos restantes: " + tvIntentos, "ERROR" + CMDColor.RESET);
                System.out.println(CMDColor.BOLD_RED + "(!) Credenciales incorrectas." + CMDColor.RESET);
                System.out.println(CMDColor.PURPLE + "-----------------------------------------" + CMDColor.RESET);
            }
        }

        tvScanner.close();

        if (tvEsValido) {
            System.out.println(CMDColor.BOLD_GREEN + ">> Iniciando interfaz gráfica..." + CMDColor.RESET);
            SplashScreenForm.show();
            javax.swing.SwingUtilities.invokeLater(() -> {
                new MainForm(" Gestión de EXOTROOPER");
            });
        } else {
            System.out.println(CMDColor.BOLD_RED + "SISTEMA BLOQUEADO. Aplicación terminada." + CMDColor.RESET);
            System.exit(0);
        }
    
    }
    
    public void MostrarGrilla() {
        // Lógica para mostrar la grilla
    }
}

