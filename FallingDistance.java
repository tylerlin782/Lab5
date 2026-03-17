//import Scanner
import java.util.Scanner;
/**
* Program Description
* 1) Calculates falling distance
*
* @author Tyler Lin
* @version v1.0
* @since 3/14/2026
*/
public class FallingDistance{ //Remove _Starter.
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;
    
    public static void main (String[] args) {
    //create Scanner object
    Scanner keyboard = new Scanner(System.in);
    //double var for distance
    double distance;
    
    //int var for numOfSecs
    int numOfSecs;
    
    //Display Please enter how many seconds to compute:
    //get input from user for numOfSecs
    System.out.print("Please enter how many secods to compute: ");
    numOfSecs = keyboard.nextInt();
    
    //Display Time(secs) Distance(m) such that the output lines up nicely. Think escape chars here (ie \t
    System.out.println("Time(secs)\tDistance(m)");
    System.out.println("=========\t=========");
    //Possibly add ========= under Time and Distance, see Lab5 output example
    
    //for loop that runs for each second
    for (int sec =1; sec <= numOfSecs; sec++) {
        distance = getDistance(sec);
        
        System.out.printf("%d\t\t%.1f\n", sec, distance);
    }
    // distance is assigned by getDistance() that passes current second from for loop
    // Display current second and distance with nice formatting (2 dec places for distance). printf will work well here
} //end main
/**
* Put getDistance javadocs here. Include description along with @param and
@return tags
*/
public static double getDistance(int seconds) {
    return 0.5 * ACCELERATION * Math.pow(seconds, 2);
}
//Create getDistance header with correct return type and parameter. Since static method is calling, must be static. Can be public or private
//the body just needs to be a single statement, a return that calculates distance. See Lab5 for the formula
}//