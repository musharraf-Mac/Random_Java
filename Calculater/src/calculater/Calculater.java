package calculater;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculater extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private String op=null;
	private String opP=null;
	private String text_B=null;
	private double firstNumber = 0;
	private double secondNumber = 0;
	private double result = 0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculater frame = new Calculater();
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
	public Calculater() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 366, 327);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		textField = new JTextField();
		textField.setText("0");
		textField.setFont(new Font("Tahoma", Font.PLAIN, 10));
		textField.setBounds(34, 26, 259, 36);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton7 = new JButton("7");
		btnNewButton7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("7");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
					textField.setText(textField.getText() + "7");
				}
			}
		});
		btnNewButton7.setBounds(34, 90, 47, 36);
		contentPane.add(btnNewButton7);
		
		JButton btnNewButton8 = new JButton("8");
		btnNewButton8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("8");
					op=null;
					text_B=null;
					result = 0;
				}
				else {				
					textField.setText(textField.getText() + "8");
				}
			}
		});
		btnNewButton8.setBounds(102, 90, 47, 36);
		contentPane.add(btnNewButton8);
		
		JButton btnNewButton9 = new JButton("9");
		btnNewButton9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("9");
					op=null;
					text_B=null;
					result = 0;
				}
				else {				
					textField.setText(textField.getText() + "9");
				}
			}
		});
		btnNewButton9.setBounds(172, 90, 47, 36);
		contentPane.add(btnNewButton9);
		
		JButton btnNewButton4 = new JButton("4");
		btnNewButton4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("4");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
					textField.setText(textField.getText() + "4");
				}
			}
		});
		btnNewButton4.setBounds(34, 140, 47, 36);
		contentPane.add(btnNewButton4);
		
		JButton btnNewButton5 = new JButton("5");
		btnNewButton5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("5");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
					textField.setText(textField.getText() + "5");
				}
			}
		});
		btnNewButton5.setBounds(102, 140, 47, 36);
		contentPane.add(btnNewButton5);
		
		JButton btnNewButton6 = new JButton("6");
		btnNewButton6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("");
					String current= textField.getText();
					textField.setText(current + "6");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
					textField.setText(textField.getText() + "6");
				
				}
			}
		});
		btnNewButton6.setBounds(172, 140, 47, 36);
		contentPane.add(btnNewButton6);
		
		JButton btnNewButton1 = new JButton("1");
		btnNewButton1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("");
					String current= textField.getText();
					textField.setText(current + "1");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
				textField.setText(textField.getText() + "1");	
				}
                   
   	}
		});
		btnNewButton1.setBounds(34, 186, 47, 36);
		contentPane.add(btnNewButton1);
		
		JButton btnNewButton2 = new JButton("2");
		btnNewButton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("");
					String current= textField.getText();
					textField.setText(current + "2");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
				textField.setText(textField.getText() + "2");
				}
			}
		});
		btnNewButton2.setBounds(102, 186, 47, 36);
		contentPane.add(btnNewButton2);
		
		JButton btnNewButton3 = new JButton("3");
		btnNewButton3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("");
					String current= textField.getText();
					textField.setText(current + "3");
					op=null;
					text_B=null;
					result = 0;
				}
				else {
				textField.setText(textField.getText() + "3");
				}
			}
		});
		btnNewButton3.setBounds(172, 186, 47, 36);
		contentPane.add(btnNewButton3);
		
		JButton btnC = new JButton("C");
		btnC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText("0");
			}
		});
		btnC.setBounds(34, 232, 47, 36);
		contentPane.add(btnC);
		
		JButton btnNewButton_0 = new JButton("0");
		btnNewButton_0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (op!=null || text_B!=null || result!=0 || textField.getText().equals("0")) {
					textField.setText("0");
				}
				else {
					textField.setText(textField.getText() + "0");
				}
			}
		});
		btnNewButton_0.setBounds(102, 232, 47, 36);
		contentPane.add(btnNewButton_0);
		
		
		JButton btnNewButton_E = new JButton("=");
		btnNewButton_E.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (opP == null) {
					text_B = "Enter Operator";
					textField.setText(text_B);
					return;
				}
				
				secondNumber = Double.parseDouble(textField.getText());
				
				
				switch (opP) {
					case "+":
						result = firstNumber + secondNumber;
						break;
					case "-":
						result = firstNumber - secondNumber;
						break;
					case "*":
						result = firstNumber * secondNumber;
						break;
					case "/":
						if (secondNumber != 0) {
							result = firstNumber / secondNumber;
						} else {
							text_B = "Error: Division by zero";
							textField.setText(text_B);
							return;
						}
						break;						 
				}
				
				textField.setText(String.valueOf(result));
				op=null;
				opP = null;
			}
		});
		btnNewButton_E.setBounds(172, 232, 47, 36);
		contentPane.add(btnNewButton_E);
		
		JButton btnNewButton_d = new JButton("/");
		btnNewButton_d.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firstNumber = Double.parseDouble(textField.getText());
				op = "/";
				opP=op;
				textField.setText(op);
			}
		});
		btnNewButton_d.setBounds(246, 90, 47, 36);
		contentPane.add(btnNewButton_d);
		
		JButton btnNewButton_M = new JButton("*");
		btnNewButton_M.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firstNumber = Double.parseDouble(textField.getText());
				op = "*";
				opP=op;
				textField.setText(op);
			}
		});
		btnNewButton_M.setBounds(246, 140, 47, 36);
		contentPane.add(btnNewButton_M);
		
		JButton btnNewButton_S = new JButton("-");
		btnNewButton_S.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firstNumber = Double.parseDouble(textField.getText());
				op = "-";
				opP=op;
				textField.setText(op);
			}
		});
		btnNewButton_S.setBounds(246, 186, 47, 36);
		contentPane.add(btnNewButton_S);
		
		JButton btnNewButton_A = new JButton("+");
		btnNewButton_A.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { 
				firstNumber = Double.parseDouble(textField.getText());
					op = "+";
					opP=op;
					textField.setText(op);
			}
		});
		btnNewButton_A.setBounds(246, 232, 47, 36);
		contentPane.add(btnNewButton_A);
		
	}
	
}
