package DSA_topics.BitWiseOpration;

public class powerofTwo {
    public static void main(String[] args) {
        int n = 7;

        boolean ans = (n & (n - 1)) == 0;
       System.out.println(ans);
    }
}
