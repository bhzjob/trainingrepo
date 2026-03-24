package weekone;

//Method is a reusable block of code - Internally uses Method Call Stack to maintain order of execution
public class Methods {
    public static void main(String[] args) {
        int[] arr= {10,6,35,88,90,124};
        System.out.println(isPresent(arr,12));
        String[] sarr = {"Apple","Orange","Watermelon","Avocado"};
        System.out.println(isPresent(sarr,"Orange"));
    }

    //Method signature -  isPresent(args)
    public static boolean isPresent(int[] arr, int target){
        for(int num: arr){
            if(target==num){
                return true;
            }
        }
        return false;
    }
//Method Overloading - same name different parameter , or number of parameters ,
// having different return type doesn't make it overloadable

    public static boolean isPresent(String[] sarr, String target){
        for(String s: sarr){
            if(target.equals(s)){
                return true;
            }
        }
        return false;
    }
}
