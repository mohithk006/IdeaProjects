package Exceptions;


import java.util.ArrayList;

// CUSTOM CHECKED EXCEPTION
class MyCustomException extends Exception {
    public MyCustomException(String msg) {
        super(msg);
    }
}

// CUSTOM UNCHECKED EXCEPTION
class MyCustomRuntimeException extends RuntimeException {
    public MyCustomRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }

    public MyCustomRuntimeException(String msg) {
        super(msg);
    }
}


public class CustomException {
    public static void main(String[] args) throws MyCustomException {
//        throw new MyCustomException("this is checked exception");
//        throw new MyCustomRuntimeException("this is unchecked exception");
        ArrayList<Integer> ls = new ArrayList<>();
        System.err.println("Hello World");
    }
}
