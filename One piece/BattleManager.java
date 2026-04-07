import java.util.Scanner;
import java.util.List;

public class BattleManager {
    private Fighter playerFighter;

    public void menu(Scanner scnr, List<Fighter> fighters){
        String choice = " ";
        while(!choice.equalsIgnoreCase("C")){
            System.out.println("-- Welcome to Punk Hazard! -- ");
            System.out.println(" Im Dr VegaPunk and today im running a battle simulator. ");
            System.out.println(" Its simple you pick a fighter and you will go up against a random opponent ");
            System.out.println(" The battle will take place and you will see the results after the match. ");
            System.out.println(" Your record is kept safe in punk records which you can see anytime  ");
            System.out.println(" Well than ill see you around VEGA PUNK OUT!");
            System.out.println(" Choose from the interface ");

            System.out.println("(P) pick a fighter. ");
            System.out.println("(B) Battle");
            System.out.println("(V) View Punk Records");
            System.out.println("(C) Close the menu");

            choice = scnr.nextLine();
                /*
                Fighter choices

                If player picks option P 
                They are displayed a list of characters 
                They are prompted to pick between which fighter they wanna use by associated letter 
                It stores which fighter they used and returns them back to the menu
                
                */
               
            if (choice.equalsIgnoreCase("P")){          //Player picks option P
                for(int i = 0; i < fighters.size(); i++){             //For loop to go through list of avalible fighters the list size is equal to the number of fighters
                    Fighter f = fighters.get(i);                      // ?? 
                    System.out.println((i + 1) + ": " + f.getName() + " | Power: " + f.getPowerLevel()); // From the fighters it displays name and powerlevel
                }
                System.out.println("Pick fighter a fighter by number: ");
                int pick = -1;                                  
                pick = scnr.nextInt();                          
                scnr.nextLine(); 
                playerFighter = fighters.get(pick); 
                System.out.println("You picked: " + playerFighter.getName());                                 
            }   else if(choice.equalsIgnoreCase("B")){
                
            }
        }
    }
}
