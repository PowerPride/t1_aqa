package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class MethodsTest {

    @BeforeEach
    void beforeEach() {
        System.out.println("========================Test method start");
    }

    @Test
    void isEvenTest() {
        Random random = new Random();
        int number = random.nextInt(1, 101);
        boolean actualResult = Methods.isEven(number);
        boolean expectedResult = number % 2 == 0;
        System.out.println("isEven(" + number + ") = " + actualResult);
        printTestResult(actualResult == expectedResult);
    }

    @Test
    void isPositiveTest() {
        int number = -5;
        boolean actualResult = Methods.isPositive(number);
        boolean expectedResult = false;
        printTestResult(actualResult == expectedResult);
    }

    @Test
    void hasBugTest() {
        String[] messages = {"Hello", "Bug", "Test"};
        boolean actualResult = Methods.hasBug(messages);
        boolean expectedResult = true;
        printTestResult(actualResult == expectedResult);
    }

    @Test
    void reverseTest() {
        String[] arr = {"One", "Two", "Zero"};
        String[] actualResult = Methods.reverse(arr);
        boolean passed
                = actualResult[0].equals("Zero")
                && actualResult[1].equals("Two")
                && actualResult[2].equals("One");
        printTestResult(passed);
    }

    @RepeatedTest(20)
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

        System.out.println("checkAccess(" + age + ") = " + actualResult);
        printTestResult(actualResult.equals(expectedResult));
    }

    @RepeatedTest(5)
    void blastOffTest() {
        Random random = new Random();
        int start = random.nextInt(1, 6);
        String actualResult = Methods.blastOff(start);
        String expectedResult = "";
        for (int i = start; i > 0; i--) {
            expectedResult += i + " ";
        }
        expectedResult += "Поехали!";
        printTestResult(actualResult.equals(expectedResult));
    }

    @RepeatedTest(5)
    void sumToNTest() {
        Random random = new Random();
        int n = random.nextInt(1, 101);
        int actualResult = Methods.sumToN(n);
        int expectedResult = n * (n + 1) / 2;
        printTestResult(actualResult == expectedResult);
    }

    @RepeatedTest(5)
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
        printTestResult(actualResult == expectedResult);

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

        System.out.println("getGrade(" + score + ") = " + actualResult);
        printTestResult(actualResult.equals(expectedResult));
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
        "4, 10, '4 6 8 10'"
    })
    void getEvenInRangeTest(int start, int end, String expectedResult) {
        String actualResult = Methods.getEvenInRange(start, end);
        printTestResult(actualResult.equals(expectedResult));
    }

    @ParameterizedTest
    @CsvSource({
        "2, 4, 6, 4",
        "10, 20, 30, 20",
        "5, 10, 15, 10"
    })
    void calcAverageTest(int first, int second, int third, int expectedResult) {
        List<Integer> list = List.of(first, second, third);
        int actualResult = Methods.calcAverage(list);
        printTestResult(actualResult == expectedResult);
    }

    @ParameterizedTest
    @CsvSource({
        "Nikita, Ivan, Petr",
        "Anna, Maria, Olga",
        "Alex, John, Mike"
    })
    void removeSpecificNameTest(String first, String nameToRemove, String third) {
        List<String> list = List.of(first, nameToRemove, third);
        List<String> actualResult
                = Methods.removeSpecificName(list, nameToRemove);

        List<String> expectedResult
                = List.of(first, third);
        printTestResult(actualResult.equals(expectedResult));
    }

    static void printTestResult(boolean passed) {
        if (passed) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }
        
    }

    @AfterEach
    void afterEach() {
        System.out.println("Test method end");
        System.out.println("========================");
    }
}
