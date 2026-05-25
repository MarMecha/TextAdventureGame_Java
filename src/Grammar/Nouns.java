package Grammar;

import Interfaces.InterfaceWords;

import java.util.ArrayList;
import java.util.List;

public class Nouns implements InterfaceWords
{
    public  static List<String> nouns = new ArrayList<>();

    @Override
    public void addWord(String newWord)
    {
        getNouns().add(newWord);
    }

    public static List<String> getNouns()
    {
        return nouns;
    }
}
