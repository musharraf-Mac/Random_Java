package Currency_conv;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class USD_GBP extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtGbp;
	private JTextField txtUsd;
	private JButton btnNewButton_1;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JButton btnNewButton_2;
	private JButton btnNewButton_3;
	private JLabel Info_L;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					USD_GBP frame = new USD_GBP();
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
	public USD_GBP() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
contentPane.setLayout(null);
		
		txtGbp = new JTextField();
		txtGbp.setHorizontalAlignment(SwingConstants.CENTER);
		txtGbp.setBackground(new Color(140, 140, 255));
		txtGbp.setBounds(24, 102, 109, 30);
		contentPane.add(txtGbp);
		txtGbp.setColumns(10);
		
		 ImageIcon icon = new ImageIcon("C:\\users\\abdmu\\OneDrive\\Pictures\\wallpaper\\QAR.jpg");

	        // Scale image to fit label size
	        Image img = icon.getImage();
	        
	        JButton btnNewButton = new JButton("Close");
	        btnNewButton.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		System.exit(0);
	        	}
	        });
	        btnNewButton.setForeground(new Color(192, 192, 192));
	        btnNewButton.setBackground(new Color(255, 0, 0));
	        btnNewButton.setBounds(346, 10, 76, 30);
	        contentPane.add(btnNewButton);
	        
	        txtUsd = new JTextField();
	        txtUsd.setToolTipText("Enter ");
	        txtUsd.setHorizontalAlignment(SwingConstants.CENTER);
	        txtUsd.setColumns(10);
	        txtUsd.setBackground(new Color(140, 140, 255));
	        txtUsd.setBounds(290, 102, 109, 30);
	        contentPane.add(txtUsd);
	        
	        btnNewButton_1 = new JButton("Convert");
	        btnNewButton_1.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		 if(txtUsd.getText().isEmpty() && txtGbp.getText().isEmpty()) {
	        			Info_L.setText("Please enter a value to convert");
	        		 }
	        		 else if (txtUsd.getText().isEmpty() == false && txtGbp.getText().isEmpty() == false) {
	        			 Info_L.setText("Please clear one field to convert");
	        		 }
	        		
	        else if (txtGbp.getText().isEmpty()) {
	        			double usd = Double.parseDouble(txtUsd.getText());
	        			double Gbp = usd / 1.31;
	        			String strGbp = String.format("%.2f", Gbp);
	        			txtGbp.setText(strGbp);
	        		} else if (txtUsd.getText().isEmpty()) {
	        			double Gbp = Double.parseDouble(txtGbp.getText());
	        			double usd = Gbp * 1.31;
	        			String strusd = String.format("%.2f", usd);
	        			txtUsd.setText(strusd);
	        		}
	        	}
	        });
	        btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 14));
	        btnNewButton_1.setForeground(new Color(255, 255, 255));
	        btnNewButton_1.setBackground(new Color(0, 0, 255));
	        btnNewButton_1.setBounds(179, 179, 96, 30);
	        contentPane.add(btnNewButton_1);
	        
	        lblNewLabel_1 = new JLabel("GBP");
	        lblNewLabel_1.setForeground(new Color(0, 0, 0));
	        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
	        lblNewLabel_1.setBounds(57, 80, 44, 20);
	        contentPane.add(lblNewLabel_1);
	        
	        lblNewLabel_2 = new JLabel("USD");
	        lblNewLabel_2.setForeground(new Color(0, 0, 0));
	        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 18));
	        lblNewLabel_2.setBounds(329, 80, 44, 20);
	        contentPane.add(lblNewLabel_2);
	        
	        btnNewButton_2 = new JButton("Clear");
	        btnNewButton_2.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		txtGbp.setText("");
	        		txtUsd.setText("");
	        	}
	        });
	        btnNewButton_2.setToolTipText("clear both field before convert another value");
	        btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 12));
	        btnNewButton_2.setBackground(new Color(0, 255, 255));
	        btnNewButton_2.setBounds(24, 234, 84, 20);
	        contentPane.add(btnNewButton_2);
	        
	        btnNewButton_3 = new JButton("Home");
	        btnNewButton_3.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		dispose();
	        		curr_conv cc = new curr_conv();
	        		cc.setVisible(true);
	        	}
	        });
	        btnNewButton_3.setForeground(new Color(0, 0, 0));
	        btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 12));
	        btnNewButton_3.setBackground(new Color(255, 0, 255));
	        btnNewButton_3.setBounds(338, 234, 84, 20);
	        contentPane.add(btnNewButton_3);
	        
	        Info_L = new JLabel("");
	        Info_L.setHorizontalAlignment(SwingConstants.CENTER);
	        Info_L.setForeground(new Color(0, 0, 0));
	        Info_L.setFont(new Font("Tahoma", Font.BOLD, 12));
	        Info_L.setBounds(110, 211, 225, 20);
	        contentPane.add(Info_L);
	        
	        JLabel lblNewLabel = new JLabel("Home");
	        lblNewLabel.setBounds(0, 0, 436, 263);
	        contentPane.add(lblNewLabel);
	        Image scaledImg = img.getScaledInstance(lblNewLabel.getWidth(), lblNewLabel.getHeight(), Image.SCALE_SMOOTH);
	        
	        lblNewLabel.setIcon(new ImageIcon(scaledImg));
	        contentPane.setVisible(true);

	}

}
