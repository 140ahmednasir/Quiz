package oop_project;

import java.awt.EventQueue;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JRadioButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import java.awt.Color;

public class Fourth_page extends Second_page {
	//Fourth_page obj=new Fourth_page();
	static int counter=0;

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Fourth_page() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 900, 682);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("1.");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
		lblNewLabel.setBounds(10, 33, 30, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Kick is to football as.....");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1.setBounds(39, 8, 459, 69);
		contentPane.add(lblNewLabel_1);
		
		JRadioButton opt11 = new JRadioButton("Manager is to Team");
		opt11.setBackground(new Color(255, 255, 255));
		opt11.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt11.setBounds(30, 70, 210, 23);
		contentPane.add(opt11);
		
		JRadioButton opt12 = new JRadioButton("Store is to Kitchen ");
		opt12.setBackground(new Color(255, 255, 255));
		opt12.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt12.setBounds(30, 96, 210, 23);
		contentPane.add(opt12);
		
		JRadioButton opt13 = new JRadioButton("Kill is to Bomb");
		opt13.setBackground(new Color(255, 255, 255));
		opt13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				counter++;
				
			}
		});
		opt13.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt13.setBounds(30, 122, 210, 23);
		contentPane.add(opt13);
		
		JRadioButton opt14 = new JRadioButton("Muddy is to Unclear");
		opt14.setBackground(new Color(255, 255, 255));
		opt14.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt14.setBounds(30, 148, 210, 23);
		contentPane.add(opt14);
		
		//Question1
		ButtonGroup grp1=new ButtonGroup();
		grp1.add(opt11);
		grp1.add(opt12);
		grp1.add(opt13);
		grp1.add(opt14);
		
		JLabel lblNewLabel_2 = new JLabel("2.");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
		lblNewLabel_2.setBounds(10, 208, 30, 29);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_1_1 = new JLabel("Choose the alphabet from the give options which formulate");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_1.setBounds(39, 186, 819, 69);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("the word \"ABLE\" to a new word");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_2.setBounds(39, 221, 459, 69);
		contentPane.add(lblNewLabel_1_2);
		
		JRadioButton opt21 = new JRadioButton("A");
		opt21.setBackground(new Color(255, 255, 255));
		opt21.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt21.setBounds(30, 289, 210, 23);
		contentPane.add(opt21);
		
		JRadioButton opt22 = new JRadioButton("B");
		opt22.setBackground(new Color(255, 255, 255));
		opt22.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt22.setBounds(30, 315, 210, 23);
		contentPane.add(opt22);
		
		JRadioButton opt23 = new JRadioButton("C");
		opt23.setBackground(new Color(255, 255, 255));
		opt23.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				counter++;
				
			}
		});
		opt23.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt23.setBounds(30, 341, 210, 23);
		contentPane.add(opt23);
		
		JRadioButton opt24 = new JRadioButton("Z");
		opt24.setBackground(new Color(255, 255, 255));
		opt24.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt24.setBounds(30, 367, 210, 23);
		contentPane.add(opt24);
		
		//Question2
				ButtonGroup grp2=new ButtonGroup();
				grp2.add(opt21);
				grp2.add(opt22);
				grp2.add(opt23);
				grp2.add(opt24);
				
				JLabel lblNewLabel_2_1 = new JLabel("3.");
				lblNewLabel_2_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
				lblNewLabel_2_1.setBounds(10, 419, 30, 29);
				contentPane.add(lblNewLabel_2_1);
				
				JLabel lblNewLabel_1_1_1 = new JLabel("Which number is wrong in the series\"2,6,17,54,162\"");
				lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
				lblNewLabel_1_1_1.setBounds(39, 397, 819, 69);
				contentPane.add(lblNewLabel_1_1_1);
				
				JRadioButton opt31 = new JRadioButton("162");
				opt31.setBackground(new Color(255, 255, 255));
				opt31.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt31.setBounds(30, 469, 210, 23);
				contentPane.add(opt31);
				
				JRadioButton opt32 = new JRadioButton("54");
				opt32.setBackground(new Color(255, 255, 255));
				opt32.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt32.setBounds(30, 499, 210, 23);
				contentPane.add(opt32);
				
				JRadioButton opt33 = new JRadioButton("6");
				opt33.setBackground(new Color(255, 255, 255));
				opt33.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt33.setBounds(30, 525, 210, 23);
				contentPane.add(opt33);
				
				JRadioButton opt34 = new JRadioButton("17");
				opt34.setBackground(new Color(255, 255, 255));
				opt34.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						counter++;
						
					}
				});
				opt34.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt34.setBounds(30, 551, 210, 23);
				contentPane.add(opt34);
				
				//Question3
				ButtonGroup grp3=new ButtonGroup();
				grp3.add(opt31);
				grp3.add(opt32);
				grp3.add(opt33);
				grp3.add(opt34);
				
				JButton btnNewButton = new JButton("Next");
				btnNewButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						Fifth_page obj=new Fifth_page();
						dispose();
					}
				});
				btnNewButton.setBackground(new Color(0, 255, 0));
				btnNewButton.setForeground(new Color(255, 255, 255));
				btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 17));
				btnNewButton.setBounds(759, 575, 99, 42);
				contentPane.add(btnNewButton);
				if(opt11.isSelected()) {
					opt12.setEnabled(false);
					opt13.setEnabled(false);
					opt14.setEnabled(false);
				}
				setVisible(true);
	}
}
