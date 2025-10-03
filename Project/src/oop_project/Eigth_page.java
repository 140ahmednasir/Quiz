package oop_project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class Eigth_page extends Seventh_page {

	private JPanel contentPane;
	private JTable table;
	private JTextField editname;
	private JTextField editno;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Eigth_page() {
		setBackground(new Color(255, 255, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(20, 20, 925, 578);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("To Check the result of other people who have attempted that test click the ");
		lblNewLabel.setFont(new Font("Tahoma", Font.ITALIC, 20));
		lblNewLabel.setBounds(32, 22, 679, 30);
		contentPane.add(lblNewLabel);
		
		JLabel lblShow = new JLabel("Show");
		lblShow.setForeground(new Color(0, 255, 0));
		lblShow.setFont(new Font("Tahoma", Font.ITALIC, 21));
		lblShow.setBounds(723, 22, 56, 30);
		contentPane.add(lblShow);
		
		JLabel lblButton = new JLabel("button");
		lblButton.setForeground(new Color(0, 0, 0));
		lblButton.setFont(new Font("Tahoma", Font.ITALIC, 20));
		lblButton.setBounds(802, 22, 65, 30);
		contentPane.add(lblButton);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(32, 128, 867, 307);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Name", "Contact no.", "Marks"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, true, true
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		
		JButton btnNewButton = new JButton("Show");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel tb=(DefaultTableModel)table.getModel();
				try {
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","abcd12345");
					Statement st=con.createStatement();
					ResultSet rs=st.executeQuery("select * from user1");
					while(rs.next()) {
						String name=rs.getString("name");
						String contactn=rs.getString("contact");
						int number=rs.getInt("marks");
						tb.addRow(new Object[] {name,contactn,number});
						
					}
					st.close();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				
			}
		});
		btnNewButton.setBackground(new Color(0, 255, 0));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBounds(151, 94, 89, 23);
		contentPane.add(btnNewButton);
		
		JButton btnEdit = new JButton("Edit");
		btnEdit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel model=(DefaultTableModel)table.getModel();
				int row=table.getSelectedRow();
				String name=(String)model.getValueAt(row, 0);
				String contact=(model.getValueAt(row, 1).toString());
				editname.setText(name);
				editno.setText(contact);
					
			}
		});
		btnEdit.setForeground(Color.WHITE);
		btnEdit.setBackground(new Color(0, 0, 255));
		btnEdit.setBounds(542, 94, 89, 23);
		contentPane.add(btnEdit);
		
		JLabel lblClickThe = new JLabel("Click the ");
		lblClickThe.setFont(new Font("Tahoma", Font.ITALIC, 20));
		lblClickThe.setBounds(32, 53, 89, 30);
		contentPane.add(lblClickThe);
		
		JLabel lblEdit = new JLabel("Edit");
		lblEdit.setForeground(new Color(0, 0, 255));
		lblEdit.setFont(new Font("Tahoma", Font.ITALIC, 21));
		lblEdit.setBounds(126, 53, 56, 30);
		contentPane.add(lblEdit);
		
		JLabel lblButtonToUpdate = new JLabel("button to update your Contact Number.");
		lblButtonToUpdate.setFont(new Font("Tahoma", Font.ITALIC, 20));
		lblButtonToUpdate.setBounds(176, 53, 679, 30);
		contentPane.add(lblButtonToUpdate);
		
		editname = new JTextField();
		editname.setBounds(32, 466, 230, 36);
		contentPane.add(editname);
		editname.setColumns(10);
		
		editno = new JTextField();
		editno.setColumns(10);
		editno.setBounds(429, 466, 230, 36);
		contentPane.add(editno);
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					Connection 	con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","abcd12345");
					
					PreparedStatement ps=con.prepareStatement("update user1 set contact = ?  where name = ?");
					String name1=editname.getText();
					String nom=editno.getText();
					ps.setString(1, nom);
					
					ps.setString(2, name1);
					
					ps.executeUpdate();
					ps.close();
					
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				JOptionPane.showMessageDialog(null,"Data Updated Sucessfully","Updated",JOptionPane.INFORMATION_MESSAGE);
				
				
			}
		});
		btnUpdate.setForeground(Color.WHITE);
		btnUpdate.setBackground(new Color(0, 255, 0));
		btnUpdate.setBounds(752, 473, 89, 23);
		contentPane.add(btnUpdate);
		
		setVisible(true);
	}
}
