package util;

import java.util.Random;

public class IdGenerator {
    private static final Random RANDOM = new Random();

     
    public static String generateId(int year) {
        int randomPart = 10000 + RANDOM.nextInt(90000); 
        return String.format("%d%d", year, randomPart);
    }
}