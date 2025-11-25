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



public class LKR_QAR extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtQar;
	private JTextField txtLkr;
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
					LKR_QAR frame = new LKR_QAR();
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
	public LKR_QAR() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtQar = new JTextField();
		txtQar.setHorizontalAlignment(SwingConstants.CENTER);
		txtQar.setBackground(new Color(140, 140, 255));
		txtQar.setBounds(24, 102, 109, 30);
		contentPane.add(txtQar);
		txtQar.setColumns(10);
		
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
	        
	        txtLkr = new JTextField();
	        txtLkr.setToolTipText("Enter ");
	        txtLkr.setHorizontalAlignment(SwingConstants.CENTER);
	        txtLkr.setColumns(10);
	        txtLkr.setBackground(new Color(140, 140, 255));
	        txtLkr.setBounds(290, 102, 109, 30);
	        contentPane.add(txtLkr);
	        
	        btnNewButton_1 = new JButton("Convert");
	        btnNewButton_1.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		 if(txtLkr.getText().isEmpty() && txtQar.getText().isEmpty()) {
	        			Info_L.setText("Please enter a value to convert");
	        		 }
	        		 else if (txtLkr.getText().isEmpty() == false && txtQar.getText().isEmpty() == false) {
	        			 Info_L.setText("Please clear one field to convert");
	        		 }
	        		
	        else if (txtQar.getText().isEmpty()) {
	        			double lkr = Double.parseDouble(txtLkr.getText());
	        			double QAR = lkr / 84.43;
	        			String strQAR = String.format("%.2f", QAR);
	        			txtQar.setText(strQAR);
	        		} else if (txtLkr.getText().isEmpty()) {
	        			double QAR = Double.parseDouble(txtQar.getText());
	        			double lkr = QAR * 84.43;
	        			String strLkr = String.format("%.2f", lkr);
	        			txtLkr.setText(strLkr);
	        		}
	        	}
	        });
	        btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 14));
	        btnNewButton_1.setForeground(new Color(255, 255, 255));
	        btnNewButton_1.setBackground(new Color(0, 0, 255));
	        btnNewButton_1.setBounds(179, 179, 96, 30);
	        contentPane.add(btnNewButton_1);
	        
	        lblNewLabel_1 = new JLabel("QAR");
	        lblNewLabel_1.setForeground(new Color(0, 0, 0));
	        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
	        lblNewLabel_1.setBounds(57, 80, 44, 20);
	        contentPane.add(lblNewLabel_1);
	        
	        lblNewLabel_2 = new JLabel("LKR");
	        lblNewLabel_2.setForeground(new Color(0, 0, 0));
	        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 18));
	        lblNewLabel_2.setBounds(329, 80, 44, 20);
	        contentPane.add(lblNewLabel_2);
	        
	        btnNewButton_2 = new JButton("Clear");
	        btnNewButton_2.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		txtQar.setText("");
	        		txtLkr.setText("");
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
