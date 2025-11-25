package Currency_conv;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class curr_conv extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					curr_conv frame = new curr_conv();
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
	public curr_conv() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("LKR/USD");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LKR_USD lkrusd = new LKR_USD();
				lkrusd.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setBounds(151, 40, 99, 28);
		contentPane.add(btnNewButton);
		
		JButton btnLkrToEuro = new JButton("LKR/Euro");
		btnLkrToEuro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LKR_EURO lkreuro = new LKR_EURO();
				lkreuro.setVisible(true);
				dispose();
			}
		});
		btnLkrToEuro.setBounds(151, 78, 99, 28);
		contentPane.add(btnLkrToEuro);
		
		JButton btnLkrToGbp = new JButton("LKR/GBP");
		btnLkrToGbp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LKR_GBP lkrgbp = new LKR_GBP();
				lkrgbp.setVisible(true);
				dispose();
			}
		});
		btnLkrToGbp.setBounds(151, 116, 99, 28);
		contentPane.add(btnLkrToGbp);
		
		JButton btnNewButton_2 = new JButton("LKR/QAR");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LKR_QAR lkrqar = new LKR_QAR();
				lkrqar.setVisible(true);
				dispose();
			}
		});
		btnNewButton_2.setBounds(151, 154, 99, 28);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("GBP/USD");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				USD_GBP gbpusd = new USD_GBP();
				gbpusd.setVisible(true);
				dispose();	
			}
		});
		btnNewButton_3.setBounds(151, 192, 99, 28);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_1 = new JButton("Close");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_1.setBackground(new Color(255, 91, 91));
		btnNewButton_1.setBounds(342, 24, 84, 20);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\abdmu\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-11-23 093432.png"));
		lblNewLabel.setBounds(0, 0, 447, 273);
		contentPane.add(lblNewLabel);

	}
}
