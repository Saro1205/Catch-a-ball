import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.Graphics;
import java.awt.Window;
import static com.sun.java.accessibility.util.AWTEventMonitor.addMouseMotionListener;


class ballgame extends Frame implements MouseMotionListener{

    int circleX = 200;
    int circleY = 200;
    int circleRadise = 20;
    ballgame(){
        addMouseMotionListener(this);
        setSize(400,400);
        setLayout(null);
        setVisible(true);
        setTitle("Catch Me");
    }

    public void paint(Graphics g){
        super.paint(g);
        g.setColor(Color.RED);
        g.fillOval(circleX,circleY,2 * circleRadise,2 * circleRadise);

    }
    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
      int x = e.getX();
      int y = e.getY();

      if(x < circleX + circleRadise){
          circleX++;
      }
      if(x > circleX + circleRadise){
          circleX--;
      }
      if(y < circleY + circleRadise){
          circleY++;
      }
      if(y > circleY + circleRadise){
          circleY--;
      }
      repaint();
    }
    public static void main(String[] args){
        new ballgame();
    }
}