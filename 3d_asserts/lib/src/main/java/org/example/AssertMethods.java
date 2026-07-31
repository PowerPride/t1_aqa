package org.example;
import java.util.ArrayList;
import java.util.List;

public class AssertMethods {

    public static boolean isSfera(String host) {
        if (host.equals("sfera.mtv.ru")) {
            return true;
        }
        return false;
    }

    public static List<String> getSferaHostsList(List<String> hostsList){
        List<String> result =new ArrayList<>();
        for (String host : hostsList) {
            if(host.equalsIgnoreCase("sfera.mtv.ru")){
                result.add(host);
            }
        }
        return result;
    }

    public static int countHostsSfera(List<String> hostsList) {
        int count = 0;
        for (String host : hostsList){
            if (host.equalsIgnoreCase("sfera.mtv.ru")) {
                count++;
            }
        }
        return count;
    }
}