package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class MethodsTest {

    @BeforeEach
    void beforeEach() {
        System.out.println("========================Test method start");
    }

    @RepeatedTest(10)
    @Tag("smoke")
    @DisplayName("Тут EvenTest")
    void isEvenTest() {
        Random random = new Random();
        int number = random.nextInt(1, 101);
        boolean actualResult = Methods.isEven(number);
        boolean expectedResult = number % 2 == 0;
        System.out.println("isEven(" + number + ") = " + actualResult);
        assertEquals(expectedResult,actualResult,"ожидалось" + expectedResult + "получено " + actualResult);
    }

    @RepeatedTest(10)
    void isPositiveTest() {
        int number = -5;
        boolean actualResult = Methods.isPositive(number);
        boolean expectedResult = false;
        assertEquals(expectedResult,actualResult,"ожидалось" + expectedResult + "получено " + actualResult);

    }

    @RepeatedTest(10)
    void hasBugTest() {
        String[] messages = {"Hello", "Bug", "Test"};
        boolean actualResult = Methods.hasBug(messages);
        boolean expectedResult = true;
                assertEquals(expectedResult,actualResult,"ожидалось" + expectedResult + "получено " + actualResult);

    }

    @RepeatedTest(10)
    void reverseTest() {
        String[] arr = {"One", "Two", "Zero"};
        String[] actualResult = Methods.reverse(arr);
        String[] expectedResult = {"Zero", "Two", "One"};
        assertArrayEquals(expectedResult,actualResult,"ожидалось другое, ну штош");
    }

    @RepeatedTest(10)
    void checkAccessTest() {
        Random random = new Random();
        int age = random.nextInt(0, 100);
        String actualResult = Methods.checkAccess(age);
        String expectedResult;
        if (age > 18) {
            expectedResult = "Allowed";
        } else {
            expectedResult = "Denied";
        }
        assertEquals(expectedResult,actualResult,"ожидалось для " + age + " значение " + expectedResult + "получено " + actualResult
        );
    }

    @RepeatedTest(10)
    void blastOffTest() {
        Random random = new Random();
        int start = random.nextInt(1, 6);
        String actualResult = Methods.blastOff(start);
        String expectedResult = "";
        for (int i = start; i > 0; i--) {
            expectedResult += i + " ";
        }
        expectedResult += "Поехали!";
        assertEquals(expectedResult,actualResult,"Для " + start + "ожидалось " + expectedResult + " а получено " + actualResult);
    }

    @RepeatedTest(10)
    void sumToNTest() {
        Random random = new Random();
        int n = random.nextInt(1, 101);
        int actualResult = Methods.sumToN(n);
        int expectedResult = n * (n + 1) / 2;
        assertEquals(expectedResult, actualResult, "Для " + n + "ожидалось " + expectedResult + " а получено " + actualResult);
    }

    @RepeatedTest(10)
    void findMaxTest() {
        Random random = new Random();
        int[] arr = {
            random.nextInt(0, 100),
            random.nextInt(0, 100),
            1000,
            random.nextInt(0, 100)
        };
        int actualResult = Methods.findMax(arr);
        int expectedResult = 1000;
        assertEquals(expectedResult,actualResult,"ожидалось " + expectedResult + "а получено " + actualResult
        );
    }

    @ParameterizedTest
    @MethodSource("randomScores")
    void getGradeTest(int score) {
        String actualResult = Methods.getGrade(score);
        String expectedResult;

        if (score <= 20) {
            expectedResult = "E";
        } else if (score <= 40) {
            expectedResult = "D";
        } else if (score <= 60) {
            expectedResult = "C";
        } else if (score <= 80) {
            expectedResult = "B";
        } else {
            expectedResult = "A";
        }
        assertEquals(expectedResult,actualResult,"Для " + score + "ожидалось" + expectedResult + "а получено " + actualResult
    );
    }

    static List<Integer> randomScores() {
        Random random = new Random();
        List<Integer> scores = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            scores.add(random.nextInt(0, 101));
        }
        return scores;
    }

    @ParameterizedTest
    @CsvSource({
        "2, 5, '2 4'",
        "1, 6, '2 4 6'",
        "4, 10, '4 6 8 10'",
        "1, 2, '2'",
        "2, 2, '2'",
        "3, 7, '4 6'",
        "5, 12, '6 8 10 12'",
        "8, 9, '8'",
        "10, 16, '10 12 14 16'",
        "11, 15, '12 14'"
    })
    void getEvenInRangeTest(int start, int end, String expectedResult) {
        String actualResult = Methods.getEvenInRange(start, end);
            assertEquals(expectedResult,actualResult,"От" + start + "  до " + end + " ожидали " + expectedResult+ "а получили " + actualResult);
    }

    @ParameterizedTest
    @CsvSource({
        "2, 4, 6, 4",
        "10, 20, 30, 20",
        "5, 10, 15, 10",
        "1, 2, 3, 2",
        "6, 6, 6, 6",
        "0, 0, 0, 0",
        "20, 40, 60, 40",
        "3, 6, 9, 6",
        "100, 200, 300, 200",
        "7, 8, 9, 8"
    })
    void calcAverageTest(int first, int second, int third, int expectedResult) {
        List<Integer> list = List.of(first, second, third);
        int actualResult = Methods.calcAverage(list);
        assertEquals(expectedResult, actualResult, "Для " + list + " ожидали " + expectedResult + "а получили " + actualResult);
    }

    @ParameterizedTest
    @CsvSource({
        "Nikita, Ivan, Petr",
        "Anna, Maria, Olga",
        "Alex, Nikita, Mike",
        "Nikita, Ivan, Petr",
        "Anna, Maria, Ivan",
        "Alex, John, Mike",
        "Nikita, Ivan, Nikita",
        "Anna, Ivan, Olga",
        "Alex, John, Mike",
        "Nikita, Ivan, Petr",
        "Ivan, Maria, Olga",
        "Nikita, John, Mike",
    })
    void removeSpecificNameTest(String first, String nameToRemove, String third) {
        List<String> list = List.of(first, nameToRemove, third);
        List<String> actualResult
                = Methods.removeSpecificName(list, nameToRemove);

        List<String> expectedResult
                = List.of(first, third);
        assertEquals(expectedResult, actualResult, "Для " + list + " ожидали " + expectedResult + "а получили " + actualResult);
    }


    @AfterEach
    void afterEach() {
        System.out.println("Test method end");
        System.out.println("========================");
    }
}
