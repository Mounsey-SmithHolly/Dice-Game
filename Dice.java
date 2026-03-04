
/**
 * Write a description of class Dice here.
 *
 * @author Holly
 * @version 3/3/26
 */
public class Dice
{
    // instance variables - replace the example below with your own
    private final int MAX = 6;
    private int faceValue;

    /**
     * Constructor for objects of class Dice
     */
    public Dice()
    {
        // initialise instance variables
        roll();
    }

    public void roll(){
        faceValue = (int)(Math.random() * MAX)+1; 
        //add 1 because otherwise it would be between 0-5 
    }
    
    public int getFaceValue(){
        return faceValue;
    }
}