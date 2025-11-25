package Temperature_conv;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Far_Cel extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Far_Cel frame = new Far_Cel();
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
	public Far_Cel() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Farehneit temperature will display here");
		lblNewLabel.setBounds(107, 161, 190, 28);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Convert");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String farenheitText = textField.getText();
				try {
					double farenheit = Double.parseDouble(farenheitText);
					double celcius = (farenheit - 32) * 5 / 9;
					lblNewLabel.setText(String.format("Temperature in Celcius: %.2f", celcius));
				} catch (NumberFormatException ex) {
					lblNewLabel.setText("Invalid input! Please enter a number.");
				}
			}
		});
		btnNewButton.setBounds(213, 110, 84, 20);
		contentPane.add(btnNewButton);
		
		textField = new JTextField();
		textField.setToolTipText("Enter temprature here");
		textField.setBounds(107, 111, 96, 18);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton_1 = new JButton("Home");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Temp_conv tempConvFrame = new Temp_conv();
				tempConvFrame.setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton_1.setBounds(159, 210, 84, 20);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Close");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_2.setBounds(300, 43, 84, 20);
		contentPane.add(btnNewButton_2);

	}
}
