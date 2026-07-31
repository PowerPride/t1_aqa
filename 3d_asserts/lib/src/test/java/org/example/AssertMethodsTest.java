package org.example;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class AssertMethodsTest {
    
    @Test
    void isSferaTest() {
        String host = "sfera.mtv.ru";
        boolean need = true;
        boolean result = AssertMethods.isSfera(host);

        assertEquals(need,result, "для хоста" + host + " ожидалось" + need + "получено" + result);
    }

    @Test
    void getSferaHostsListTest() {
    List<String> hosts = List.of(
            "ya.ru",
            "sfera.mtv.ru",
            "SFERA.MTV.RU"
    );

    List<String> need = List.of(
            "sfera.mtv.ru",
            "SFERA.MTV.RU"
    );

    List<String> result = AssertMethods.getSferaHostsList(hosts);

        assertEquals(
            need, result, "ожидалось" + need + " получено" + result);
    }

    @Test
    void countHostsSferaTest(){
        List<String> hosts = List.of("poogle.ru", "yanderx.ru","sfera.mtv.ru",
            "SFERA.MTV.RU" );
            int need = 2;
            int result = AssertMethods.countHostsSfera(hosts);

            assertEquals(need, result, "ожидалось" + need + " получено" + result );
    }

    @Test
    void countHostsSferaTestFaild(){
        List<String> hosts = List.of(
            "sfera.mtv.ru",
            "SFERA.MTV.RU"
        );
        int need = 3;
        int result = AssertMethods.countHostsSfera(hosts);

        assertEquals(need, result, "ожидалось" + need + " получено" + result );
    
    }
}