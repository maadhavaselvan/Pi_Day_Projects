import java.awt.*;
import javax.swing.*;
class MyPanel extends JPanel
{
        MyPanel()
        {
                this.setPreferredSize(new Dimension(2494,1363));
		this.setBackground(new Color(0x345345));
        }
        Image dbImage;
        Graphics2D g3D;
        int random_number_1=0;
        int random_number_2=0;
        int x2;
        int y2;
        int r2;
        int count_circle=0;
        int count=0;
	int end=50000;
        public void paint(Graphics g)
        {
                super.paint(g);
		int width=getWidth();
		int height=getHeight();
                if(dbImage == null)
                {
                        dbImage=createImage(width,height);
                        g3D=(Graphics2D) dbImage.getGraphics();
                        g3D.setPaint(new Color(255, 253, 208));
                        g3D.fillRect(0,0,width,height);
                }
                for(long i=0;i<end;i++)
                {
                        random_number_1=((int)(Math.random()*((height/10)*10)));
                        random_number_2=((int)(Math.random()*((height/10)*10)));
                        int radius=(((height/10)*10)/2);
                        x2 = (random_number_1-radius)*(random_number_1-radius);
                        y2 = (random_number_2-radius)*(random_number_2-radius);
                        r2 = radius*radius;
                        if(x2+y2<=r2)
                        {
                                g3D.setPaint(Color.green);
                                count_circle++;
                        }
                        else
                        {
                                g3D.setPaint(Color.red);
                        }
                        g3D.fillRect(((width-((height/10)*10))/2)+random_number_1,random_number_2,4,4);
                }
		count+=end;
                Graphics2D g2D = (Graphics2D) g;
                g2D.drawImage(dbImage,0,0,this);
                g2D.setPaint(Color.blue);
                g2D.setStroke(new BasicStroke(5));
                g2D.drawOval((width-((height/10)*10))/2,0,((height/10)*10),((height/10)*10));
                g2D.drawRect((width-((height/10)*10))/2,0,((height/10)*10),((height/10)*10));
                g2D.setPaint(Color.black);
                g2D.setFont(new Font("Arial",Font.BOLD,20));
                g2D.drawString("Value of Pi: 4 x    "+(count_circle),50,140);
                g2D.drawString("                               ----------        ="+(double)(4.0*(count_circle)/count),50,160);
                g2D.drawString("                                 "+count,50,180);
                g2D.drawString("Value of actual pi: "+Math.PI,50,250);
                repaint();
        }
}
class MyFrame extends JFrame
{
        MyFrame()
        {
                MyPanel panel = new MyPanel();
                this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.add(panel);
                this.pack();
                this.setLocationRelativeTo(null);
                this.setVisible(true);
        }
}
class Monte_Carlo_Pi{
        public static void main(String[] args)
        {
                new MyFrame();

        }
}
