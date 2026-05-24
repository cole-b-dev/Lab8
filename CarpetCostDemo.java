import java.util.Scanner;
/**
 * The CarpetCostDemo program demonstrates the RoomSize and CarpetCost classes by calculatingg carpet prices for rooms.
 *
 * @author Cole Brinkley
 * @version v1.0
 * @since 05-23-26
 */
public class CarpetCostDemo
{
   public static void main(String[] args)
   {
       // Variables
       String name, clear;
       double length, width;
       double cost;
       
       // Objects
       Scanner keyboard = new Scanner(System.in);
       
       // User Inputs For Master Room
       System.out.print("Enter Room Name: ");
       name = keyboard.nextLine();
       
       System.out.print("Enter room length: ");
       length = keyboard.nextDouble();
       
       System.out.print("Enter room width: ");
       width = keyboard.nextDouble();
       
       System.out.print("Enter cost per Square foot; ");
       cost = keyboard.nextDouble();
       
       // Create Objects
       RoomSize temp = new RoomSize(name, length, width);
       CarpetCost masterRoom = new CarpetCost(temp, cost);
       
       // Output
       System.out.println(masterRoom);
       
       // Clear Buffer
       clear = keyboard.nextLine();
       
       // User Input For Living Room
       System.out.print("\nEnter Room Name: ");
       name = keyboard.nextLine();
       
       System.out.print("Enter room Name: ");
       length = keyboard.nextDouble();
       
       System.out.print("Enter room width: ");
       width = keyboard.nextDouble();
       
       System.out.print("Enter cost per squar foot: ");
       cost = keyboard.nextDouble();
       
       // Create Object Directly
       CarpetCost livingRoom = 
       new CarpetCost(new RoomSize(name, length, width), cost);
       
       // Output
       System.out.println(livingRoom);
       
       //Close Scanner
       keyboard.close();
   }
}