import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/*
   Cesar Marquez
   CEN 3024C - Software Development 1
   November 05, 2025
   inputCheck.java v.4
   This will handle the user inputs
   There are 6
 */
public class inputCheck {

    /*
    method: jerseyNumber
    parameters: DefaultTableModel table, String input
    return: boolean
    purpose: handles user input for player jersey and check if the number is taken
    requirements: jersey number range from 1-99
    */
    public boolean jerseyNumber(DefaultTableModel table, String input ) {

        try{
            int number = Integer.parseInt(input);
            boolean takenJersey = false;
            int jerseyID;

            for(int i = 0; i < table.getRowCount(); i++) {

                jerseyID = Integer.parseInt(table.getValueAt(i, 0).toString());

                if(jerseyID == number) {
                    takenJersey = true;
                    JOptionPane.showMessageDialog(null,"Sorry, " + input + " is taken");
                    return false;
                }

            }

            if(number <= 0 || number >= 100){
                JOptionPane.showMessageDialog(null,"Sorry, jersey number need to be from 1-99");
                return false;
            }
            else if(!takenJersey) {
                return true;
            }
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,"Invalid input, it needs to be a integer");
            return false;
        }


        return false;

    }

    /*
     method: playerInfo
    parameters: String input
    return: boolean
    purpose: handles user input for player name & nationality
    requirements: none
   */
    public boolean playerInfo(String input) {

        if(input.isBlank() || input.isEmpty()){
            JOptionPane.showMessageDialog(null,"Sorry, you need to enter the player information");
            return false;
        }

        //checks for input that is only numbers
        else if(input.matches("\\d+")){
            JOptionPane.showMessageDialog(null,"Sorry, the player information cannot be only numbers");
            return false;
        }
        else {
            return true;
        }

    }

    /*
     method: playerAge
    parameters: String input
    return: boolean
    purpose: handles user input for player age
    requirements: age from 18-45
   */
    public boolean playerAge(String input) {

        try{
            int age = Integer.parseInt(input);

            if(age < 18 || age > 45 ){
                JOptionPane.showMessageDialog(null,"Sorry, age need to be from 18-45");
                return false;
            }

            else{
                return true;
            }
        }

        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,"Invalid input, it needs to be a integer");
            return false;

        }

    }


    /*
     method: playerStat
    parameters: String input
    return: boolean
    purpose: handles user input for player stats
    requirements: age from 0-100
   */
    public boolean playerStat(String input) {

        try{

            int stat = Integer.parseInt(input);

            if(stat < 0 || stat > 100 ){
                JOptionPane.showMessageDialog(null,"Sorry, player stat need to be from 0-100");
                return false;
            }

            else{
                return true;
            }
        }

        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,"Invalid input, it needs to be a integer");
            return false;

        }

    }

}
