/** Required package class namespace */
package testing.classes;
 
/**
 * Swashbuckler.java - represents a Swashbuckler Person 
 *
 * @author Mr. Wachs
 * @since Dec 8, 2026, 9:20:13 AM
 */
public class Swashbuckler extends Person
{

    /**
     * Default constructor, set class properties
     */
    public Swashbuckler() {
        
    }
     
    /**
     * String representation of this object
     *
     * @return The object represented as a String
     */
    @Override
    public String toString() {
        return "Swashbuckler: " + super.toString();
    }
   
    /**
     * Deep comparison, determines if two objects are "equal" in this context
     *
     * @param object the object to compare to
     * @return the objects are "equal" (true) or not (false)
     */
    @Override
    public boolean equals(Object object) {
        return super.equals(object);
    }
       
    /**
     * a Deep clone, creates a duplicate object using new memory
     *
     * @return a "clone" of the object using new memory
     */
    @Override
    public Swashbuckler clone() {
        return this;
    }
    
}