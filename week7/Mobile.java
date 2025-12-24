package q5;


/**
 * Write a description of class Mobile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mobile
{
    String brand;
    double price;

    boolean isAffordable() {
        return price < 20000;
    }
}