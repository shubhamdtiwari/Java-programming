package JavaCode.Challenges.FirstMethodChallenge;


public class MethodChallenge {
    public static void main(String[] args) {
        System.out.println(displayHighScorePosition("Tim", calculateHighScorePosition(1500)));

         System.out.println(displayHighScorePosition("Bob", calculateHighScorePosition(999))); 
         
         System.out.println(displayHighScorePosition("Alice", calculateHighScorePosition(800))); 
         
         System.out.println(displayHighScorePosition("Ram", calculateHighScorePosition(200)));

         System.out.println(displayHighScorePosition("Sam", calculateHighScorePosition(22)));

    }

    public static String displayHighScorePosition(String name, int position){
        return (name + " managed to get into " + position + " on the high score list");
    }

    public static int calculateHighScorePosition(int score){
        int position = 4;
        if(score >= 1000){
            position = 1;
        }else if(score >= 500){
            position = 2;
        }else if(score >= 100){
            position = 3;
        }
        
        return position;
        
    }
}