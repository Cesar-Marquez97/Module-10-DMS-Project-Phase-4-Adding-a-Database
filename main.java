import javax.swing.*;


/*
   Cesar Marquez
   CEN 3024C - Software Development 1
   November 05, 2025
   main.java v.4
   This application is for the Liverpool F.C Roster Manager
   It will have the UI and the user will be able to interact with this program
 */
public class main {

    public static void main(String[] args) {

        //Starts the GUI
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {

                soccerPlayer soccerPlayer = new soccerPlayer();
                inputCheck input = new inputCheck();

               new programUI(soccerPlayer, input);

            }
        });
    }
}


