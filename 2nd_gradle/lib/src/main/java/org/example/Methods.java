package org.example;

import java.util.ArrayList;
import java.util.List;

public class Methods {

    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        }
        return false;
    }

    public static String checkAccess(int age) {
        if (age > 18) {
            return "Allowed";
        }
        return "Denied";
    }

    public static boolean isPositive(int n) {
        return (n >= 0) ? true : false;
    }

    public static String getGrade(int score) {
        if (score >= 0 && score <= 20) {
            return "E";
        } else if (score >= 21 && score <= 40) {
            return "D";
        } else if (score >= 41 && score <= 60) {
            return "C";
        } else if (score >= 61 && score <= 80) {
            return "B";
        } else if (score >= 81 && score <= 100) {
            return "A";
        } else {
            return "Error";
        }
    }

    public static String blastOff(int start) {
        String a = "";
        for (int i = start; i > 0; i--) {
            a += i + " ";
        }
        return a + "Поехали!";
    }

    public static int sumToN(int n) {
        int sum = 0;
        for (int i = n; i > 0; i--) {
            sum += i;
        }
        return sum;
    }

    public static boolean hasBug(String[] messages) {
        for (String message : messages) {
            if (message.equalsIgnoreCase("Bug")) {
                return true;
            }
        }
        return false;
    }

    public static String getEvenInRange(int start, int end) {
        String a = "";
        boolean first = true;

        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                if (first == false) {
                    a += " ";
                }
                a += i;
                first = false;
            }
        }
        return a;
    }

    public static int findMax(int[] arr) {
        int maximum = arr[0];

        for (int number : arr) {
            if (number > maximum) {
                maximum = number;
            }
        }
        return maximum;
    }

    public static String[] reverse(String[] arr) {
        String[] reversed = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    public static int calcAverage(List<Integer> list) {
        int sum = 0;

        for (int number : list) {
            sum += number;
        }
        return sum / list.size();
    }

    public static List<String> removeSpecificName(List<String> list, String nameToRemove) {
        List<String> newList = new ArrayList<>();

        for (String name : list) {
            if (!name.equals(nameToRemove)) {
                newList.add(name);
            }
        }
        return newList;
    }
}