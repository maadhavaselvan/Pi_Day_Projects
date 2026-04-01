import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;

public class PiCollisionSim extends JPanel {
    double m1=1;
    double m2=1000000;
    double v1=0;
    double x1=200;
    double x2=450;
    int size1=60;
    int size2=120;
    long count=0;
    int timeSteps=500000;
    double v2=-1.5/timeSteps;
    JTextField massField;
    JLabel countDisplay;
    public PiCollisionSim() {
        this.setLayout(new BorderLayout());
        JPanel controls=new JPanel();
        controls.add(new JLabel("Mass of Big Block:"));
        massField=new JTextField("1000000", 10);
        controls.add(massField);
        JButton runBtn=new JButton("Restart Simulation");
        runBtn.addActionListener(e -> resetSim());
        controls.add(runBtn);
        countDisplay=new JLabel("Collisions: 0");
        countDisplay.setFont(new Font("Monospaced", Font.BOLD, 20));
        controls.add(countDisplay);
        this.add(controls, BorderLayout.NORTH);
        Timer timer=new Timer(20, e -> {
            updatePhysics();
            repaint();
        });
        timer.start();
    }

    private void resetSim() {
        try {
            m2=Double.parseDouble(massField.getText());
        } catch (Exception e) {
            m2=1000000;
        }
        x1=200;
        x2=500;
        v1=0;
        v2=-1.5/timeSteps;
        count=0;
    }

    private void updatePhysics() {
        for (int i = 0; i <timeSteps; i++) {
            if (x1 + size1 >= x2) {
                double u1=v1;
                double u2=v2;
                v1=((m1 - m2) / (m1 + m2)) * u1 + ((2 * m2) / (m1 + m2)) * u2;
                v2=((2 * m1) / (m1 + m2)) * u1 + ((m2 - m1) / (m1 + m2)) * u2;
                count++;
            }
            if (x1 <= 0) {
                v1=-v1;
                x1=0;
                count++;
            }
            x1+=v1;
            x2+=v2;
        }
        countDisplay.setText("Collisions: " + count);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2=(Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        int groundY=350;
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(0,groundY,getWidth(),groundY);
        g2.drawLine(0,groundY-200,0,groundY);
        g2.setColor(new Color(231,76,60));
        g2.fillRect((int) x1,groundY-size1,size1,size1);
        drawArrow(g2,x1+size1/2,groundY-size1-20,v1,"v1");
        g2.setColor(new Color(41,128,185));
        g2.fillRect((int) x2,groundY-size2,size2,size2);
        drawArrow(g2,x2+size2/2,groundY-size2-20,v2,"v2");
    }

    private void drawArrow(Graphics2D g2, double x, double y, double v, String label) {
        double magnitude = v * 10000;
        if (Math.abs(magnitude) < 2) return;
        g2.setColor(Color.BLACK);
        g2.draw(new Line2D.Double(x, y, x + magnitude, y));
        int direction = magnitude > 0 ? 1 : -1;
        int headX = (int) (x+magnitude);
        g2.fillPolygon(new int[]{headX, headX - (5 * direction), headX - (5 * direction)},
                       new int[]{(int)y, (int)y - 5, (int)y + 5}, 3);
        g2.setFont(new Font("SansSerif",Font.ITALIC,12));
        g2.drawString(label,(int)x, (int)y-10);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pi Collision Physics Sim");
        frame.add(new PiCollisionSim());
        frame.setSize(1000, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
