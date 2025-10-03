package oop_project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Third_page extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public Third_page() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 730, 352);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("The Test consist of 10 MCQs type Questions Designed to check your IQ");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(86, 76, 528, 63);
		contentPane.add(lblNewLabel);
		
		JLabel lblYouCanGet = new JLabel("You can get your Test result Instatly as soon as you complete Test ");
		lblYouCanGet.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblYouCanGet.setBounds(86, 112, 528, 63);
		contentPane.add(lblYouCanGet);
		
		JLabel lblClickThe = new JLabel("Click the");
		lblClickThe.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblClickThe.setBounds(86, 150, 72, 63);
		contentPane.add(lblClickThe);
		
		JLabel lblStart = new JLabel("Start");
		lblStart.setForeground(new Color(0, 255, 0));
		lblStart.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblStart.setBounds(155, 152, 72, 63);
		contentPane.add(lblStart);
		
		JLabel lblButtonToGet = new JLabel("Button to get the Test started");
		lblButtonToGet.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblButtonToGet.setBounds(203, 152, 528, 63);
		contentPane.add(lblButtonToGet);
		
		JLabel lblNewLabel_1 = new JLabel("Good Luck");
		lblNewLabel_1.setForeground(new Color(0, 0, 160));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 23));
		lblNewLabel_1.setBounds(237, 203, 169, 50);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("TEST FORMAT");
		lblNewLabel_2.setForeground(new Color(255, 0, 0));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblNewLabel_2.setBounds(203, 16, 232, 64);
		contentPane.add(lblNewLabel_2);
		
		JButton btnNewButton = new JButton("Start");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Fourth_page obj=new Fourth_page();
				dispose();
			}
		});
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(0, 255, 64));
		btnNewButton.setBounds(539, 254, 98, 36);
		contentPane.add(btnNewButton);
		setVisible(true);
	}
}
