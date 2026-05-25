package OtherCommands;

import Interfaces.InterfaceDirections;
import java.util.Arrays;
import java.util.List;


public class CheckStages
{
    private static List<InterfaceDirections> directions = Arrays.asList(GameObjects.northDirection //δημιουργεια λιστας με τις κατευθ
                                                            ,GameObjects.eastDirection,GameObjects.southDirection,GameObjects.westDirection);
    private static boolean printD = true;

    // Checks the direction given and changes Room if possible
    public static void checkHall(String secondCommand)
    {
        boolean found=false;
        //το getDirecions() επιστρέφει μια List<InterfaceDirections> 
        for (InterfaceDirections p : getDirections()) // παιρνει και τσεκαρει ολες τις κατευθ που υπαρχουν στο παρον δωμάτιο 
        {                   //Σε κάθε επανάληψη αποθηκεύεται στη μεταβλητη p το τρέχον αντικείμενο το οποίο είναι μια κατευθ(north, east, we...)
            if (secondCommand.equalsIgnoreCase(p.getStringItem())) //Αν μέσα στο δωμάτιο υπάρχει κατευθ που να ταιριάζει με αυτη που έδωσε ο user
            {
                found=true;             //κατευθ βρεθηκε
                p.checkDirections();    //πραγματοποιείτε η μετακίνηση στη τάδε κατευθ
            }
        }
        if (found==false)               // Αμα δεν βρεθει 
        {
            setPrintD(false);   // θέτει το πριντ σε false και δεν εκτυπώνει
        }

        if (getPrintD() == true) Initialization.currentRoom.printDescription(); // Αν το printD παραμείνει ίδιο εκτυπώνει τα καινούρια δεδομένα
    }


    public static List<InterfaceDirections> getDirections()
    {
        return directions;
    }

    public static boolean getPrintD()
    {
        return printD;
    }

    public static void setPrintD(boolean printD)
    {
        CheckStages.printD = printD;
    }
}
