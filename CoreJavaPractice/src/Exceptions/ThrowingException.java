package Exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

class Amount {
    private final String currency;
    private int cash;

    public Amount(String currency, int cash) {
        this.currency = currency;
        this.cash = cash;
    }

    public void add(Amount that) {
        // Throwing Exception
        if (this.currency.equals(that.currency)) {
            this.cash += that.cash;
        } else {
            throw new RuntimeException("Currencies does not match");
        }
    }

    @Override
    public String toString() {
        return   cash + " " + currency;
    }
}

public class ThrowingException {
    public static void main(String[] args) {
        Amount cash1 = new Amount("INR", 100);
        Amount cash2 = new Amount("USD", 10);

//        cash1.add(cash2);

//        System.out.println(cash1);

        try {
            methodA();
        } catch (FileNotFoundException e) {
            System.out.println("Exception Caught in main");
        }

    }

    public static void methodA() throws FileNotFoundException {
        methodB();
        System.out.println("A finished");
    }

    public static void methodB() throws FileNotFoundException {
        // we are delegating the exception to who ever called this method by using throws
        FileReader f = new FileReader("abc.txt"); // ❌ file not found
        System.out.println("B finished");
    }
}
