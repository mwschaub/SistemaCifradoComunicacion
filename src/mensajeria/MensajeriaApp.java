/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mensajeria;

/**
 *
 * @author marcs
 */
import java.io.*;
import java.util.Scanner;

public class MensajeriaApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String rutaCarpeta = "\\\\192.168.0.2\\MensajeriaCompartida";

        System.out.println("|=====================================|");
        System.out.println("|     SISTEMA DE MENSAJERÍA LOCAL     |");
        System.out.println("|=====================================|");
        System.out.print("Ingrese su nombre de usuario $ ");
        String usuario = sc.nextLine();

        UsuarioOnline u = new UsuarioOnline(usuario, rutaCarpeta);
        u.conectar();

        int opcion;
        do {
            System.out.println("\n|========= MENÚ PRINCIPAL =========|");
            System.out.println("| 1 | Ver usuarios en línea");
            System.out.println("| 2 | Enviar mensaje (RSA)");
            System.out.println("| 3 | Leer mensajes recibidos");
            System.out.println("| 4 | Salir del sistema");
            System.out.println("|==================================|");
            System.out.print("Seleccione una opción -> ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    u.mostrarUsuariosEnLinea();
                    break;

                case 2:
                    System.out.print("Nombre del destinatario -> ");
                    String destinatario = sc.nextLine();
                    System.out.print("Escriba el mensaje -> ");
                    String mensaje = sc.nextLine();

                    String cifrado = RSA_Mensajeria.cifrarTexto(mensaje);
                    String archivo = rutaCarpeta + "\\mensaje_" + usuario + "_para_" + destinatario + ".txt";
                    try (FileWriter fw = new FileWriter(archivo)) {
                        fw.write("[Remitente] " + usuario + "\n");
                        fw.write("[Destinatario] " + destinatario + "\n");
                        fw.write("[MensajeCifrado] " + cifrado + "\n");
                    }
                    System.out.println("* Mensaje cifrado guardado en la carpeta compartida ✓");
                    break;

                case 3:
                    File carpeta = new File(rutaCarpeta);
                    File[] archivos = carpeta.listFiles((dir, name) -> name.contains("_para_" + usuario + ".txt"));

                    if (archivos == null || archivos.length == 0) {
                        System.out.println("| No hay mensajes para usted 📭 |");
                        break;
                    }

                    for (File f : archivos) {
                        BufferedReader br = new BufferedReader(new FileReader(f));
                        String linea;
                        String cifradoLeido = "";
                        while ((linea = br.readLine()) != null) {
                            if (linea.startsWith("[MensajeCifrado]"))
                                cifradoLeido = linea.replace("[MensajeCifrado] ", "").trim();
                        }
                        br.close();

                        String descifrado = RSA_Mensajeria.descifrarTexto(cifradoLeido);
                        System.out.println("|---------------------------------------|");
                        System.out.println("* Archivo: " + f.getName());
                        System.out.println("* Texto descifrado: " + descifrado);
                        System.out.println("|---------------------------------------|");
                    }
                    break;

                case 4:
                    u.desconectar();
                    System.out.println("| Fin de sesión & salida exitosa |");
                    break;

                default:
                    System.out.println("| Opción no válida |");
            }

        } while (opcion != 4);
    }
}
