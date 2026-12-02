public class Power {
    public static int findPower(int base, int exp){
        int product = 1;
        while(exp > 0){
            product *= base;
            exp -= 1;
        }
        return product;
    }
    public static void main(String[] args) {
        int base = 4;
    int exp = 3;
        System.out.println(findPower(base, exp));
    }
}

//I am Aditya