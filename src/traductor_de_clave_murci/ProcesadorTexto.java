/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package traductor_de_clave_murci;
/**
 *
 * @author Usuario
 */


public class ProcesadorTexto {

    public static class ResultadoAnalisis {
        public int longitud;
        public int totalPalabras;
        public char primeraLetra;
        public char ultimaLetra;
        public char letraCentral;
        public String primeraPalabra = "";
        public String palabraCentral = "";
        public String ultimaPalabra = "";
        public int cA, cE, cI, cO, cU;
        public int palabrasPar;
        public int palabrasImpar;
        public String traduccionMurcielago = "";
    }

    public static ResultadoAnalisis analizar(String texto) {
        ResultadoAnalisis res = new ResultadoAnalisis();
        if (texto == null || texto.isEmpty()) {
            return res;
        }

        // 1. Longitud
        res.longitud = texto.length();

        // 2. Palabras
        String[] palabras = texto.trim().split("\\s+");
        res.totalPalabras = texto.trim().isEmpty() ? 0 : palabras.length;

        // 3. Letras
        res.primeraLetra = texto.charAt(0);
        res.ultimaLetra = texto.charAt(res.longitud - 1);
        res.letraCentral = texto.charAt(res.longitud / 2);

        // 4. Palabras clave
        if (res.totalPalabras > 0) {
            res.primeraPalabra = palabras[0];
            res.palabraCentral = palabras[res.totalPalabras / 2];
            res.ultimaPalabra = palabras[res.totalPalabras - 1];
        }

        // 5. Conteo de vocales
        for (char c : texto.toCharArray()) {
            char lower = Character.toLowerCase(c);
            if (lower == 'a' || lower == 'á') res.cA++;
            if (lower == 'e' || lower == 'é') res.cE++;
            if (lower == 'i' || lower == 'í') res.cI++;
            if (lower == 'o' || lower == 'ó') res.cO++;
            if (lower == 'u' || lower == 'ú' || lower == 'ü') res.cU++;
        }

        // 6. Palabras par e impar
        if (res.totalPalabras > 0 && !palabras[0].isEmpty()) {
            for (String p : palabras) {
                if (p.length() % 2 == 0) {
                    res.palabrasPar++;
                } else {
                    res.palabrasImpar++;
                }
            }
        }

        // 7. Traducción
        res.traduccionMurcielago = traducirMurcielago(texto);

        return res;
    }

    public static String traducirMurcielago(String texto) {
        StringBuilder resultado = new StringBuilder();
        for (char c : texto.toCharArray()) {
            char lower = Character.toLowerCase(c);
            char trad = c;
            switch (lower) {
                case 'm': trad = '0'; break;
                case 'u': case 'ú': case 'ü': trad = '1'; break;
                case 'r': trad = '2'; break;
                case 'c': trad = '3'; break;
                case 'i': case 'í': trad = '4'; break;
                case 'e': case 'é': trad = '5'; break;
                case 'l': trad = '6'; break;
                case 'a': case 'á': trad = '7'; break;
                case 'g': trad = '8'; break;
                case 'o': case 'ó': trad = '9'; break;
            }
            resultado.append(trad);
        }
        return resultado.toString();
    }
}