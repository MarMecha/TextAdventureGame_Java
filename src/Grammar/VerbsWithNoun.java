package Grammar;

import Interfaces.InterfaceWords;

import java.util.ArrayList;
import java.util.List;

public class VerbsWithNoun implements InterfaceWords
{
    private static List<String> verbsWithNoun = new ArrayList<>();

    @Override
    public void addWord(String newWord)
    {
        getVerbsWithNoun().add(newWord);
    }

    public static List<String> getVerbsWithNoun()
    {
        return verbsWithNoun;
    }
}
