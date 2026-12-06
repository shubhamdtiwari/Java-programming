package JavaCode.MethodOverloading;

public class Main {
    public static void main(String[] args) {
        int newScore = calculateScore("Shubh", 350);
        System.out.println("New score is " + newScore);

        calculateScore(75);
        calculateScore();

    }

    public static  int calculateScore(String playerName, int score){
        System.out.println("Player " + playerName + " scored " + score + " points");
        return score * 1000;
    }

    public static  int calculateScore(int score){
        // System.out.println("Unknown Player scored " + score + " points");
        // return score * 1000;

        return calculateScore("Anonymous", score);
    }

      public static  int calculateScore(){
        System.out.println("No Player name, no player score.");
        return 0;
    }

    //  public static  void calculateScore(){
    //     System.out.println("No Player name, no player score.");
    // }
    // changing return type does not make it unique

}
