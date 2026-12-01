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
        ArrayList<Double> myList;
        myList = ArrayListNotes.createRandomDoubleList(10, 20);
        System.out.println(myList);
        removeLessThanAlt(myList, 10.0);
        System.out.println(myList);
        
        System.out.println("Average: " + avgList(myList));
        
        System.out.println(myList);
        
        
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
        
        /*
         * ArrayLists are most similar to lists in Python, and much like lists, ArrayLists have many
         *      mutator methods which provide easy access to common operations, such as add or remove.
         */
        for(int i = 0; i < size; i++)
        {
            double value = Math.random() * range;
            
            /*
             * The add method adds the specified object to the end of the list.
             * 
             * Autoboxing:
             *      Primitive values are automatically converted to their corresponding wrapper classes.
             *      However, type promotion does not occur.
             *      
             */
            //list.add(1);  // does not compile
            list.add(value);
        }
        
        
        return list;
    }
    
    /**
     * Removes numbers less than a limit from a specified list.
     * 
     * @param list  the list of numbers to potentially remove
     * @param limit the limit used to remove numbers less than
     */
    public static void removeLessThan(ArrayList<Double> list, double limit)
    {
        /*
         * The size method returns the number of elements in the list.
         */
        for(int i = 0; i < list.size(); i++)
        {
            /*
             * The get method returns the value of the element at the specified index.
             */
            double value = list.get(i);
            if(value < limit)
            {
                /*
                 * The remove method removes the element at the specified index from the list. All
                 *      subsequent elements are "shifted left".
                 */
                list.remove(i);
                i--;  // shift accounts for potentially skipped items
            
            }
        }
    }
    
    public static void removeLessThanAlt(ArrayList<Double> list, double limit)
    {
        for(int i = list.size() - 1; i >= 0; i--)
        {
            if(list.get(i) < limit)
            {
                list.remove(i);
            }
        }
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
        
        /*
         * Enhanced for loops
         * 
         * Iterates over each element in a list.
         * Similar to the "for value in..." structure in Python.
         * The value of the loop variable is the value of each element in the arraylist; not the index.
         * 
         * Java will automatically "unbox" wrapper class objects (e.g., Integer, Double)
         *      and assign to variables of primitive types (e.g., int , double).
         *      
         */
        
        for(double value : list)
        {
            sum += value;
            
            /*
             * Limitations of Enhaved for Loops
             * 
             * The local variable (e.g., value) contains a copy of the value in the list.
             * 
             *  We cannot change the value of the elements in the list easily.
             */
            //value += 1;
            
            /*
             * Modifying the list (e.g, add, remove) inside an enhanced for loop generates an exception.
             */
            //list.add(7.0);
            
            // We cannot easily determine the index of an element with this loop.  Use a traditional 
            //  for loop instead.
           
        }
        
        
        return sum / list.size();
    }
}
