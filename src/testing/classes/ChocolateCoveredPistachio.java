/** Required package class namespace */
package testing.classes;
 
/**
 * ChocolateCoveredPistachio.java - represents an Chocolate Covered Pistachio. 
 * This class inherits from the abstract class (Food) all its properties and 
 * methods.
 *
 * @author Mr. Wachs
 * @since Dec 18, 2026, 8:53:47 AM
 */
public class ChocolateCoveredPistachio extends Food
{

    
    /**
     * Default constructor, set class properties
     */
    public ChocolateCoveredPistachio() {
        super(3);
        super.flavor = "pistachioey";
    }

    /**
     * Prepares the Chocolate Covered Pistachio to be eaten
     */
    @Override
    public void prepare() {
        System.out.println("open package");
    }

    /**
     * Determines if the Chocolate Covered Pistachio item has spoiled or not
     * 
     * @return the food has spoiled (true) or not (false)
     */
    @Override
    public boolean hasSpoiled() {
        return super.eatable;
    }

    /**
     * Smell the Chocolate Covered Pistachio item
     * 
     * @param seconds how many seconds to smell it
     */
    @Override
    public void smell(int seconds) {
        if (seconds > 2) super.eatable = false;
        else             super.eatable = true;
    }

}