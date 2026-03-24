package weekone;


//Exceptions are disrupt the flow of program, we use try-catch to handle them
// Types of Exceptions:
// 1. Checked Exceptions  -> Checked at compile time (e.g., IOException, SQLException) must be handled
// 2. Unchecked Exceptions -> Runtime exceptions (e.g., ArithmeticException, NullPointerException)

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class ExceptionDemo {
    public static void main(String[] args) {

        try {
            validateAge(10);
        } catch (MyCustomExp e) {
            System.out.println("Caught " + e.getMessage());
        }

        try {
            int res = 10/0;
        } catch (ArithmeticException ae) {
            System.out.println("Caught " + ae.getMessage());
        }
        finally {
            System.out.println("Exceptions are checked");
        }

        //try-with-resouces , no need for finally block to close resources
        try(BufferedReader br = new BufferedReader(new FileReader("src/main/java/weekone/sample"))){
            String line;
            while((line = br.readLine())!=null){
                    System.out.println(line);
                }
        }
        catch (IOException e){
            System.out.println("Exception on File - Checked Exception "+e.getMessage());
        }

    }
     static void validateAge(int age) throws MyCustomExp{
        if(age<18) throw new MyCustomExp("Invalid age must be above 18+");
        System.out.println("Valid age :"+age);
    }
}


