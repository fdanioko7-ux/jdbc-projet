package sn.isep.isepcash;
import java.sql.*;
import java.io.IOException;
public class Main{
    public static void main(String[] args){
        System.out.println("Bonjour isepcash");
    
try{

            ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
            try (Connection cx = bd.ouvrir()) {
                DatabaseMetaData meta = cx.getMetaData();
                System.out.println("Connecte a " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
            }catch(SQLException e){

            }
        }catch(IOException e){

        }
        }
}