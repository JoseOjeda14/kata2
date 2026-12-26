package software.ulpgc.katas;

import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        String texto = "¡España Campeona!";
        byte[] utf = texto.getBytes();
        byte[] iso = texto.getBytes(StandardCharsets.ISO_8859_1);

        System.out.println("UTF Coded - UTF Decoded");
        System.out.println(new String(utf));
        System.out.println("Bytes de UTF: " + utf.length);
        System.out.println("ISO Coded - ISO Decoded");
        System.out.println(new String(iso, StandardCharsets.ISO_8859_1));
        System.out.println("Bytes de ISO: " + iso.length);
        System.out.println("UTF Coded - ISO Decoded");
        System.out.println(new String(utf, StandardCharsets.ISO_8859_1));
        System.out.println("ISO Coded - UTF Decoded");
        System.out.println(new String(iso));
    }
}
