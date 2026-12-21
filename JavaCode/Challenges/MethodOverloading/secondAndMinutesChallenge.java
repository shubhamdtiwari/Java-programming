package JavaCode.Challenges.MethodOverloading;


public class secondAndMinutesChallenge {
    public static void main(String[] args) {
        System.out.println(getDurationString(-3879))
        ;
    }

    public static String getDurationString(int seconds){
        if(seconds < 0){
            return "Invalid data for seconds(" + seconds + "), must be a positive integer   value";
        }
        int minutes = seconds / 60;
        return getDuratioString(seconds / 60, seconds % 60);
        // if(seconds >= 0){
        // int minutes = seconds / 60;
        // return getDuratioString(minutes, seconds);
        // }else{
        //     return "Not a valid time input";
        // }
        // int hours = minutes / 60;
        // // System.out.println("hours = " + hours);

        // int remainingMinutes = minutes % 60;
        // // System.out.println("minutes = " + minutes);
        // // System.out.println("remainingMinutes = " + remainingMinutes);

        // int remainingSeconds = seconds % 60;
        // // System.out.println("remainingSeconds = " + remainingSeconds);

        // return hours + "h " + remainingMinutes + "m " + remainingSeconds + "s ";
    }

    public static String getDuratioString(int minutes, int seconds){

        if(minutes < 0){
            return "Invalid data for seconds(" + minutes + "), must be a positive integer value";
        }

        if(seconds < 0 || seconds > 59){
            return "Invalid data for seconds(" + seconds + "), must be between 0 and 59";
        }
        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;
        int remainingSeconds = seconds % 60;

        return hours + "h " + remainingMinutes + "m " + remainingSeconds + "s ";
    }
}