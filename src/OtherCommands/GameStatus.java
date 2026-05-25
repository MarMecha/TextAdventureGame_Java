package OtherCommands;

import Convo.Output;
import Interactions.Guard;
import Interactions.King;
import Interactions.Monster;
import Items.*;

import static OtherCommands.Initialization.*;

public class GameStatus
{
    private static int armorVar=0;
    private static int swordVar=0;
    private static int printvar=0;
    private static int DivineVar=0;
    private static int printvar2=0;
    private static int printvar3=0;


    public static void ProcessGame()
    {

        if (Initialization.currentRoom==Initialization.Crossroad)
        {
            System.out.println("This is your starting point.");

        }
        if (Initialization.currentRoom==Initialization.Achaean_Base)
        {
            System.out.println("\nWhere do you wanna go?");
        }
        if (Initialization.currentRoom==Initialization.Achaean_Ships)
        {
            if (Map.getTakenStatus()==false){
                System.out.println("Don't You think you are missing something?");
            }
            if (Map.getTakenStatus()==true){
                System.out.println("Its time to return home fellas!");
                Output.gameComplete();
                Save.clearTempFile();
                Save.clearSaveFile();
                System.exit(0);

            }
        }
        if (Initialization.currentRoom==Initialization.Cave)
        {
            Initialization.currentRoom.setDescription("You feeling ready now?\n");
            if (PlayerSetUp.playerdmg<50 && PlayerSetUp.playerhp<100)
            {

                if (Monster.getKilledStatus()==true)
                {
                    Output.printYouDied();
                    Save.clearTempFile();
                    System.exit(0);
                }
            }
            else if (PlayerSetUp.playerhp>100 && PlayerSetUp.playerdmg <1000)
            {
                if (Monster.getKilledStatus()==true)
                {
                    Output.printYouDied();
                    Save.clearTempFile();
                    System.exit(0);
                }

            }
            else
            {
                if (Monster.getKilledStatus()==true)
                {
                    if (printvar3==0) {
                        Output.printMonsterKilled();
                        System.out.println("\nYou are a hero praised by the gods!" +
                                "\nThere is something that looks like a map in here.");
                        printvar3=1;
                    }
                }
            }
            if (Map.getTakenStatus()==true){
                System.out.println("This is the map to return in our homeland!");
                Achaean_Ships.setDescription("");
            }
        }
        if (Initialization.currentRoom==Initialization.TroyWall)
        {
            System.out.println(" You can't go that way!");
        }

        if (Initialization.currentRoom==Initialization.Tent)
        {
            if (TentLootBox.getOpenStatus()==true)
            {
                if (Sword.getTakenStatus() == true)
                {
                    if (swordVar == 0)
                    {
                        PlayerSetUp.playerdmg= PlayerSetUp.playerdmg + 50;
                        System.out.println("Your dmg increased to:" + PlayerSetUp.playerdmg);
                        PlayerSetUp.playerWeapon = "Long Sword";
                        swordVar = 1;
                    }

                }
            }
            if (Armor.getTakenStatus()==true)
            {
                if (armorVar==0)
                {
                    PlayerSetUp.playerhp = PlayerSetUp.playerhp + 100;
                    System.out.println("Your hp increased to:" + PlayerSetUp.playerhp);
                    armorVar = 1;
                }
            }
            if (Armor.getTakenStatus()==true && Sword.getTakenStatus()==true)
            {
                Cave.setDescription("\nThe creature is still here guarding its enter.\n" +
                        "There must be a secret in there!\n\n");
                Initialization.currentRoom.setDescription("You are in your Tent\n");
            }

        }

        if (Initialization.currentRoom==Initialization.Leaders_Tent)
        {
            System.out.println("Not fun getting yield on huh? :P");
        }
        if (Initialization.currentRoom==Initialization.Wooden_Horse)
        {

            if (Guard.getTalkedStatus()==true && Armor.getTakenStatus() == true && Sword.getTakenStatus() == true)
            {
                if (Armor.getTakenStatus() == true && Sword.getTakenStatus() == true )
                {
                    if (printvar==0)
                    {
                        Output.travelingTime();
                        Initialization.Wooden_Horse.setStages(Priam_Hideout, null, null, null);
                        printvar=1;
                    }

                }
                else
                {
                    System.out.println("Go get your equipments! PUNK!!\n\nHe wasn't very nice huh? XD");
                }
                if(Gates.getOpenStatus() == true)
                {
                    Initialization.Wooden_Horse.setDescription("");
                    System.out.println("You have to find and kill the king.");
                }
            }
        }
        if (Initialization.currentRoom == Priam_Hideout)
        {

            if (King.getKilledStatus() == true)
            {
                Initialization.Priam_Hideout.setDescription("");
                if (printvar2==0)
                {
                    System.out.println("The war will end soon.\n" +
                            "He was trying to keep this unique blade hidden.");
                    printvar2=1;
                }
                if (DivineBlade.getTakenStatus()==true)
                {
                    if (DivineVar == 0)
                    {
                        PlayerSetUp.playerdmg = PlayerSetUp.playerdmg + 1000;
                        PlayerSetUp.playerWeapon = "Divine Blade";
                        System.out.println("Your damage increased to:" + PlayerSetUp.playerdmg);
                        DivineVar = 1;
                        Output.delayGame(1500);
                        System.out.println("The war has ended.\nYou are back at your starting point.");
                        Initialization.Crossroad.setDescription("");
                        Crossroad.setStages(Achaean_Ships, Cave, null, null);
                        Cave.setDescription("The monster is still here. I think it time to deal with it.");
                        Initialization.currentRoom=Initialization.Crossroad;
                    }
                }
            }
        }
    }

}
