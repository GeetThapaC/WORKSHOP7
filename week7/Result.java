package q6;


/**
 * Write a description of class Result here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Result
{
    int subject1;
    int subject2;
    int subject3;

    // method to calculate total
    int getTotal() {
        return subject1 + subject2 + subject3;
    }

    // method to calculate percentage
    double getPercentage() {
        return getTotal() / 3.0;
    }

    // method to display result
    void display() {
        System.out.println("Marks:");
        System.out.println("Subject 1: " + subject1);
        System.out.println("Subject 2: " + subject2);
        System.out.println("Subject 3: " + subject3);

        System.out.println("Total: " + getTotal());
        System.out.println("Percentage: " + getPercentage());
        System.out.println();
    }
} 