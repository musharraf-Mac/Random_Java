package Temperature_conv;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Temp_conv extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Temp_conv frame = new Temp_conv();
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
	public Temp_conv() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton CtoF = new JButton("Celcius to farenheit");
		CtoF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Cel_Far celFarFrame = new Cel_Far();
				celFarFrame.setVisible(true);
				setVisible(false);
			}
		});
		CtoF.setBackground(new Color(255, 0, 0));
		CtoF.setBounds(124, 79, 149, 35);
		contentPane.add(CtoF);
		
		JButton FtoC = new JButton("Farenheit to celcius");
		FtoC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Far_Cel farCelFrame = new Far_Cel();
				farCelFrame.setVisible(true);
				setVisible(false);
			}
		});
		FtoC.setBackground(new Color(0, 128, 255));
		FtoC.setBounds(124, 150, 149, 35);
		contentPane.add(FtoC);
		
		JButton btnNewButton = new JButton("Close");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton.setBounds(300, 34, 84, 20);
		contentPane.add(btnNewButton);

	}

}
