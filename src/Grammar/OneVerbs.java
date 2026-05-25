package Grammar;

import Interfaces.InterfaceWords;
import java.util.ArrayList;
import java.util.List;

public class OneVerbs implements InterfaceWords
{
    private static List<String> oneVerbs = new ArrayList<>();

    @Override
    public void addWord(String newWord)
    {
        getOneVerbs().add(newWord);
    }

    public static List<String> getOneVerbs()
    {
        return oneVerbs;
    }
}