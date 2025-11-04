
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

/*
   Cesar Marquez
   CEN 3024C - Software Development 1
   November 05, 2025
   soccerPlayer.java v.4
   This will handle soccer player info and cover the CRUD
   There are nine methods
 */
public class soccerPlayer {

    private int jerseyNumber;
    private String playerName;
    private int age;
    private String nationality;
    private String position;
    private char dominantFoot;
    private int athleticism;
    private int attackingSkill;
    private int defense;
    private int soccerSkill;

    //for the database
    private Connection connection;


    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public char getDominantFoot() {
        return dominantFoot;
    }

    public void setDominantFoot(char dominantFoot) {
        this.dominantFoot = dominantFoot;
    }

    public int getAthleticism() {
        return athleticism;
    }

    public void setAthleticism(int athleticism) {
        this.athleticism = athleticism;
    }

    public int getAttackingSkill() {
        return attackingSkill;
    }

    public void setAttackingSkill(int attackingSkill) {
        this.attackingSkill = attackingSkill;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSoccerSkill() {
        return soccerSkill;
    }

    public void setSoccerSkill(int soccerSkill) {
        this.soccerSkill = soccerSkill;
    }

    /*
    method: connectmySQL
    parameters: String database, String tableName, String root, String password
    return: boolean
    purpose: attempths to connect to msql
    requirements:
    */
    public boolean connectmySQL(String database, String tableName, String root, String password) {

        //database url
        String url = "jdbc:mysql://localhost:3306/"+database;

        //Connection connection = null;
        boolean success = false;

//        if(connection != null){
//            return true;
//        }

        //try & catch to access mySQL
        try{
            connection = DriverManager.getConnection(url, root, password);

            String sql = "SHOW TABLES LIKE"+ "'"+tableName+"'";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            if(!resultSet.next()){
                JOptionPane.showMessageDialog(null,tableName +"does not exits");
                success = false;
            }
            else{
                success = true;
            }
        }
        catch(SQLException e){
            connection = null;
            JOptionPane.showMessageDialog(null,e);
            success = false;
        }

        return success;
    }

    /*
    method: mySQLData
    parameters:  DefaultTableModel table , String[]array columns,String userTable
    return: void
    purpose: fetch the data from the mysql to the JTable
    requirements: none
    */
    public void mySQLData(DefaultTableModel table, String[] columns ,String userTable) {

        //try & catch to access mySQL
        try{

            String sql = "SELECT * FROM "+ userTable;
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            table.setRowCount(0);

            while(resultSet.next()) {
                Object[] row = new Object[columns.length];

                for(int i = 0; i < columns.length; i++) {
                    row[i] = resultSet.getObject(columns[i]);
                }

                table.addRow(row);
            }

        }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null, e + "\n Error: fetching the data from the database");
        }

    }

    /*
      method: signPlayer (add data)
      parameters: string new player, String userTable
      return: boolean
      purpose: add a new player to the roster
      requirements: none
    */
    public boolean signPlayer(String newPlayer, String userTable) {

        //brekaing the string into part
        int jersey = Integer.parseInt( newPlayer.split("-")[0]);
        String name =  newPlayer.split("-")[1];
        int age = Integer.parseInt( newPlayer.split("-")[2]);
        String nationality =  newPlayer.split("-")[3];
        String position =  newPlayer.split("-")[4];
        String foot =  newPlayer.split("-")[5];
        int playerAth = Integer.parseInt( newPlayer.split("-")[6]);
        int playerAtt = Integer.parseInt( newPlayer.split("-")[7]);
        int playerDef = Integer.parseInt( newPlayer.split("-")[8]);
        int playerSoc = Integer.parseInt( newPlayer.split("-")[9]);


        //try & catch to access mySQL
        try{

            String sql =    "INSERT INTO " + userTable+ " (JerseyID  ,Name, Age, Nationality, Position, DominantFoot, Athleticism, AttackingSkill, Defense, SoccerSkill) VALUES (" +
                                jersey + "," +
                                "'"+ name + "'," +
                                age + "," +
                                "'"+ nationality + "'," +
                                "'"+ position + "'," +
                                "'"+ foot + "'," +
                                playerAth + "," +
                                playerAtt + "," +
                                playerDef + "," +
                                playerSoc +  ")";

            Statement statement = connection.createStatement();
            statement.executeUpdate(sql);
            return true;
        }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null, " Error: inserting data to the database" + e.getMessage());
            return false;
        }


    }

    /*
      method: release player (remove data)
      parameters: string id, String userTable
      return: boolean
      purpose: remove specific player from the roster
      requirements: none
    */
    //TODO
    public boolean releasePlayer(String id, String userTable) {

        int playerID = Integer.parseInt(id);

        try{
            String sql = "DELETE FROM " + userTable+ " WHERE JerseyID = " + playerID;
            Statement statement = connection.createStatement();
            statement.executeUpdate(sql);
            return true;

        }
        catch(SQLException e){
            return  false;
        }
    }

    /*
      method: sortPlayer
      parameters: DefaultTableModel table, String[] columns, String userTable
      return: boolean
      purpose: sort the player best overall rating
      requirements: none
    */
    public boolean sortPlayer(DefaultTableModel table, String[] columns, String userTable){

        //try & catch to send a query
        try{

//            String sql = "SELECT * FROM liverpoolPlayers ORDER BY JerseyID ASC";
            String sql = "SELECT JerseyID,Name, Age, Nationality, Position, DominantFoot, Athleticism, AttackingSkill, Defense, SoccerSkill  FROM "+ userTable + " ORDER BY (Athleticism + AttackingSkill + Defense + SoccerSkill) / 4 DESC";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            table.setRowCount(0);

            while(resultSet.next()) {
                Object[] row = new Object[columns.length];

                for(int i = 0; i < columns.length; i++) {
                    row[i] = resultSet.getObject(columns[i]);
                }

                table.addRow(row);
            }
            return true;

        }
        catch(SQLException e){
            return false;
        }

    }

    /*
      method: UpdatePlayer (update data)
      parameters: string info, String userTable
      return: boolean
      purpose: update information from a specific player
      requirements: none
    */
    //TODO
    public boolean updatePlayer(String info, String userTable) {

        int id = Integer.parseInt(String.valueOf(info.split("-")[0]));
        String name = String.valueOf(info.split("-")[1]);
        int age = Integer.parseInt(String.valueOf(info.split("-")[2]));
        String nationality = String.valueOf(info.split("-")[3]);
        String position = String.valueOf(info.split("-")[4]);
        String foot = String.valueOf(info.split("-")[5]);
        int playerAth = Integer.parseInt(String.valueOf(info.split("-")[6]));
        int playerAtt = Integer.parseInt(String.valueOf(info.split("-")[7]));
        int playerDef = Integer.parseInt(String.valueOf(info.split("-")[8]));
        int playerSoc = Integer.parseInt(String.valueOf(info.split("-")[9]));

        //try & catch to access mySQL
        try{

            String sql =    "UPDATE " +userTable + " SET " +
                            "Name =  '"+ name + "'," +
                            "Age =  '"+ age + "'," +
                            "Nationality =  '"+ nationality + "'," +
                            "Position =  '"+ position + "'," +
                            "DominantFoot =  '"+ foot + "'," +
                            "Athleticism =  "+ playerAth + "," +
                            "AttackingSkill =  "+ playerAtt + "," +
                            "Defense =  "+ playerDef + "," +
                            "SoccerSkill =  "+ playerSoc +
                            " WHERE JerseyID = " + id;

            Statement statement = connection.createStatement();
            statement.executeUpdate(sql);
            return true;
        }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }

    }

    /*
      method: overallRating (Custom action)
      parameters: String name,  int ath, int att, int def, int soc
      return: String
      purpose: calculate the overall player rating
      requirements: none
     */
    //TODO
    public String overallRating(String name,  int ath, int att, int def, int soc) {


        float result;

        //calculation
        result = (float) (ath + att + def + soc) / 4;
        return  "Player: " + name + "\n"+
                "Overall Rating: " + result;

    }


    /*
    method: getConnection()
    parameters: none
    return: none
    purpose: return the connection
    requirements:
    */
    public Connection getConnection() {
        return connection;
    }

    /*
    method: disconnectmySQL
    parameters: none
    return: boolean
    purpose: attempths to disconnect to msql
    requirements:
    */
    public boolean disconnectmySQL() {

        boolean disconnect = false;

        //try & catch to exit mySQL
        try{

            if(!connection.isClosed() && connection != null){
                connection.close();
                disconnect = true;
            }

        }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null, e);
            disconnect = false;
        }

        return disconnect;
    }

}
