//importing scanner class to take input from user
import java.util.Scanner;
//main class of the program
public class RouteFinder {

    // function to check whether a route is usable
    public static boolean checkRoute(int route[], int lastDigit) {
//loop through each corridor distance
        for (int i = 0; i < route.length; i++) {

            //if distance is grater than last digit
            //then corridor is bocked
            if (route[i] > lastDigit) {
                return false;  //route cannot be used
            }
        }
        return true;  //if all corridors are valid then route is usable
    }
    // function to calculate total distance
    public static int calculateDistance(int route[]) {
        int sum = 0;  // variable to store total distnace
        //LOOP THROUGH ARRAY AND ADD DISTANCE
        for (int i = 0; i < route.length; i++) {
            sum = sum + route[i];   //ADD EACH CORRIDOR DISTANCE
        }
        return sum;   //return total distance.
    }
    //main function where program starts
    public static void main(String[] args) {
        //creating scanner object to take user input
        Scanner sc = new Scanner(System.in);
        int rollNumber;  //variable to store number
        int lastDigit;   //variable to store last digit of roll number
        int route1[] = new int[2];  //array of route1 distances
        int route2[] = new int[2];  //array for route2 distance
        System.out.print("Enter your roll number: ");   //asking user to enter roll number
        //reading roll number
        rollNumber = sc.nextInt();
        lastDigit = rollNumber % 10; //finding last digit of roll number
        //taking input for route1
        System.out.println("Enter distances for Route 1 (A->B and B->D)");
        route1[0] = sc.nextInt(); //distance from A to B
        route1[1] = sc.nextInt();  //distance b to d
        System.out.println("Enter distances for Route 2 (A->C and C->D)");
        route2[0] = sc.nextInt();
        route2[1] = sc.nextInt();
        boolean route1Usable = checkRoute(route1, lastDigit);
        boolean route2Usable = checkRoute(route2, lastDigit);
        //variable to store total distance
        int totalRoute1 = 0;
        int totalRoute2 = 0;
        //calculatedistance only if route1 is usable
        if (route1Usable) {
            totalRoute1 = calculateDistance(route1);
        }
        if (route2Usable) {
            totalRoute2 = calculateDistance(route2);
        }
        //if both routes are usable
        if (route1Usable && route2Usable) {
        // comapre total distance
            if (totalRoute1 < totalRoute2) {
                System.out.println("Shortest Route: Route 1");
                System.out.println("Distance: " + totalRoute1);
            } else {
                System.out.println("Shortest Route: Route 2");
                System.out.println("Distance: " + totalRoute2);
            }
        }
        //if only route 1 is usaable
        else if (route1Usable) {
            System.out.println("Shortest Route: Route 1");
            System.out.println("Distance: " + totalRoute1);
        }
        //if only route2 is usable
        else if (route2Usable) {
            System.out.println("Shortest Route: Route 2");
            System.out.println("Distance: " + totalRoute2);
        }
        //if both routes are b;pcked
        else {
            System.out.println("No Usable Route");
        }
        sc.close();  //closing scanner
    }
}