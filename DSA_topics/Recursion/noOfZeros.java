package DSA_topics.Recursion;

public class noOfZeros {
    public static void main(String[] args) {
        // System.out.println(countZeros(10203000, 0));
        System.out.println(count(1000));
    }

    static int countZeros(int n) {
        if (n == 0) {
            return 0;
        }
        int smallAns = countZeros(n / 10);
        if (n % 10 == 0) {
            smallAns++;
        }
        return smallAns;
    }

    static int countZeros(int n, int count){
        if(n == 0){
            return count;
        }

        if(n % 10 == 0){
            count++;
        }

        return countZeros(n / 10, count);
    }

    static int count(int n){
        return helper(n, 0);
    }
    static int helper(int n, int c){
        if(n == 0){
            return c;
        }

        if(n % 10 == 0){
            c++;
        }
        return helper(n / 10, c);
    }
}
