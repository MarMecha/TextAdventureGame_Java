package OtherCommands;

import Convo.InsertDescriptions;
import Interfaces.InterfaceKillable;
import Interfaces.InterfaceOpenable;
import Interfaces.InterfaceTakable;
import Interfaces.InterfaceTalkable;
import Rooms.Room;
import moves.HelpCommand;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Initialization {

    private static List<Room> rooms = new ArrayList<>();

    //Προσθηκη περιγραφης για καθε δωματιο
    public static Room Crossroad = new Room(InsertDescriptions.readDescriptions()[0]);
    public static Room Achaean_Ships = new Room(InsertDescriptions.readDescriptions()[1]);
    public static Room Cave = new Room(InsertDescriptions.readDescriptions()[2]);
    public static Room TroyWall = new Room(InsertDescriptions.readDescriptions()[3]);
    public static Room Achaean_Base = new Room(InsertDescriptions.readDescriptions()[4]);
    public static Room Tent = new Room(InsertDescriptions.readDescriptions()[5]);
    public static Room Leaders_Tent = new Room(InsertDescriptions.readDescriptions()[6]);
    public static Room Wooden_Horse = new Room(InsertDescriptions.readDescriptions()[7]);
    public static Room Priam_Hideout = new Room(InsertDescriptions.readDescriptions()[8]);


    public static Room currentRoom = new Room();

    private static List<InterfaceOpenable> openableItems = Arrays.asList(GameObjects.box,GameObjects.gates);
    private static List<InterfaceTakable> takableItems = Arrays.asList(GameObjects.sword,GameObjects.armor,GameObjects.map,GameObjects.divineblade);
    private static List<InterfaceTakable> StarterItems = Arrays.asList(GameObjects.key);
    private static List<InterfaceTalkable> talkableChar = Arrays.asList(GameObjects.guard);
    private static List<InterfaceKillable> killableChar = Arrays.asList(GameObjects.king,GameObjects.monster);


    public static void initialize() throws IOException, ClassNotFoundException {
        //Παρων δωματιο
        currentRoom = Crossroad;
        //Δυνατες κατευθυνσεις για καθε δωματιο
        Crossroad.setStages(Achaean_Ships, Cave, TroyWall, Achaean_Base);
        Achaean_Ships.setStages(null,null,Crossroad,null);
        Cave.setStages(null,null,null, Crossroad);
        TroyWall.setStages(Crossroad,null,null,null);
        Achaean_Ships.setStages(null,null,Crossroad,null);
        Achaean_Base.setStages(Leaders_Tent,Crossroad,Tent,Wooden_Horse);
        Tent.setStages(Achaean_Base,null,null,null);
        Wooden_Horse.setStages(null,Achaean_Base,null,null);
        Leaders_Tent.setStages(null,null,Achaean_Base,null);



        //Κληση βοηθειας απο τον χρηστη
        HelpCommand.getHelpArray().add("1. save 'Save your game'");
        HelpCommand.getHelpArray().add("2. bag 'Check your belongings'");
        HelpCommand.getHelpArray().add("3. look 'Take a look around you'");
        HelpCommand.getHelpArray().add("4. quit 'Quit game'");
        HelpCommand.getHelpArray().add("5. go (north-east-south-west)");
        HelpCommand.getHelpArray().add("6. open 'something'");
        HelpCommand.getHelpArray().add("7. kill 'someone or something'");
        HelpCommand.getHelpArray().add("8. talk 'someone'\n");


        for(InterfaceTakable p : getStarterItems())
        {
            Inventory.getBag().add(p);
        }

        FirstSaveCommand.doProcessing();

    }
    @SuppressWarnings("rawtypes")
    public static List getRooms()
    {
        return rooms;
    }
    public static List<InterfaceOpenable> getOpenableItems()
    {
        return openableItems;
    }
    public static List<InterfaceTakable> getTakableItems()
    {
        return takableItems;
    }
    public static List<InterfaceTakable> getStarterItems()
    {
        return StarterItems;
    }
    public static List<InterfaceTalkable> getTalkableChar()
    {
        return talkableChar;
    }
    public static List<InterfaceKillable> getKillableChar() {return killableChar;}


}
