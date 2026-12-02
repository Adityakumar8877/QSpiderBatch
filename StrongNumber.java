public class StrongNumber {
    public static int factorial(int num){
        int fact = 1;
        while(num > 1){
            fact *= num;
            num--;
        }
        return fact;
    }
    public static boolean isStrongNumber(int num){
        int sum = 0;
        int copy = num;
        while(num > 0){
            int lastDigit = num % 10;
            sum += factorial(lastDigit);
            num /= 10;
        }
        return copy == sum;
    }
    public static void main(String[] args) {
         if(isStrongNumber(145)){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}