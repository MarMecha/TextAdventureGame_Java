package Rooms;


import java.util.ArrayList;
import java.util.List;

public class Room {
    private String description;
    private final Room[] stagesArray = new Room[4]; //δηλωση λιστας
    private List<String> includedItems = new ArrayList<>();
    private List<String> includedChar = new ArrayList<>();

    public Room()
    {

    }

    public Room(String descr)
    {
        setDescription(descr);
    }


    public void setStages(Room north,Room east,Room south,Room west) //λιστα
    {
        this.stagesArray[0]=north;
        this.stagesArray[1]=east;
        this.stagesArray[2]=south;
        this.stagesArray[3]=west;
    }

    public Room[] getStagesArray()// επιστροφη κατευθηνσης δωματιου
    {
        return stagesArray;
    }

    public void printDescription()
    {
        System.out.printf(this.getDescription());
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public List<String> getIncludedItems()
    {
        return includedItems;
    }
    public  List<String> getIncludedChar()
    {
        return includedChar;
    }



}
