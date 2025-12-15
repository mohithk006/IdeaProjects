package OOP;

public class SealedDemo {
    public static void main(String[] args) {

    }
}


/* SEALED to make sure we don't allow any classes to extend it only if unrestricted
         This started after Java 15*/
sealed class ClassA permits ClassB, ClassC, ClassD {

}

final class ClassB extends ClassA {

}

final class  ClassC extends ClassA {

}

// opens subclass for extension
non-sealed class ClassD extends ClassA {

}

class ClassE extends ClassD {

}
