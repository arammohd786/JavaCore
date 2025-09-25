package p1;
import javax.swing.*;
import java.awt.*;

public class GuiApp2 {
	public static void main(String[]args) {
		JFrame f = new JFrame();
		f.setTitle("FIND REVERSE");
		f.setSize(400,300);
		f.getContentPane().setBackground(Color.PINK);
		f.setLocationRelativeTo(null);
		f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		f.setLayout(null);
		JLabel l = new JLabel("Enter the Number : ");
		l.setBounds(35,20,200,40);
		l.setForeground(Color.BLACK);
		f.add(l);
		
		JTextField t = new JTextField();
		t.setBounds(155, 20, 180, 30);
		t.setForeground(Color.black);
		t.setBackground(Color.GRAY);
		f.add(t);
		JButton b = new JButton("Find Reverse");
		b.setBounds(96, 90, 110, 40);
		f.add(b);
		
		JLabel l2 = new JLabel("Reverse = ");
		l2.setBounds(35, 150, 70, 40);
		l2.setForeground(Color.BLACK);
		f.add(l2);
		
		JLabel l3 = new JLabel(".........");
		l3.setBounds(120, 150, 70, 40);
		l3.setForeground(Color.BLACK);
		f.add(l3);
				
		
		f.setVisible(true);
		
		
		
	}

}
