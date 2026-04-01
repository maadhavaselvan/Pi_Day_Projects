import java.awt.*;
import javax.swing.*;
import java.lang.Math;
class MyPanel extends JPanel
{
        MyPanel()
        {
                this.setPreferredSize(new Dimension(2494,1363));
        }
        Image dbImage;
        Graphics2D g3D;
        int x[]=new int[4];
        int y[]=new int[4];
        int random=0;;
        double area[]=new double[4];
        public void paint(Graphics g)
        {
                super.paint(g);
                int width=getWidth();
                int height=getHeight();
                if(dbImage == null)
                {
                        y[0]=(height/10)*9;
                        x[0]=(width-(y[0]))/2;
                        y[1]=y[0];
                        x[1]=width-x[0];
                        y[2]=y[0]-((int)(Math.sqrt(3)*((x[0]+x[1])/2)/2));
                        x[2]=(x[0]+x[1])/2;
                        dbImage=createImage(width,height);
                        g3D=(Graphics2D) dbImage.getGraphics();
                        g3D.setPaint(new Color(255, 253, 208));
                        g3D.fillRect(0,0,width,height);
                        g3D.setPaint(Color.red);
                        while(true)
                        {
                                x[3]=((int)(Math.random()*width));
                                y[3]=((int)(Math.random()*((height/10)*9)));
                                area[0]=((x[3]*(y[1]-y[2]))+(x[1]*(y[2]-y[3]))+(x[2]*(y[3]-y[1])))/2.0;
                                area[1]=((x[0]*(y[3]-y[2]))+(x[3]*(y[2]-y[0]))+(x[2]*(y[0]-y[3])))/2.0;
                                area[2]=((x[0]*(y[1]-y[3]))+(x[1]*(y[3]-y[0]))+(x[3]*(y[0]-y[1])))/2.0;
                                area[3]=((x[0]*(y[1]-y[2]))+(x[1]*(y[2]-y[0]))+(x[2]*(y[0]-y[1])))/2.0;
                                for(int i=0;i<4;i++)
                                {
                                        if(area[i]<0)
                                        {
                                                area[i]*=(-1);
                                        }
                                }
                                if(area[3]==(area[0]+area[1]+area[2]))
                                {
                                        g3D.fillRect(x[3],y[3],10,10);
                                        break;
                                }
                        }
                }
                random=((int)(Math.random()*3));
		if(random==0)
		{
			g3D.setPaint(Color.red);
		}
                else if(random==1)
                {
                        g3D.setPaint(Color.blue);
                }
                else if(random==2)
                {
                        g3D.setPaint(Color.green);
                }
                x[3]=(x[3]+x[random])/2;
                y[3]=(y[3]+y[random])/2;
                g3D.fillRect(x[3],y[3],4,4);
                Graphics2D g2D=(Graphics2D) g;
                g2D.drawImage(dbImage,0,0,this);
                g2D.setStroke(new BasicStroke(5));
                for(int i=0;i<3;i++)
                {
                	if(i==0)
                	{
                        	g3D.setPaint(Color.red);
                	}
                	else if(i==1)
                	{
                        	g3D.setPaint(Color.blue);
                	}
                	else if(i==2)
                	{
                        	g3D.setPaint(Color.green);
                	}
                        g2D.fillRect(x[i],y[i],4,4);
                }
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
class Colour_Chaos_Game{
        public static void main(String[] args)
        {
                new MyFrame();

        }
}
