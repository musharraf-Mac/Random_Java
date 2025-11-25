package Temperature_conv;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Cel_Far extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Cel;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cel_Far frame = new Cel_Far();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Cel_Far() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		Cel = new JTextField();
		Cel.setToolTipText("Enter value");
		Cel.setBounds(74, 87, 109, 33);
		contentPane.add(Cel);
		Cel.setColumns(10);
		JLabel far = new JLabel("Tempeature in Faranheit");
		far.setBounds(95, 154, 213, 25);
		contentPane.add(far);
		
		JButton conv_btn = new JButton("Convert");
		conv_btn.setBackground(new Color(255, 85, 85));
		conv_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 
				 int CelI = Integer.parseInt(Cel.getText().trim());
				 double farI = ((9.0/5)*CelI) + 32;
				 far.setText(String.format("Temperature in farahneit: %.2f",farI));
			}
		});
		conv_btn.setBounds(207, 93, 85, 21);
		contentPane.add(conv_btn);
		
		btnNewButton = new JButton("Home");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Temp_conv tempConvFrame = new Temp_conv();
				tempConvFrame.setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton.setBounds(147, 207, 84, 20);
		contentPane.add(btnNewButton);
		
		btnNewButton_1 = new JButton("Close");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_1.setBounds(295, 39, 84, 20);
		contentPane.add(btnNewButton_1);
		
		

	}

}
