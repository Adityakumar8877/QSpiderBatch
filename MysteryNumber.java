public class MysteryNumber {
    public static boolean isMysteryNumber(int MysteryNumber){
        if(MysteryNumber % 11 == 0 && MysteryNumber / 11 != 1)
            return true;
        for(int num = 1; num <= MysteryNumber/2; num++){
            int reverse = reverse(num);
            int sum = num + reverse;
            if(sum== MysteryNumber){
                return true;
            }
        }
        return false;
    }
        static int reverse(int num){
            int reverse = 0;
            while(num !=0){
                int lastDigit = num % 10;
                reverse = reverse*10 + lastDigit;
                num /= 10;
            }
            return reverse;
    }
    public static void main(String[] args) {
       // isMysteryNumber(322);
       System.out.println(isMysteryNumber(322));
    }
}
