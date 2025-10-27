package util;

import java.util.Random;

public class IdGenerator {
    private static final String PREFIX = "BAR: ";
    private static final int CODE_LENGTH = 6;
    private static final Random random = new Random();

    public static String generateNewBarcode(int year) { 
        
        long number = (long) (Math.pow(10, CODE_LENGTH) * random.nextDouble());  
        String code = String.format("%0" + CODE_LENGTH + "d", number);
        return PREFIX + code;
    }
}