package OtherCommands;

import Grammar.*;
import Interactions.*;
import Items.*;
import directions.*;
import moves.*;

public class GameObjects
{     //δηλωση ολων των στοιχειων(κατευθυνσεις, εντολες, αντικειμενα) του παιχνιδιου

    //γραμματικη
    public static OneVerbs oneVerb = new OneVerbs();
    public static VerbsWithNoun verbsWithNoun = new VerbsWithNoun();
    public static Nouns noun = new Nouns();

    //εντολες με ρηματα και ουσιαστικα
    public static GoCommand go = new GoCommand(verbsWithNoun);
    public static OpenCommand open = new OpenCommand(verbsWithNoun);
    public static TakeCommand take = new TakeCommand(verbsWithNoun);
    public static TalkCommand talk = new TalkCommand(verbsWithNoun);
    public static KillCommand kill = new KillCommand(verbsWithNoun);

    //μονολεκτικες εντολες
    public static BagCommand bag = new BagCommand(oneVerb);
    public static SaveCommand save = new SaveCommand(oneVerb);
    public static HelpCommand help = new HelpCommand(oneVerb);
    public static QuitCommand exit = new QuitCommand(oneVerb);
    public static LookCommand look = new LookCommand(oneVerb);

    //αντικειμενα(ουσιαστικα)
    public static TentLootBox box = new TentLootBox(Initialization.Tent,noun);
    public static Sword sword = new Sword(Initialization.Tent,noun);
    public static Armor armor = new Armor(Initialization.Tent,noun);
    public static YourKey key = new YourKey(noun);
    public static Map map = new Map(Initialization.Cave,noun);
    public static Gates gates = new Gates(Initialization.Wooden_Horse,noun);
    public static DivineBlade divineblade = new DivineBlade(Initialization.Priam_Hideout,noun);
    //Αλλοι χαρακτηρες
    public static Guard guard = new Guard(Initialization.Wooden_Horse,noun);
    public static King king = new King(Initialization.Priam_Hideout,noun);
    public static Monster monster = new Monster(Initialization.Cave,noun);
    //κατευθυνσεις
    public static NorthDirection northDirection = new NorthDirection(noun);
    public static EastDirection eastDirection = new EastDirection(noun);
    public static SouthDirection southDirection = new SouthDirection(noun);
    public static WestDirection westDirection = new WestDirection(noun);



}
