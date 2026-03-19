import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class PontszamokTest {

    private void fajlLetrehoz(String tartalom) throws IOException {
        FileWriter fw = new FileWriter("pontszamok.txt");
        fw.write(tartalom);
        fw.close();
    }

    @Test
    void tesztAlapeset() throws IOException {
        fajlLetrehoz("""
                A 10
                B 15
                A 8
                C 20
                B 12
                B 8
                """);

        List<Integer> lista = Pontszamok.beolvas("pontszamok.txt");

        assertEquals(6, lista.size());
        assertEquals(20, Pontszamok.legnagyobb(lista));
        assertEquals(8, Pontszamok.legkisebb(lista));

        Map<String, Integer> map = Pontszamok.osztalyLetszam("pontszamok.txt");
        assertEquals(2, map.get("A"));
        assertEquals(3, map.get("B"));
        assertEquals(1, map.get("C"));

        Set<String> set = Pontszamok.kulonbozoOsztalyok("pontszamok.txt");
        assertTrue(set.contains("A"));
        assertTrue(set.contains("B"));
        assertTrue(set.contains("C"));

        List<Integer> duplazott = Pontszamok.duplaz(lista);
        assertEquals(List.of(20, 30, 16, 40, 24, 16), duplazott);
    }

    @Test
    void tesztEgyElem() throws IOException {
        fajlLetrehoz("A 10");

        List<Integer> lista = Pontszamok.beolvas("pontszamok.txt");

        assertEquals(10, Pontszamok.legnagyobb(lista));
        assertEquals(10, Pontszamok.legkisebb(lista));

        Map<String, Integer> map = Pontszamok.osztalyLetszam("pontszamok.txt");
        assertEquals(1, map.get("A"));

        Set<String> set = Pontszamok.kulonbozoOsztalyok("pontszamok.txt");
        assertEquals(Set.of("A"), set);

        assertEquals(List.of(20), Pontszamok.duplaz(lista));
    }

    @Test
    void tesztAzonosPontok() throws IOException {
        fajlLetrehoz("""
                A 10
                B 10
                C 10
                """);

        List<Integer> lista = Pontszamok.beolvas("pontszamok.txt");

        assertEquals(10, Pontszamok.legnagyobb(lista));
        assertEquals(10, Pontszamok.legkisebb(lista));

        assertEquals(List.of(20, 20, 20), Pontszamok.duplaz(lista));
    }

    @Test
    void tesztEgyOsztaly() throws IOException {
        fajlLetrehoz("""
                B 5
                B 15
                B 25
                """);

        Map<String, Integer> map = Pontszamok.osztalyLetszam("pontszamok.txt");
        assertEquals(3, map.get("B"));
        assertEquals(1, map.size());

        Set<String> set = Pontszamok.kulonbozoOsztalyok("pontszamok.txt");
        assertEquals(Set.of("B"), set);
    }

    @Test
    void tesztNegativ() throws IOException {
        fajlLetrehoz("""
                A 0
                B -5
                C 10
                """);

        List<Integer> lista = Pontszamok.beolvas("pontszamok.txt");

        assertEquals(10, Pontszamok.legnagyobb(lista));
        assertEquals(-5, Pontszamok.legkisebb(lista));

        assertEquals(List.of(0, -10, 20), Pontszamok.duplaz(lista));
    }

    @Test
    void tesztDuplazImmutable() throws IOException {
        fajlLetrehoz("""
            A 10
            B 20
            """);

        List<Integer> eredeti = Pontszamok.beolvas("pontszamok.txt");
        List<Integer> masolat = new ArrayList<>(eredeti);

        List<Integer> duplazott = Pontszamok.duplaz(eredeti);

        // 1. Eredeti lista nem változhat meg
        assertEquals(masolat, eredeti, "Az eredeti lista módosult!");

        // 2. Új listát kell visszaadni
        assertNotSame(eredeti, duplazott, "Ugyanazt a listát adta vissza!");

        // 3. Immutable ellenőrzés (nem módosítható)
        assertThrows(UnsupportedOperationException.class, () -> {
            duplazott.add(100);
        }, "A lista módosítható, pedig immutable-nak kellene lennie!");
    }

    @Test
    void tesztDuplazTeljesImmutable() throws IOException {
        fajlLetrehoz("A 5");

        List<Integer> lista = Pontszamok.beolvas("pontszamok.txt");
        List<Integer> duplazott = Pontszamok.duplaz(lista);

        assertAll(
                () -> assertThrows(UnsupportedOperationException.class, () -> duplazott.add(1)),
                () -> assertThrows(UnsupportedOperationException.class, () -> duplazott.remove(0)),
                () -> assertThrows(UnsupportedOperationException.class, () -> duplazott.set(0, 99))
        );
    }
}