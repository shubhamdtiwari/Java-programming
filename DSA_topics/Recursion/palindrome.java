package DSA_topics.Recursion;

public class palindrome {
    public static void main(String[] args) {
        System.out.println(isPalin(1232));
    }

    static boolean isPalin(int n){
        return n == rev(n);
    }

    static int rev(int n){
        int digits = (int)(Math.log10(n) + 1);

        return helper(n, digits);
    }

    static int helper(int n, int digits){
        if(n == 0){
            return 0;
        }
        
        return (n % 10) * (int)(Math.pow(10, digits - 1)) + helper(n / 10, digits - 1);
    }
}
