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

public class Fifth_page extends Fourth_page {
  
 
	private JPanel contentPane;
	

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Fifth_page() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 10, 900, 729);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("4.");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
		lblNewLabel.setBounds(10, 24, 30, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1_1 = new JLabel("Find the odd-one-out from the items given below:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_1.setBounds(36, -1, 819, 69);
		contentPane.add(lblNewLabel_1_1);
		
		JRadioButton opt41 = new JRadioButton("Circle");
		opt41.setBackground(new Color(255, 255, 255));
		opt41.addActionListener(new ActionListener() {
			

			public void actionPerformed(ActionEvent e) {
		    counter++;
				
			}
		});
		opt41.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt41.setBounds(36, 60, 210, 23);
		contentPane.add(opt41);
		
		JRadioButton opt42 = new JRadioButton("Square");
		opt42.setBackground(new Color(255, 255, 255));
		opt42.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt42.setBounds(36, 86, 210, 23);
		contentPane.add(opt42);
		
		JRadioButton opt43 = new JRadioButton("Triangle");
		opt43.setBackground(new Color(255, 255, 255));
		opt43.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt43.setBounds(36, 112, 210, 23);
		contentPane.add(opt43);
		
		JRadioButton opt44 = new JRadioButton("Hexagon");
		opt44.setBackground(new Color(255, 255, 255));
		opt44.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt44.setBounds(36, 138, 210, 23);
		contentPane.add(opt44);
		
		//Question4
		ButtonGroup grp4=new ButtonGroup();
		grp4.add(opt41);
		grp4.add(opt42);
		grp4.add(opt43);
		grp4.add(opt44);
		
		JLabel lblNewLabel_1 = new JLabel("5.");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
		lblNewLabel_1.setBounds(10, 178, 30, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Complete the series 23,25,26,28,29,31,__");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_1_1.setBounds(36, 153, 819, 69);
		contentPane.add(lblNewLabel_1_1_1);
		
		JRadioButton opt51 = new JRadioButton("49");
		opt51.setBackground(new Color(255, 255, 255));
		opt51.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt51.setBounds(36, 214, 210, 23);
		contentPane.add(opt51);
		
		JRadioButton opt52 = new JRadioButton("41");
		opt52.setBackground(new Color(255, 255, 255));
		opt52.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt52.setBounds(36, 240, 210, 23);
		contentPane.add(opt52);
		
		JRadioButton opt53 = new JRadioButton("38");
		opt53.setBackground(new Color(255, 255, 255));
		opt53.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt53.setBounds(36, 266, 210, 23);
		contentPane.add(opt53);
		
		JRadioButton opt54 = new JRadioButton("32");
		opt54.setBackground(new Color(255, 255, 255));
		opt54.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			counter++;
				
				
			}
		});
		opt54.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt54.setBounds(36, 292, 210, 23);
		contentPane.add(opt54);
		
		//Question5
				ButtonGroup grp5=new ButtonGroup();
				grp5.add(opt51);
				grp5.add(opt52);
				grp5.add(opt53);
				grp5.add(opt54);
				
				JLabel lblNewLabel_1_2 = new JLabel("6.");
				lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
				lblNewLabel_1_2.setBounds(10, 323, 30, 29);
				contentPane.add(lblNewLabel_1_2);
				
				JLabel lblNewLabel_1_1_1_1 = new JLabel("A's mother is my daughter,s aunt.I have no Nephew.What is");
				lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
				lblNewLabel_1_1_1_1.setBounds(36, 298, 838, 69);
				contentPane.add(lblNewLabel_1_1_1_1);
				
				JLabel lblNewLabel_1_1_1_2 = new JLabel("relation of 'A' to me ?");
				lblNewLabel_1_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 30));
				lblNewLabel_1_1_1_2.setBounds(36, 333, 819, 69);
				contentPane.add(lblNewLabel_1_1_1_2);
				
				JRadioButton opt61 = new JRadioButton("Neice ");
				opt61.setBackground(new Color(255, 255, 255));
				opt61.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						counter++;
					
					}
				});
				opt61.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt61.setBounds(36, 395, 210, 23);
				contentPane.add(opt61);
				
				JRadioButton opt62 = new JRadioButton("Cousin");
				opt62.setBackground(new Color(255, 255, 255));
				opt62.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt62.setBounds(36, 421, 210, 23);
				contentPane.add(opt62);
				
				JRadioButton opt63 = new JRadioButton("Brother");
				opt63.setBackground(new Color(255, 255, 255));
				opt63.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt63.setBounds(36, 447, 210, 23);
				contentPane.add(opt63);
				
				JRadioButton opt64 = new JRadioButton("Sister");
				opt64.setBackground(new Color(255, 255, 255));
				opt64.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt64.setBounds(36, 473, 210, 23);
				contentPane.add(opt64);
				
				//Question6
				ButtonGroup grp6=new ButtonGroup();
				grp6.add(opt61);
				grp6.add(opt62);
				grp6.add(opt63);
				grp6.add(opt64);
				
				JLabel lblNewLabel_1_2_1 = new JLabel("7.");
				lblNewLabel_1_2_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
				lblNewLabel_1_2_1.setBounds(10, 499, 30, 29);
				contentPane.add(lblNewLabel_1_2_1);
				
				JLabel lblNewLabel_1_1_1_3 = new JLabel("If 20*2=20 and 25*4=50 then 30*8=?");
				lblNewLabel_1_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 30));
				lblNewLabel_1_1_1_3.setBounds(36, 477, 819, 69);
				contentPane.add(lblNewLabel_1_1_1_3);
				
				JRadioButton opt71 = new JRadioButton("110");
				opt71.setBackground(new Color(255, 255, 255));
				opt71.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt71.setBounds(36, 535, 210, 23);
				contentPane.add(opt71);
				
				JRadioButton opt72 = new JRadioButton("72");
				opt72.setBackground(new Color(255, 255, 255));
				opt72.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt72.setBounds(36, 553, 210, 23);
				contentPane.add(opt72);
				
				JRadioButton opt73 = new JRadioButton("24");
				opt73.setBackground(new Color(255, 255, 255));
				opt73.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt73.setBounds(36, 579, 210, 23);
				contentPane.add(opt73);
				
				JRadioButton opt74 = new JRadioButton("120");
				opt74.setBackground(new Color(255, 255, 255));
				opt74.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						counter++;
						
					}
				});
				opt74.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt74.setBounds(36, 605, 210, 23);
				contentPane.add(opt74);
				
				//Question6
				ButtonGroup grp7=new ButtonGroup();
				grp7.add(opt71);
				grp7.add(opt72);
				grp7.add(opt73);
				grp7.add(opt74);
				
				JButton btnNext = new JButton("Next");
				btnNext.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						Sixth_page obj=new Sixth_page();
						dispose();
					}
				});
				btnNext.setBackground(new Color(0, 255, 0));
				btnNext.setForeground(new Color(255, 255, 255));
				btnNext.setBounds(752, 639, 100, 40);
				contentPane.add(btnNext);
		
		setVisible(true);
	}
}
