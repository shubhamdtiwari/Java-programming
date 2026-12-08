package DSA_topics.Recursion;

public class reverseNumber {
    public static void main(String[] args) {
        System.out.println(reverse(5432, 0));
    }
    static  int reverse(int n, int sum){ 
        if(n == 0){
            return sum;
        }
        sum = sum * 10 + (n % 10);
        return reverse( n / 10, sum);
    }
}
