import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Pontszamok {

    public static void main(String[] args) {
        System.out.println("Legnagyobb pontszám:");
        System.out.println(legnagyobb(beolvas("pontszamok.txt")));
        System.out.println("Legkisebb pontszám:");
        System.out.println(legkisebb(beolvas("pontszamok.txt")));
        System.out.println("Osztály létszám:");
        System.out.println(osztalyLetszam("pontszamok.txt"));
        System.out.println("Különböző osztályok:");
        System.out.println(kulonbozoOsztalyok("pontszamok.txt"));
        System.out.println("Pontszámok duplázása (módosítottak):");
        System.out.println(duplaz(beolvas("pontszamok.txt")));
    }

    public static List<Integer> beolvas(String fajl) {
        List<Integer> szamok = new ArrayList<>();

        try {
            List<String> sorok = Files.readAllLines(Path.of(fajl));

            for (String sor : sorok) {
                String[] adatok = sor.split(" ");
                szamok.add(Integer.parseInt(adatok[1]));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return Collections.unmodifiableList(szamok);
    }

    public static int legnagyobb(List<Integer> lista){
        int legnagyobb = 0;
        for (Integer i : lista) {
            if (i > legnagyobb) {
                legnagyobb = i;
            }
        }
        return legnagyobb;
    }

    public static int legkisebb(List<Integer> lista){
        int legkisebb = Integer.MAX_VALUE;
        for (Integer i : lista) {
            if (i < legkisebb) {
                legkisebb = i;
            }
        }
        return legkisebb;
    }

    public static Map<String, Integer> osztalyLetszam(String fajlNev){

        HashMap<String, Integer> diakokOsztalyokhoz = new HashMap<>();

        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlNev));

            for (String sor : sorok) {
                String[] adatok = sor.split(" ");

                if (diakokOsztalyokhoz.containsKey(adatok[0])) {
                    diakokOsztalyokhoz.put(adatok[0], diakokOsztalyokhoz.get(adatok[0]) + 1);
                } else {
                    diakokOsztalyokhoz.put(adatok[0], 1);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return diakokOsztalyokhoz;
    }

    public static Set<String> kulonbozoOsztalyok(String fajlNev){

        HashSet<String> osztalyok = new HashSet<String>();
        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlNev));

            for (String sor : sorok) {
                String[] adatok = sor.split(" ");

                osztalyok.add(adatok[0]);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return osztalyok;
    }

    public static List<Integer> duplaz(List<Integer> lista){

    List<Integer> ujLista = new ArrayList<>();

        for (int i = 0; i < lista.size(); i++) {
            int szam = lista.get(i);
            ujLista.add(szam*=2);
        }

        return List.copyOf(ujLista);
    }

}
