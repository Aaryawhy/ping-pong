//make it so that score blinks in a certain colour when a point is scored, make AI better, add background, add two player functionality,fix bugs
import javax.swing.*;
import java.awt.*;//to use graphics and colour classes
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
public class PongGame extends JPanel implements MouseMotionListener{
    static final int WIN_W=640, WIN_H=480;
    int c=0;//to check if the ball has visited the goal at least once
    private int bounce_count=0;
    private Ball ball;
    private Paddle upad,epad;
    private int uScore,pScore;
    private int userMouseY;//stores y position of user's mouse
    public PongGame(){
        ball=new Ball(300,200,3,3,5,3,Color.MAGENTA);
        upad=new Paddle(10,200,75,7,Color.YELLOW);
        epad=new Paddle(610,200,75,3,Color.red);
        userMouseY=0;
        addMouseMotionListener(this);//listens for motion events on this object
        uScore=0;pScore=0;
       // bounce_count=0;
    }
    public void paintComponent(Graphics g){
        //drawing the bg and setting colour to black
        int pus=0,pps=0;
        g.setColor(Color.BLACK);
        g.fillRect(0,0,WIN_W,WIN_H);
        ball.paint(g);
        epad.paint(g);
        upad.paint(g);
        g.setColor(Color.WHITE);
        g.drawString("USER ["+uScore+"] BRUH ["+pScore+"]", 250,10);
    }
    void checkCollision(Paddle p, Ball b){
        if(b.getX()<=(p.getX()+p.getP_W())&&(b.getX()>=p.getX()-b.getSize())){
            //ygyu7g
        if((b.getY()<p.getY()+p.getP_H() && b.getY()>p.getY())){
            b.react(-1,1);
            ++bounce_count;
        }}
    }    
    void update(Ball b,int locux,int locpx){
        if(c==0){
        if(b.getX()<locux){
            ++pScore;
            ++c;
            return;
        }
        else if(b.getX()>locpx){
            ++uScore;
            ++c;
            return;
        }
    }
    if(b.getX()>locux && b.getX()<locpx){
        c=0;
    }
    }
    public void gameLogic(){
        ball.moveBall();
        ball.bounce(0,WIN_H);
        upad.movetowards(userMouseY);
        epad.movetowards(ball.getY());
        checkCollision(epad, ball);
        checkCollision(upad, ball);
        update(ball,upad.getX(),epad.getX()+epad.getP_W());
        if(bounce_count==5){
            bounce_count=0;
            ball.acc();
        }
    }
    @Override
    public void mouseDragged(MouseEvent e){
    }
    @Override
    public void mouseMoved(MouseEvent e){
        userMouseY=e.getY();
    }
    // @Override
    // public void keyPressed(KeyEvent e){

    // }
    // @Override
    // public void keyTyped(KeyEvent e){
        
    // }
    // @Override
    // public void keyReleased(KeyEvent e){
        
    // }
}
