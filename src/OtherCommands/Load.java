package OtherCommands;

import Convo.Parser;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Load
{
    private static List<String> savedCommands = new ArrayList<>();
    private static String inputCommand;
    private static String[] parsedCommand;


    // Loads game from last checkpoint
    public static void loadGame() throws IOException
    {

        try
        {
            FileReader reader = new FileReader("SaveLog.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line;

            while ((line = bufferedReader.readLine()) != null)
            {
                savedCommands.add(line);
            }
            reader.close();

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

        for (String x : savedCommands)
        {

            inputCommand = x;
            parsedCommand = Parser.translate(inputCommand);
            ApplyCommands.applyCommands(parsedCommand);
            GameStatus.ProcessGame();
        }
    }
}
