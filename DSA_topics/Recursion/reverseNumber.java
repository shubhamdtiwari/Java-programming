package DSA_topics.Recursion;

public class reverseNumber {
    public static void main(String[] args) {
        // System.out.println(reverse(5432, 0));
        System.out.println(rev3(5432));

    }
    static  int reverse(int n, int sum){ 
        if(n == 0){
            return sum;
        }
        sum = sum * 10 + (n % 10);
        return reverse( n / 10, sum);
    }

    static int sum = 0;

    static void reverse2(int n){
        if(n == 0){
            return;
        }
        sum = sum * 10 + (n % 10);
        reverse2(n / 10);
    }

    static int rev3(int n){
        int digits = (int)(Math.log10(n) + 1);

        return helper(n, digits);
    }

    static int helper(int n, int digits){
        if(n % 10 == n){
            return n;
        }
        int rem = n % 10;
        return rem * (int)(Math.pow(10, digits - 1)) + helper(n / 10, digits - 1);
    }
}
