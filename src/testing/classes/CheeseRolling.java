/** Required package class namespace */
package testing.classes;

/**
 * CheeseRolling.java - enforcing "the rules" of Cheese Rolling (and sports). 
 * Interfaces can inherit from other interfaces ("can follow the rules of other 
 * rules"). This is like classes inheriting from other classes.
 *
 * @author Mr. Wachs
 * @since December 2026
 */
public interface CheeseRolling extends Sports
{
    void rollCheese(int speed);
    void bottomOfHill();
}
