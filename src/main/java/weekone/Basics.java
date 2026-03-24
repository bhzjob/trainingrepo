package weekone;


/*
* Syntax, variables, data types
* */
public class Basics {

    // Execution starts from main method, args are the command line arguments
    //public is access specifier, static denotes no instance of class needed to run , void is return type
    public static void main(String[] args) {


        //Primitives
        byte b=10;              //-128 127
        short s=3000;           //−2¹⁵ to 2¹⁵ − 1
        char c='c';
        int i=1234567;          //−2³¹ to 2³¹ − 1
        long l = 12345678910L;  //−2⁶³ to 2⁶³ − 1
        float f = 123.456f;
        double d = 123.4567891011;

        boolean bl = true;

        //Variables used to store the values in memory - these are named storages
        final int a = 10;
       //constant //declaration = initialisation


        System.out.println("Byte ="+b);
        System.out.println("Short ="+ s );
        System.out.println("Char ="+c);
        System.out.println("Int ="+i);
        System.out.println("Long ="+ l);
        System.out.println("Float ="+ f);
        System.out.println("Double ="+ d);
        System.out.println("Boolean ="+ bl);
        System.out.println("Final variable ="+ a);

    }

}
