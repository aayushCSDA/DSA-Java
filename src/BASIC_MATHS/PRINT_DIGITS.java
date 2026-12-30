package BASIC_MATHS;

public class PRINT_DIGITS {
    static int print(int num){
        while(num > 0){
            int rem = num % 10;
            num = num / 10;
            System.out.println("--DIGITS--");
            System.out.println(rem);
        }
        return 0;
    }
    public static void main(String[] args){
        int num = 1234556;
        print(num);

    }
}
