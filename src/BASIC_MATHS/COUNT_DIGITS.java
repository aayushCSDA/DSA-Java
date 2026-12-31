package BASIC_MATHS;

public class COUNT_DIGITS {
    static int count(int num){
        int number = 0;
        while(num > 0){
            int rem = num % 10;
            number = number + 1;
            num = num / 10;
        }
        return number;
    }
    public static void main(String[] args){
        int num = 12345908;
        System.out.println("NUMBER OF DIGITS = "+count(num));

    }
}
