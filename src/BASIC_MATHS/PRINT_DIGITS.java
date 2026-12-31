package BASIC_MATHS;

public class PRINT_DIGITS {
    static int print(int num){
        while(num > 0){
            int rem = num % 10;
            System.out.println(rem);
            num = num / 10;
        }
        return 0;
    }
    public static void main(String[] args){
        int num = 1234556;
        print(num);
    }
}
