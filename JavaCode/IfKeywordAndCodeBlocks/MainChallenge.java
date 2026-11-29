package JavaCode.IfKeywordAndCodeBlocks;

public class MainChallenge {
    public static void main(String[] args) {
        boolean gameOver = true;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;

        int highScore = calculation1(gameOver, score, levelCompleted, bonus);
        System.out.println("The highscore is " + highScore);

        // int finalScore = score;

        // if(gameOver){
        //     finalScore += (levelCompleted + bonus);
        //     System.out.println("Your final score was " + finalScore);
        // }

        // calculation(true, 800, 5, 100);
        /////////////////

        // gameOver = true;
        score = 10000;
        levelCompleted = 8;
        bonus = 200;

        System.out.println("The next highscore is " + calculation1(gameOver, highScore, levelCompleted, bonus));
        // finalScore = score;

        // if(gameOver){
        //     finalScore += (levelCompleted + bonus);
        //     System.out.println("Your final score was " + finalScore);
        // }

        calculation(true, 10000, 8, 200);
    }

    public static void calculation(boolean gameOver, int score, int levelCompleted, int bonus){
        int finalScore = score;

        if(gameOver){
            finalScore += (levelCompleted * bonus);
            finalScore += 1000;
            System.out.println("Your final score was " + finalScore);
        }
    }

    public static int calculation1(boolean gameOver, int score, int levelCompleted, int bonus){
        int finalScore = score;

        if(gameOver){
            finalScore += (levelCompleted * bonus);
            finalScore += 1000;
        }
        return finalScore;
    }
}
