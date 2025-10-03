
package oop_project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class Seventh_page extends Sixth_page {
       
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Seventh_page() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 919, 483);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Result");
		lblNewLabel.setBounds(328, 11, 168, 61);
		lblNewLabel.setForeground(new Color(255, 0, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 48));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Total Marks:");
		lblNewLabel_1.setBounds(32, 86, 177, 39);
		lblNewLabel_1.setForeground(new Color(255, 0, 0));
		lblNewLabel_1.setBackground(new Color(255, 0, 0));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Obtained Marks:");
		lblNewLabel_1_1.setBounds(32, 148, 177, 39);
		lblNewLabel_1_1.setForeground(Color.RED);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		lblNewLabel_1_1.setBackground(Color.RED);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("10");
		lblNewLabel_1_2.setBounds(248, 86, 177, 39);
		lblNewLabel_1_2.setForeground(Color.RED);
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		lblNewLabel_1_2.setBackground(Color.RED);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Percentage:");
		lblNewLabel_1_1_1.setBounds(32, 198, 177, 39);
		lblNewLabel_1_1_1.setForeground(Color.RED);
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		lblNewLabel_1_1_1.setBackground(Color.RED);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel result = new JLabel(""+counter);
		result.setBounds(248, 148, 177, 39);
		result.setForeground(Color.RED);
		result.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		result.setBackground(Color.RED);
		contentPane.add(result);
		
		JLabel result_1 = new JLabel((counter*100)/10+"%");
		result_1.setBounds(248, 198, 177, 39);
		result_1.setForeground(Color.RED);
		result_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		result_1.setBackground(Color.RED);
		contentPane.add(result_1);
		
		JLabel comment = new JLabel("");
		comment.setForeground(Color.RED);
		comment.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		comment.setBackground(Color.RED);
		comment.setBounds(42, 252, 676, 39);
		contentPane.add(comment);
		
		if(counter<=3) {
			comment.setText("Your IQ is very Bad");
		}
		else if(counter>3&&counter<6) {
			comment.setText("Your IQ is Normal");	
		}
		else if(counter>=6&&counter<=8) {
			comment.setText("You are a Smart person");
		}
		else if(counter==9 ||counter==10) {
			comment.setText("You are very Intelligent");
		}
		else {
			
		}
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.setBounds(178, 325, 103, 32);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","abcd12345");
					PreparedStatement ps=con.prepareStatement("insert into user1 values(?,?,?)");
					ps.setString(1, name);
					ps.setString(2, contact);
					ps.setInt(3, counter);
					ps.executeUpdate();
					ps.close();
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				JOptionPane.showMessageDialog(null,"Data Submitted to DataBase","Submission",JOptionPane.INFORMATION_MESSAGE);
			}
		});
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(0, 255, 0));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		contentPane.add(btnNewButton);
		
		JButton btnNext = new JButton("Next");
		btnNext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Eigth_page obj=new Eigth_page();
				dispose();
			}
		});
		btnNext.setForeground(Color.WHITE);
		btnNext.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		btnNext.setBackground(Color.GREEN);
		btnNext.setBounds(606, 325, 103, 32);
		contentPane.add(btnNext);
		
		
		setVisible(true);
	}
}

