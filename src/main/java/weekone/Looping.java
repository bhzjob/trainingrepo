package weekone;

import java.util.Scanner;

//Loops used to perform repetitive operations
public class Looping {

    //Types : for , while, do-while, for-each

    public static void main(String[] args) {
        int[] arr = new int[10];
        Scanner s = new Scanner(System.in);
        //Sum of numbers

        int sum=0;
        for(int i=0;i<5;i++){
            arr[i]= s.nextInt();
        }
        int i=0;
        while(i<5){
            sum+=arr[i];
            i++;
        }

        System.out.println("Sum of elements =" +sum);

        int n = 99;

        do{
            System.out.println("Print atleast once");
        }while (n!=99);


        //for-each
        for(int x: arr){
            System.out.println(x+" ");
        }

    }

}
