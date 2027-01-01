package BASIC_MATHS;

public class PRIME_CHECK {
    static String prime(int num){
        int count = 0;
        for(int i = 1; i <= num; i++){
            if(num % i == 0){
                count = count + 1;
            }
        }
        if(count == 2){
            return "GIVEN NUMBER IS PRIME";
        }
        else{
            return "GIVEN NUMBER IS not PRIME";
        }
    }
    public static void main(String[] args){
        int num = 7;
        System.out.println(prime(num));
    }
}
