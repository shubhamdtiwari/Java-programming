package DSA_topics.Recursion;

public class productOfDigits {
    public static void main(String[] args) {
        System.out.println(product(555));
    }
    static int product(int n){
        // base condtion
        if(n % 10 == n){
            return n;
        }

        return (n % 10) * product(n / 10);
    }
}
