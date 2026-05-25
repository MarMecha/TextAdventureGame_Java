package Convo;

import Interfaces.InterfaceTakable;
import OtherCommands.Inventory;
import OtherCommands.PlayerSetUp;
import moves.HelpCommand;

public class Output
{
    public static void delayGame(int t)
    {
        try
        {
            Thread.sleep(t);
        }
        catch (InterruptedException e)
        {
            e.printStackTrace();
        }
    }
    public static void travelingTime()
    {
        System.out.println("Get ready warrior! When you will get out of this Horse again" +
                " ,you will be in Troy!");
        delayGame(2000);
        System.out.println("\n.........." +
                "\n...." +
                "\n..." +
                "\n.." +
                "\n." +
                "\n%&8*!2@$5)#(_+@$%^%!!@#" +
                "\n....." +
                "\n..." +
                "\n...." +
                "\n.........");
        delayGame(2000);
        System.out.println("\nThe horse is moving .They took the bait!" +
                "\nhahahahah fools!" +
                "\n.........." +
                "\n......." +
                "\n...." +
                "\n....." );
        delayGame(2000);
        System.out.println("\nYou are inside walls .The Trojans are sleeping." +
                "\nYou have to open the gates so your comrades can invade ,before they wake up.");
    }
    public static void printMonsterKilled()
    {
        System.out.println("You defeated the monster with your divine blade.");
        delayGame(1000);
    }
    public static void gameComplete()
    {
        delayGame(2000);
        System.out.println("\n\t\tGAME COMPLETE\t\t\n" +
                "\n\t\tCONGRATULATIONS\t\t\n");
    }
    public static void printYouDied()
    {
        System.out.println("\nIn the gods name it took your whole Hp in One shot!" +
                "\nI told you your current status ain't enough for that creature!");
        System.out.println("\n\t\tGAME OVER\t\t\n");

    }


    public static void printWrongSyntax()
    {
        System.out.println("\nI don't understand you dude .Ask for help\n");
    }
    public static void printNoExit()
    {
        System.out.println("\nYou can't go that way.\n");
    }

    public static void printNoItem()
    {
        System.out.println("\nThere is no such thing around you.\n");
    }
    public static void printCantDo()
    {
        System.out.println("\nYou can't do that!\n");
    }
    public static void printDoneAlready()
    {
        System.out.println("\nYou have already done that.\n");
    }
    public static void printCantTalk(){
        System.out.println("\nThere is none you can talk too.\n");
    }

    public static void printWriteProperEnglish()
    {
        System.out.println("\nPlease write some proper English to understand..\n");
    }
    public static void printNoSave()
    {
        System.out.println("\n" +
                "Sorry ,there is no checkpoint saved.\n" +
                "A new game has started.\n");
    }

    public static void printSaveQuestion()
    {
        System.out.println("\n\nPress 0 to start a new game.");
        System.out.println("Press 1 to continue from your last save.");
    }

    public static void printHelp()
    {
        System.out.println("\nAVAILABLE COMMANDS\n");
        for (String p : HelpCommand.getHelpArray())
            System.out.println(p);
    }
    public static void printAllBagItems()
    {
        System.out.println("\nBag Items:\t\t\n");
        printBag();
    }
    public static void printBag()
    {
        for (InterfaceTakable p : Inventory.getBag())
        {
            System.out.println(" - "+p.getBagStringItem());
        }
    }

    public static void printPromt() //γραμμη γραφεις χρηστη
    {
        System.out.printf("\n> ");
    }
    public static void printGameSaved()
    {
        System.out.printf("\nGame saved.\n");
    }

    public static void printWelcomeMessage()
    {
        System.out.println("\n\nWELCOME TO OUR GAME\nThis is a game about the Trojan war!\n\n" +
                "Your current status are:" +
                "\nHP = " + PlayerSetUp.playerhp +
                "\nDMG = " + PlayerSetUp.playerdmg +
                "\nWeapon = " + PlayerSetUp.playerWeapon+
                "\nYou are in the middle of a crossroad.\n" +
                "In north is the sea where the boats of the Achaeans sit.\n" +
                "In west is the base of the Achaean.\n" +
                "In south are the walls of Troy.\n" +
                "In east is emptiness but a cave.\n");

    }
}