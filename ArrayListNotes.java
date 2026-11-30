import java.util.ArrayList;

/**
 * Class notes on ArrayLists.
 *
 * @author mcallaghan
 * @version 30nov2026
 */
public class ArrayListNotes
{
    public static void main(String[] args)
    {
        
    }
    
    /**
     * Creates and returns a reference to an ArrayList of the specified number of
     *      Double elements where each element is assigned a random value between
     *      1 and range.
     *      
     *  @param size     the number of Double elements to add to the list
     *  @param range    the range of random values to assign to each element [0, range)
     *  
     *  @return a reference to the newly created and initialized list
     */
    public static ArrayList<Double> createRandomDoubleList(int size, int range)
    {
        /*
         * ArrayList is a class that represents an ordered collection of elements of the same type.
         * 
         * ArrayList is a Java Generic.
         * 
         * We have to specify the class of the type of elements in the list in angle brackets (i.e., <> )
         *  after every ArrayList identifier.
         *  
         *  Primitives (e.g., int, double, etc.) are not classes and cannot be specified as the type
         *      of an ArrayList (or Generic).  Instead, we can use the corresponding Wrapper Class
         *      (e.g., Integer, Double, Boolean).
         */
        ArrayList<Double> list = new ArrayList<Double>();
        
        return null;
    }
    
    /**
     * Removes numbers less than a limit from a specified list.
     * 
     * @param list  the list of numbers to potentially remove
     * @param limit the limit used to remove numbers less than
     */
    public static void removeLessThan(ArrayList<Double> list, double limit)
    {
        
    }
    
    public static void removeLessThanAlt(ArrayList<Double> list, double limit)
    {
        
    }

    /**
     * Computes the average from a provided list of numbers.
     * 
     * @param list  the list of numbers to average
     * @return the computed average
     */
    public static double avgList(ArrayList<Double> list)
    {
        double sum = 0.0;
        
        return sum;
    }
}
