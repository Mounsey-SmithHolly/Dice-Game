
/**
 * Write a description of class Game here.
 *
 * @author Holly
 * @version 3/3/26
 */
public class Game
{
    // instance variables - replace the example below with your own
    private int compScore = 0, userScore = 0;
    
    private Dice diceComp1 = new Dice();
    private Dice diceUser1 = new Dice();
    private Dice diceComp2 = new Dice();
    private Dice diceUser2 = new Dice();
    
    private boolean repeat = true;
    private int round = 0;
    


    /**
     * Constructor for objects of class Game
     */
    public Game()
    {
        while(repeat == true)
        // initialise instance variables
        diceComp1.roll();
        diceUser1.roll();
        diceComp2.roll();
        diceUser2.roll();
        
        compScore = diceComp1.getFaceValue() + diceComp2.getFaceValue();
        userScore = diceUser1.getFaceValue() + diceUser2.getFaceValue();
                
        System.out.println("Computers Dice: " + compScore);
        System.out.println("Users Dice: " + userScore);
        
        if (compScore > userScore){
            System.out.println("Computer wins")}
        else if(compScore < userScore){
            System.out.println("User wins")}
        
    

        
    }

    
}