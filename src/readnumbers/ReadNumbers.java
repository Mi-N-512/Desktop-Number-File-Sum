/*Contributor
 tried act 4 does not work 
 */
package readnumbers;
import javax.swing.*;
import java.io.*;
import java.util.*;
/**
 *
 * @author Contributor
 */
public class ReadNumbers {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try{
        String filename = JOptionPane.showInputDialog("Enter the file name");
        Scanner scFile = new Scanner (new File (filename));
        int num, sum =0;
        while (scFile.hasNextInt());
        num =scFile.nextInt();
        sum = sum + num;
        scFile.close ();
        System.out.println("The sum is " + sum);//end try block
        }
        catch (IOException e)// was FileNotFoundException
        {
            System.out.println("Error " + e);//was File not found
        }//end catch block
        
        
    }//mian method
    
}
