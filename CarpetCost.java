
/**
 * The CarpetCost class calculates the total carpet installion cost for a roo, using aggretgation with the RoomSize class.
 *
 * @author Cole Brinkley
 * @version v1.0
 * @since 05-23-26
 */
public class CarpetCost
{
   private RoomSize size;
   private double costPerSqFt;
   
   /**
    * Constructor that accepts a RoomSize object and carpet cost per square foot.
    * 
    * @param ara The RoomSize object
    * @param cost The carpet cost per square foot
    */
   
   public CarpetCost(RoomSize area, double cost)
   {
     size = new RoomSize(area);
     costPerSqFt = cost;
   }
   
   /**
    * Calculates the total carpet cost.
    * 
    * @return The total carpet cost
    */
   
   public double getCost()
   {
       return size.getArea() * costPerSqFt;
   }
   
   /**
    * Returns carpet information as a String
    * 
    * @return Formatted carpet information
    */
   
   public String toString()
   {
       return size +
       String.format("\nThe cost per sq ft is: $%, .2f", costPerSqFt) +
       String.format("\nThe cost is: $%, .2f", getCost());
   }
}