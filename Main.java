import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
public class Main{
    static JFrame f=new JFrame("Pong");//JFrame is a way to make window for GUI based apps    
     public static void main(String[] args){
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);//makes it so exits on close button click
        f.setSize(650,495);//the size of the game will be 480x640 so JFrame needs to be slightly larger
        PongGame game=new PongGame();
        f.add(game);
        f.setVisible(true);//show the window
       //to create a timer(a timer is the block of code that is executed constantly in a program through the runtime) 
        Timer timer = new Timer(16, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {

        //game logic
        game.gameLogic();

        //repaint the screen
        game.repaint();


    }});
     timer.start();
    }
}