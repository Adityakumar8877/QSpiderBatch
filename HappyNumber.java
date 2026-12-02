// public class HappyNumber {
//     public static boolean isHappyNumber(int num){
//         int copy = num;
//         while(num >= 10){
//             num = sumAndSquare(num);
//         }
//         return copy == 1;
//     }
//     public static int sumAndSquare(int num){
//         int sum = 0;
//         while(num != 0){
//             int lastDigit = num / 10;
//             sum += lastDigit* lastDigit;
//             num /= 10;
//         }
//         return sum;
//     }
//     public static void main(String[] args) {
//         int num = 49;
//         if(isHappyNumber(49)){
//             System.out.println(num + "is a happy number");
//         }
//         else{
//             System.out.println(num + "is not a happy number");
//         }
//     }
// }


public class HappyNumber {
    public static boolean isHappyNumber(int num){
        int copy = num;
        while(num >= 10){
            int sumOfDigit = 0;
            while(num > 0){
                int lastDigit = num % 10;
                sumOfDigit += lastDigit*lastDigit;
                num /= 10;
            }
            num = sumOfDigit;
        }
        if(num == 1){
            System.out.println(copy + " is a happy number");
            return true;
        }
        else{
            System.out.println(copy + " is not a happy number");
            return false;
        }
    }
    public static void main(String[] args) {
        
        isHappyNumber(49);
    }
} 