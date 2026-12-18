/** Required package class namespace */
package testing.classes;
 
/**
 * Food.java - abstract class representing the 'concept' of food, an abstract
 * class cannot ever be instantiated (no objects of this class can be created),
 * but can act as a parent class to children classes. 
 *
 * @author Mr. Wachs
 * @since Dec 17, 2026, 9:02:42 AM
 */
public abstract class Food 
{
    
    /** Whether or not this 'food' item should be eaten */
    public boolean eatable;
    
    /** Encapsulated property, which food group the 'food' item is part of */
    private int group;
    
    /**
     * Available to this class and all children of this class, the flavor
     * quality of the food
     */ 
    protected String flavor;
    
    /**
     * Agreed upon food groups: (0) Fruits, (1) Vegetables, (2) Grains, 
     * (3) Protein, (4) Dairy - "shared" constant array
     */
    public static final String GROUPS[] = {
        "Fruits", "Vegetables", "Grains", "Protein", "Dairy"
    };
    
    
    /**
     * Why write a constructor for a class that will never be instantiated, 
     * which a abstract class can not. This is done for inheritance sake and
     * when the sub-classes call the super-constructor. NOTE: a default 
     * constructor is a constructor (no return type, same name as the class) 
     * without any parameters - compilers (NetBeans) will write a default 
     * constructor for you if you don't. But, if we write a constructor with 
     * parameters, then it will not
     * 
     * @param group which food group this food item belongs to
     */
    public Food(int group) {
        this.group = group;
    }
    
    /**
     * How to eat this food object - note: abstract classes can ALSO have
     * "regular" methods and regular properties (not just abstract methods)
     * 
     * @param seconds how many seconds to smell our food
     * @return The output of how eating this "food" item went
     */
    public String eat(int seconds) {
        if (hasSpoiled() == false) {
            return "Do not eat!";
        }
        else {
            smell(seconds);
            prepare();
            return "chomp chomp... " + GROUPS[group] + " was " + flavor;
        }
    }
    
    /**
     * Prepares food to be eaten. By adding the modifier "abstract" to a method,
     * it makes an abstract method - means the method has no code for the 
     * body (no curly brackets) and ends in a semi-colon (it can have
     * parameters and it can return a value)
     */
    public abstract void prepare();
    
    /**
     * Determines if this 'food' item has spoiled - note: abstract methods
     * can return things
     * 
     * @return the food has spoiled (true) or not (false)
     */
    public abstract boolean hasSpoiled();
    
    /**
     * Smells the 'food' item - note: abstract methods can have parameter(s)
     * 
     * @param seconds how many seconds to smell it
     */
    public abstract void smell(int seconds);
    
}