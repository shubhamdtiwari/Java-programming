package DSA_topics.BitWiseOpration;

public class numOfDigits {
    public static void main(String[] args) {
        int n = 23;
        int b = 2;

        int ans = (int)(Math.log(n) / Math.log(b)) + 1;

        System.out.println(ans);
    }
}
