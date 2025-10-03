package oop_project;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Window;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Fist_page extends JFrame {
	

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Fist_page() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 700, 700);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\Ahmed\\Pictures\\boy.jpg"));
		lblNewLabel.setBounds(247, 30, 427, 620);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Text Your IQ");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1.setBounds(10, 183, 141, 53);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("By Answering");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1_1.setBounds(10, 226, 141, 53);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("10 Simple Questions");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1_2.setBounds(10, 272, 215, 53);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("& Get Instant Result");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1_3.setBounds(10, 318, 200, 53);
		contentPane.add(lblNewLabel_1_3);
		
		JButton next1btn = new JButton("NEXT");
		next1btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Second_page obj=new Second_page();
				dispose();
			}
		});
		next1btn.setBackground(new Color(0, 0, 0));
		next1btn.setForeground(new Color(255, 255, 255));
		next1btn.setFont(new Font("Tahoma", Font.BOLD, 18));
		next1btn.setBounds(28, 423, 141, 62);
		contentPane.add(next1btn);
		setVisible(true);
	}
}
