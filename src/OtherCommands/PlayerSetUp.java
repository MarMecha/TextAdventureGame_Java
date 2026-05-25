package OtherCommands;

public class PlayerSetUp
{
    public static int playerhp=10;
    public static int playerdmg=5;
    public static String playerWeapon="Fist";


    public static void printStatus()
    {
        System.out.printf("\nHP = "+ playerhp);
        System.out.printf("\nDMG = "+ playerdmg);
        System.out.printf("\nWeapon : "+ playerWeapon+"\n");
    }
}
