package Convo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.*;
import java.util.Scanner;

public class InsertDescriptions
{
    private static String descriptions[];
    private static String string = "";
    private static Scanner line = null;

    //Imports room descriptions from text file
    public static String[] readDescriptions()
    {
        try
        {
           FileReader reader = new FileReader("Description.txt");
           BufferedReader bufferedReader = new BufferedReader(reader);

           String line;
           while ((line = bufferedReader.readLine()) != null)
            {
                string=string + line;
            }
            reader.close();

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        finally
        {
            if (line != null)
            {
                line.close();
            }
        }

        string = string.replaceAll("\\\\n",System.lineSeparator());
        descriptions = string.split("\\*");
        return descriptions;
    }


}





