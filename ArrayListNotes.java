import java.util.ArrayList;

/**
 * Class notes on ArrayLists.
 *
 * @author mrcallaghan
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
         * The ArrayList is a Java Generic.
         * 
         * We have to specify the class type of the elements in the list in angle brackets.
         * 
         * Primitives (e.g., int, double, boolean) are not classes and cannot be specified as the type 
         *      of an element using generics.  Instead, we can use the corresponding wrapper class (e.g., 
         *      Double, Integer, Boolean).
         */
        ArrayList<Double> list = new ArrayList<Double>();
        
        /*
         * ArrayList are most similar to lists in python, and much like list they have mutator methods
         *  which provide easy access to common operations, such as add and remove.
         */
        for(int i = 0; i < size; i++)
        {
            double value = Math.random() * range;
            
            /*
             * The add method adds the specified object to the end of the list.
             * 
             * Autoboxing:
             *      Primitives are automatically converted to thier wrapper classes.
             *      However, type promotion does not occur.
             */
            list.add(value);
            //list.add(7);  // compile issue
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
             * The get method returns the value of the element at a specified index.
             */
            double value = list.get(i);
            if(value < limit)
            {
                /*
                 * The remove method removes an element from our list by index.  Since arraylist are mutable,
                 * removing an item means the rest of the items in the list may shift. Namely, elements
                 * that come after the removed item "shift left".
                 */
                list.remove(i);
                i--;  // account for the removed item by looking at the same index twice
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
         * Iterates over each element in the ArrayList, similiar to the Python for loop (e.g., for i in list).
         * 
         * The value of the loop variable is the value of each element in the ArrayList; not the index.
         * 
         * Java will automatically unbox the wrapper class elements into variable of primitive types.
         */
        for(double value : list)
        {
            sum += value;
            
            /*
             * LImitations of enhanced for loops:
             * 
             * The local variable is a copy of the value in the list.  We cannot change the value of
             * list elements directly, like this:
             */
            value = 0;
            
            /*
             * Modifying the list (e.g., add, remove) inside an enhanced for loop generates an exception.
             */
            //list.add(7.0);
            
            // We cannot easily determine the indices using an enhanced for loop!  If you need index access,
            //      use a traditional for loop.
        }
        
        
        return sum / list.size();
    }
}
