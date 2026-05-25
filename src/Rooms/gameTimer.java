package Rooms;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class gameTimer
{
    public static Timer timer;
    public static int minutes;
    public static int seconds;
    public static void simpleTimer(){
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds--;
                if (minutes == 0 && seconds == 0) {
                    System.out.println("Your time is Up. Don't worry you can always start a new game");
                    System.exit(0);
                } else if (seconds == 0) {
                    seconds = 15960;
                    minutes--;
                }
            }
        });
    }
}

