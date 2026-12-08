package DSA_topics.Recursion;

public class factorial {
    public static void main(String[] args) {
        // System.out.println(fac(5,1));
        System.out.println(fac2(5));

    }

    static int fac(int n, int ans){
        if(n == 1){
            return ans;
        }

        ans *= n;

        return fac(n - 1, ans);
    }

    static int fac2(int n){
        if(n == 1){
            return 1;
        }
        return n * fac2(n - 1);
    }
}
