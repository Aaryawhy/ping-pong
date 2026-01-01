
import java.awt.*;
public class Ball {
    static final int MAX_SPEED=7;
    private int x,y,size,speed;
    public int cx,cy;
    private Color colour;
    public Ball(int x,int y,int cx,int cy,int size,int speed,Color colour){
        this.x=x;
        this.y=y;
        this.cx=cx;
        this.cy=cy;
        this.size=size;
        this.speed=speed;
        this.colour=colour;
    }
    public void paint(Graphics g){
        //setting brush colour to ball colour
        g.setColor(colour);
        //painting ball at x,y with width and height of size
        g.fillOval(x, y, size, size);
    }
    public void moveBall(){
        x+=cx;
        y+=cy;
    }
    public void bounce(int top, int bottom){
        if(y>(bottom-size-2) || y<top){
            cy=cy*-1;
        }
        else if(x<=0 || x>=(640)){
            cx=cx*-1;
        }
    }
    int getY(){
        return y;
    }
    int getX(){
        return x;
    }
    void react(int xx,int yy){//, int yy){
        cx=cx*xx;
        cy=cy*yy;
    }
    int getSize(){
        return size;
    }
    void acc(){
        //done according to the tutorial
        if(speed<MAX_SPEED){
        ++speed;
        cx=(cx/Math.abs(cx)*speed);
        cy=(cy/Math.abs(cy)*speed);
        }
    }
}
