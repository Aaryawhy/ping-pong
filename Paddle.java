import java.awt.*;
public class Paddle {
    private int height,x,y,speed;
    private Color color;
    static int P_W=15;
    public Paddle(int x,int y,int height,int speed,Color color){
        this.x=x;
        this.y=y;
        this.height=height;
        this.speed=speed;
        this.color=color;
    }
    public void paint(Graphics g){
        g.setColor(color);
        g.drawRect(x, y, P_W, height);
    }
    public void movetowards(int moveToY){
        int cy=y+height/2;//location of center of paddle
        if(Math.abs(moveToY-cy)>=speed){
        if (cy<moveToY){
            y+=speed;
        }
        if(cy>moveToY){
            y-=speed;
        }
    }
    }
    int getX()
    {
        return x;
    }
    int getY(){
        return y;
    }
    int getP_W(){
        return P_W;
    }
    int getP_H(){
        return height;
    }
}
