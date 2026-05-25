import OtherCommands.ApplyCommands;
import OtherCommands.GameStatus;
import Convo.Input;
import Convo.Parser;
import Grammar.VerbsWithNoun;
import OtherCommands.Initialization;
import moves.QuitCommand;

import java.io.IOException;


public class Main {
    private static String inputCommand;
    private static String[] parsedCommand;

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Initialization.initialize();
        do
        {
            do
            {
                inputCommand = Input.CommandReader(); //Stage 1: User input
                parsedCommand = Parser.translate(inputCommand); //Stage 2: Identify grammar
            }while(Parser.isSyntaxOk()==false);
            ApplyCommands.applyCommands(parsedCommand); // Stage 3: Apply command
            GameStatus.ProcessGame(); // Synchronize game environment

        }while (QuitCommand.isExitGame()==false);
        System.exit(0);
    }
}