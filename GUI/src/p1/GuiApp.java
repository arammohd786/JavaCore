package p1;
import javax.swing.*;
import java.awt.*;

public class GuiApp {
	public static void main(String[] args) {
		JFrame f = new JFrame();
		f.setTitle("Mera pehla Frame");
		f.setSize(400,300); //W,H
//		f.getContentPane().setBackground(Color.YELLOW);
		f.getContentPane().setBackground(new Color(15, 168, 161));
		f.setLocationRelativeTo(null);
		f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		f.setLayout(null);
		
		JButton b1=new JButton("OK 1");
		b1.setBounds(50,70,80,40);//X,Y,W,H
		f.add(b1);
		JButton b2=new JButton("OK 2");
		b2.setBounds(150,70,80,40);//X,Y,W,H
		f.add(b2);
		JLabel l=new JLabel("hello INCAPP");
		l.setBounds(50,130,200,20);
		l.setForeground(Color.YELLOW);
		f.add(l);
		
		Font font=new Font(Font.MONOSPACED, Font.BOLD, 18);
		l.setFont(font);
		b1.setFont(font);
		
		JTextField t=new JTextField();
		t.setBounds(50,170,100,30);
		t.setForeground(Color.RED);
		t.setBackground(Color.GRAY);
		f.add(t);
		
		f.setVisible(true);
		
	}
}