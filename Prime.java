//import Scanner and/or JOptionPane
import java.util.Scanner;
/**
* Program Description
* 1) sees if number is prime or not
*
* @author Tyler Lin
* @version v1.0
* @since 3/13/2026
*/
public class Prime{ //Remove _Starter.
public static void main (String[] args) {
    
    //boolean var isPrime
    boolean isPrime;
    
    //int var number //original number to test
    int number;
    
    //String var playAgain //string to test to calc another number
    String playAgain;
    
    //Create a Scanner object or JOptionPane to get user input and assign to number
    Scanner keyboard = new Scanner(System.in);
    
    //do{ //get program working first and then incorporate do while to play again
    do {
        //Display message to user, something like Enter a whole number>2 (ie 19) to test if prime
        System.out.print("Enter a whole number > 2 (ie 19) to test if prime: ");
        number = keyboard.nextInt();
        
        isPrime = testForPrime(number);
        
        if (isPrime) {
            System.out.println(number + " is prime");
        } else {
            System.out.println(number + " is not prime");
        }
        
        System.out.print("Enter yes to test another number, no to quit: ");
        playAgain = keyboard.next();
    } while (playAgain.equalsIgnoreCase("yes"));
    //set isPrime to the result of testForPrime(number)
    //if else to test if isPrime. Display number and whether prime.
    //Display message to test another number, something like Enter yes to test another number, no to quit
    //set playAgain to user choice
    //}//while to see if playAgain is String yes (recommend method that ignores case
}//end main
/**
* Insert javadocs here - description, @param, @return
*/
public static boolean testForPrime(int inNumber) {
    int inNumberSqRt = (int) Math.sqrt(inNumber);
    
    
    boolean isPrimeMeth = true;
    
    
    for (int i =2; isPrimeMeth && i <= inNumberSqRt; i++) {
        if (inNumber % i == 0) {
            isPrimeMeth = false;
        }
    }
    return isPrimeMeth;
}
//write header here for testForPrime. Can be public or private, but needs to be static. Return type? Needs 1 param
//int var inNumberSqRt //gets input from user and takes square root. this shortens the testing and makes more efficient
//set inNumberSqRt to (int)Math.sqrt(param var). NOTE:We need to cast as an int.
//boolean var isPrimeMeth set to true, assumes number is prime for(int i=2;isPrimeMeth&&i<=inNumberSqRt;i++){ //declare and set int varto 2 //Can start here vs 1 for one less run
//create an if to see if inNumber is divisible by i
//if true set isPrimeMeth=?

}//return ?
//end testForPrime//