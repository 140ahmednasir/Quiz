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

public class Sixth_page extends Fifth_page {
	

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public Sixth_page() {
		setBackground(new Color(255, 255, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 911, 619);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("8.");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
		lblNewLabel_1.setBounds(10, 11, 30, 29);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Complete the alphabetic sequence by choosing the correct ");
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_1_1_1.setBounds(35, -12, 882, 69);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("option . A,Z,B,Y,C,X,D,__");
		lblNewLabel_1_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_1_1_1_1.setBounds(35, 28, 872, 69);
		contentPane.add(lblNewLabel_1_1_1_1_1);
		
		JRadioButton opt81 = new JRadioButton("E");
		opt81.setBackground(new Color(255, 255, 255));
		opt81.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt81.setBounds(35, 90, 210, 23);
		contentPane.add(opt81);
		
		JRadioButton opt82 = new JRadioButton("F");
		opt82.setBackground(new Color(255, 255, 255));
		opt82.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt82.setBounds(35, 116, 210, 23);
		contentPane.add(opt82);
		
		JRadioButton opt83 = new JRadioButton("W");
		opt83.setBackground(new Color(255, 255, 255));
		opt83.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				counter++;
				
			}
		});
		opt83.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt83.setBounds(35, 142, 210, 23);
		contentPane.add(opt83);
		
		JRadioButton opt84 = new JRadioButton("V");
		opt84.setBackground(new Color(255, 255, 255));
		opt84.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt84.setBounds(35, 168, 210, 23);
		contentPane.add(opt84);
		
		//Question8
		ButtonGroup grp8=new ButtonGroup();
		grp8.add(opt81);
		grp8.add(opt82);
		grp8.add(opt83);
		grp8.add(opt84);
		
		JLabel lblNewLabel_1_1 = new JLabel("9.");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
		lblNewLabel_1_1.setBounds(10, 201, 30, 29);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1_1_2 = new JLabel("Which alphabet falls exactly between E & M ?");
		lblNewLabel_1_1_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1_1_1_1_2.setBounds(35, 176, 882, 69);
		contentPane.add(lblNewLabel_1_1_1_1_2);
		
		JRadioButton opt91 = new JRadioButton("I");
		opt91.setBackground(new Color(255, 255, 255));
		opt91.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				counter++;
				
			}
		});
		opt91.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt91.setBounds(35, 237, 210, 23);
		contentPane.add(opt91);
		
		JRadioButton opt92 = new JRadioButton("J");
		opt92.setBackground(new Color(255, 255, 255));
		opt92.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt92.setBounds(35, 263, 210, 23);
		contentPane.add(opt92);
		
		JRadioButton opt93 = new JRadioButton("K");
		opt93.setBackground(new Color(255, 255, 255));
		opt93.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt93.setBounds(35, 289, 210, 23);
		contentPane.add(opt93);
		
		JRadioButton opt94 = new JRadioButton("F");
		opt94.setBackground(new Color(255, 255, 255));
		opt94.setFont(new Font("Tahoma", Font.PLAIN, 20));
		opt94.setBounds(35, 315, 210, 23);
		contentPane.add(opt94);
		
		//Question9
				ButtonGroup grp9=new ButtonGroup();
				grp9.add(opt91);
				grp9.add(opt92);
				grp9.add(opt93);
				grp9.add(opt94);
				
				JLabel lblNewLabel_1_1_1 = new JLabel("10.");
				lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
				lblNewLabel_1_1_1.setBounds(10, 360, 30, 29);
				contentPane.add(lblNewLabel_1_1_1);
				
				JLabel lblNewLabel_1_1_1_1_2_1 = new JLabel("4,6,3,5,2,4,__?");
				lblNewLabel_1_1_1_1_2_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
				lblNewLabel_1_1_1_1_2_1.setBounds(45, 335, 882, 69);
				contentPane.add(lblNewLabel_1_1_1_1_2_1);
				
				JRadioButton opt101 = new JRadioButton("7");
				opt101.setBackground(new Color(255, 255, 255));
				opt101.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt101.setBounds(35, 396, 210, 23);
				contentPane.add(opt101);
				
				JRadioButton opt102 = new JRadioButton("1");
				opt102.setBackground(new Color(255, 255, 255));
				opt102.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						counter++;
						
						
					}
				});
				opt102.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt102.setBounds(35, 422, 210, 23);
				contentPane.add(opt102);
				
				JRadioButton opt103 = new JRadioButton("3");
				opt103.setBackground(new Color(255, 255, 255));
				opt103.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt103.setBounds(35, 448, 210, 23);
				contentPane.add(opt103);
				
				JRadioButton opt104 = new JRadioButton("9");
				opt104.setBackground(new Color(255, 255, 255));
				opt104.setFont(new Font("Tahoma", Font.PLAIN, 20));
				opt104.setBounds(35, 474, 210, 23);
				contentPane.add(opt104);
				
				//Question10
				ButtonGroup grp10=new ButtonGroup();
				grp10.add(opt101);
				grp10.add(opt102);
				grp10.add(opt103);
				grp10.add(opt104);
				
				JButton btnNext = new JButton("Next");
				btnNext.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						Seventh_page obj=new Seventh_page();
						dispose();
					}
				});
				btnNext.setForeground(Color.WHITE);
				btnNext.setBackground(Color.GREEN);
				btnNext.setBounds(792, 532, 100, 40);
				contentPane.add(btnNext);
		
		setVisible(true);
	}
}
