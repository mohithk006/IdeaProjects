package BigIntegersAndBigDecimals;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigIntDemo {
    public static void main(String[] args) {
        // int max
        int VAL = 2147483647;

        BigInteger a = BigInteger.valueOf(23523463);
        BigInteger b = BigInteger.valueOf(2147483647);

        BigInteger sum = a.add(b);
        System.out.println(sum);

        BigDecimal big = new BigDecimal("304612315435345325.1453463451645346");
        BigDecimal anotherBig = new BigDecimal("735169827456182347.1248975632497856495");

        System.out.println(big.add(anotherBig));
    }





}





