
/**
 * Stores the name, length, and width of a room.
 *
 * @author Cole Brinkley
 * @version v1.0
 * @since 05-23-26
 */
public class RoomSize
{
    private String name;
    private double length, width;
    
    /**
     * Constructor that accepts toom information
     * 
     * @param inName The room name
     * @param inLan The room length
     * @param inWidth The room width
     */
    
    public RoomSize(String inName, double inLen, double inWidth)
    {
      name = inName;
      length = inLen;
      width = inWidth;
    }
    
    /**
     * Copy constructor.
     * 
     * @param object2 The object to copy
     */
    
    public RoomSize(RoomSize object2)
    {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }
    
    /**
     * Calculates the area of the room.
     * 
     * @returm The room area
     */
    
    public double getArea()
    {
        return length * width;
    }
    
    /**
     * Returns room information as a String.
     * 
     * @return Formatted room information
     */
    
    public String toString()
    {
        return "Room Name: " + name +
        "\nLength: " + length +
        "\nWidth: " + width +
        "\nArea: " + String.format("%.2f", getArea());
        
    }
}