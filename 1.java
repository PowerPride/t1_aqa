// Задача 1: разработать метод с сигнатурой publiс static boolean isEven(int n). Метод возвращает true, если число чётное, и false — если нечётное.

public class IsEvenMethod {
    public static boolean isEven(int n) {
        if (n % 2 == 0){
            return true;
        }
        return false;
    }
}



// Задача 2: разработать метод с сигнатурой public static String checkAccess(int age). Метод возвращает Allowed, если число строго больше 18, и Denied — если меньше.


public class CheckMethod {
    public static String checkAccess(int age){
        if (age > 18){
            return "Allowed";
        }
        return "Denied";
    }
}


// Задача 3: разработать метод с сигнатурой public static boolean isPositive(int n). Метод должен возвращать true, если переданное число больше или равно нулю, и false, если переданное число меньше нуля. Проверка внутри метода должна происходить с помощью тернарного оператора.
public class IsPositiveMethod {
    public static boolean isPositive(int n){
        return (n >= 0) ? true:false;
    }

}

/* Задача 4: разработать метод с сигнатурой public static String getGrade(int score). Метод возвращает строку, соответствующую строгому вхождению в границы:

0–20: E;
21–40: D; 
41–60: C;
61–80: B;
81–100: A.
Если переданное число не входит в границы — вернуть строку Error. */

public class GetGradeMethod {
    public static String getGrade(int score){
        if (score >= 0 && score <= 20){
            return "E";
        }else if (score >= 21 && score <= 40){
            return "D";
        }else if (score >= 41 && score <= 60){
            return "C";
        }else if (score >= 61 && score <= 80){
            return "B";
        }else if (score >= 81 && score <= 100){
            return "A";
        }else
        return "Error";
    }

}

// Задача 5: разработать метод с сигнатурой public static String blastOff(int start). Метод принимает стартовое число (например, 5) и возвращает строку со всеми числами до 1 и словом «Поехали!» в конце (например, «5 4 3 2 1 Поехали!»).

public class BlastOffMethod {
    public static String blastOff(int start){
        String a = "";
        for (int i = start; i > 0; i--){
            a += i + " ";

        }
        return a + "Поехали!";
    }
}

// Задача 6: разработать метод с сигнатурой publiс static int sumToN(int n). Метод возвращает сумму всех целых чисел от 1 до n.

public class SumToNMethod {
    public static int sumToN(int n){
        int sum = 0;
        for (int i = n; i > 0; i--){
            sum += i;
        }
        return sum;
    }
}


// Задача 7: разработать метод с сигнатурой publiс static boolean hasBug(String[] messages). Метод принимает массив строк и возвращает true, если хотя бы одна строка в массиве равна Bug. Сравнение можно выполнять без учёта регистра.

public class HasBugMethod {
    public static boolean hasBug(String[] messages){
        for (String message : messages){
            if (message.equalsIgnoreCase("Bug")){
                return true;
            }
        }
        return false;
    }
}


// Задача 8: разработать метод с сигнатурой publiс static String getEvenInRange(int start, int end). Метод принимает границы диапазона и возвращает строку, состоящую только из чётных чисел внутри этого промежутка (включая границы), разделённых пробелом. Перед первым и после последнего числа пробел не ставится. Например: (2, 5) -> “2 4”
public class GetEvenInRangeMethod {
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
}

// Задача 9: разработать метод с сигнатурой publiс static public int findMax(int[] arr). Метод находит и возвращает самое большое число в переданном массиве.
public class FindMaxMethod{
    public static int findMax(int[] arr){
        int maximum = arr[0];
        for (int number : arr){
            if (number > maximum){
                maximum = number;
            }
        }
        return maximum;

    }
}

// Задача 10: разработать метод с сигнатурой publiс static String[] reverse(String[] arr). Метод возвращает новый массив, в котором элементы исходного массива расположены в обратном порядке. Например, {“One”, “Two”, “Zero”} -> {“Zero”, “Two”, “One}.
public class ReverseMethod {
    public static String[] reverse(String[] arr) {
        String[] reversed = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }

        return reversed;
    }
}

// Задача 11: разработать метод с сигнатурой publiс static calcAverage(List<Integer> list). Метод вычисляет и возвращает среднее арифметическое всех чисел в списке.

public class CalcAverageMethod {
    public static int calcAverage(List<Integer> list) {
        int sum = 0;
        for (int number : list) {
            sum += number;
        }

        return sum / list.size();
    }
}

// Задача 12: разработать метод с сигнатурой publiс static List<String> removeSpecificName(List<String> list, String nameToRemove). Метод принимает список и имя, которое нужно исключить. Возвращает новый список, не содержащий указанного имени.

public class RemoveSpecificNameMethod {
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