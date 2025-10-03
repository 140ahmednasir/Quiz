package oop_project;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import bilkul.Third_page;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Second_page extends JFrame {
    static String contact;
    static String name;
	private JPanel contentPane;
	private JTextField namefield;
	private JTextField contactfield;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Second_page() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 547, 335);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		getContentPane().setBackground(Color.white);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Name:");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 16));
		lblNewLabel.setBounds(125, 83, 75, 31);
		contentPane.add(lblNewLabel);
		
		namefield = new JTextField();
		namefield.setBounds(210, 85, 163, 31);
		contentPane.add(namefield);
		namefield.setColumns(10);
		
		
		
		JLabel lblContactNo = new JLabel("Contact No:");
		lblContactNo.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 16));
		lblContactNo.setBounds(85, 140, 104, 31);
		contentPane.add(lblContactNo);
		
		contactfield = new JTextField();
		contactfield.setColumns(10);
		contactfield.setBounds(210, 140, 163, 31);
		contentPane.add(contactfield);
		
		
		
		JLabel lblNewLabel_1 = new JLabel("Enter Your Name & Contact Number");
		lblNewLabel_1.setFont(new Font("Yu Gothic UI Semilight", Font.BOLD, 18));
		lblNewLabel_1.setBounds(102, 11, 369, 61);
		contentPane.add(lblNewLabel_1);
		
		JButton cancelButton = new JButton("Cancel");
		cancelButton.setForeground(Color.white);
		cancelButton.setBackground(Color.black);
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				
			}
		});
		cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		cancelButton.setBounds(42, 223, 97, 37);
		contentPane.add(cancelButton);
		
		JButton nextButton = new JButton("Next");
		nextButton.setForeground(Color.white);
		nextButton.setBackground(Color.green);
		nextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				name=namefield.getText();
				contact=contactfield.getText();
				Third_page obj=new Third_page();
				dispose();
				
			}
		});
		nextButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		nextButton.setBounds(361, 223, 97, 37);
		contentPane.add(nextButton);
		setVisible(true);
	}
}
