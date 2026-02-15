/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mensajeria;

import java.io.File;

public class UsuarioOnline {
    private String nombre;
    private String rutaCarpeta;

    public UsuarioOnline(String nombre, String rutaCarpeta) {
        this.nombre = nombre;
        this.rutaCarpeta = rutaCarpeta;
    }

    public void conectar() {
        try {
            File archivo = new File(rutaCarpeta + "\\online_" + nombre + ".log");
            if (archivo.createNewFile()) {
                System.out.println("* Usuario [" + nombre + "] marcado como EN LÍNEA ✓");
            }
        } catch (Exception e) {
            System.out.println("! Error al registrar usuario en línea: " + e.getMessage());
        }
    }

    public void desconectar() {
        try {
            File archivo = new File(rutaCarpeta + "\\online_" + nombre + ".log");
            archivo.delete();
            System.out.println("* Usuario [" + nombre + "] desconectado correctamente ✗");
        } catch (Exception e) {
            System.out.println("! Error al desconectar usuario: " + e.getMessage());
        }
    }

    public void mostrarUsuariosEnLinea() {
        File carpeta = new File(rutaCarpeta);
        File[] archivos = carpeta.listFiles((dir, name) -> name.startsWith("online_") && name.endsWith(".log"));

        System.out.println("|-------------------------------------|");
        System.out.println("|        USUARIOS EN LÍNEA 🔵        |");
        System.out.println("|-------------------------------------|");
        if (archivos != null && archivos.length > 0) {
            for (File f : archivos) {
                String nombre = f.getName().replace("online_", "").replace(".log", "");
                System.out.println("| • " + nombre);
            }
        } else {
            System.out.println("| (ninguno conectado)");
        }
        System.out.println("|-------------------------------------|");
    }
}
