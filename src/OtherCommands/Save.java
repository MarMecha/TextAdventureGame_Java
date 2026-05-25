package OtherCommands;

import java.io.*;

public class Save
{
    @SuppressWarnings("unused")
    private static boolean saveStatus;

    //Saves a command temporarily (Every command)
    public static void saveCommand(String command)
    {
        try
        {
            FileWriter writer = new FileWriter("TempSaving.txt", true);

            writer.write(command+"\r\n");
            writer.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }

    //Copies temporarily saved commands to permanent saved commands.(Saving Game)
    public static void saveGame()
    {
        InputStream inStream = null;
        OutputStream outStream = null;
        try
        {
            File file1 =new File("TempSaving.txt");
            File file2 =new File("SaveLog.txt");
            inStream = new FileInputStream(file1);
            outStream = new FileOutputStream(file2);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inStream.read(buffer)) > 0)
            {
                outStream.write(buffer, 0, length);
            }

            if (inStream != null) inStream.close();
            if (outStream != null) outStream.close();
        }

        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    // Clears all the temporarily saved commands.If user quits or something.
    public static void clearTempFile()
    {
        try
        {
            FileWriter writer = new FileWriter("TempSaving.txt", false);
            writer.write("");
            writer.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }


    // Clears all permanently saved commands. Occurs when user saves game
    public static void clearSaveFile()
    {
        try
        {
            FileWriter writer = new FileWriter("SaveLog.txt", false);
            writer.write("");
            writer.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

}
