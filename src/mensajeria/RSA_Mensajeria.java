/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mensajeria;

/**
 *
 * @author marcs
 */
import java.math.BigInteger;
import java.util.*;
import java.io.*;
import java.util.Base64;

public class RSA_Mensajeria {

    private static final int p = 5, q = 13;
    private static final BigInteger n = BigInteger.valueOf(p * q); // 65
    private static final BigInteger e = BigInteger.valueOf(5);     // pública
    private static final BigInteger d = BigInteger.valueOf(29);    // privada

    // Convierte caracter a número
    public static int caracterANumero(char c) {
        if (Character.isLetter(c)) return Character.toUpperCase(c) - 'A' + 1;
        else if (c == ' ') return 27;
        else if (Character.isDigit(c)) return c - '0' + 28;
        else return -1;
    }

    // Convierte número a caracter
    public static char numeroACaracter(int num) {
        if (num >= 1 && num <= 26) return (char) ('A' + num - 1);
        else if (num == 27) return ' ';
        else if (num >= 28 && num <= 37) return (char) ('0' + (num - 28));
        else return '?';
    }

    // Cifrado RSA + Base64
    public static String cifrarTexto(String texto) {
        ArrayList<byte[]> listaBytesCifrado = new ArrayList<>();
        for (char c : texto.toCharArray()) {
            int valor = caracterANumero(c);
            if (valor == -1) continue;
            BigInteger m = BigInteger.valueOf(valor);
            BigInteger cifrado = m.modPow(e, n);
            listaBytesCifrado.add(cifrado.toByteArray());
        }

        // unir con separador 0
        int totalLength = 0;
        for (byte[] arr : listaBytesCifrado) totalLength += arr.length + 1;
        byte[] todosBytes = new byte[totalLength];
        int pos = 0;
        for (byte[] arr : listaBytesCifrado) {
            System.arraycopy(arr, 0, todosBytes, pos, arr.length);
            pos += arr.length;
            todosBytes[pos++] = 0;
        }
        return Base64.getEncoder().encodeToString(todosBytes);
    }

    // Descifrado RSA
    public static String descifrarTexto(String base64Cifrado) {
        byte[] bytesDecodificados = Base64.getDecoder().decode(base64Cifrado);

        ArrayList<BigInteger> listaCifradoDesc = new ArrayList<>();
        ArrayList<Byte> temp = new ArrayList<>();

        for (byte b : bytesDecodificados) {
            if (b != 0) temp.add(b);
            else {
                byte[] arr = new byte[temp.size()];
                for (int i = 0; i < temp.size(); i++) arr[i] = temp.get(i);
                temp.clear();
                listaCifradoDesc.add(new BigInteger(arr));
            }
        }

        StringBuilder textoDescifrado = new StringBuilder();
        for (BigInteger cifrado : listaCifradoDesc) {
            BigInteger m = cifrado.modPow(d, n);
            textoDescifrado.append(numeroACaracter(m.intValue()));
        }
        return textoDescifrado.toString();
    }
}
