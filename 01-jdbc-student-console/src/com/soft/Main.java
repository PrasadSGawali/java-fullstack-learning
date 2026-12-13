package com.soft;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import com.soft.connection.MakeConnection;
import com.soft.entity.Student;
import java.util.Scanner;


public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Student st1 = new Student();
		Connection conn = MakeConnection.makeConnection();
		int choice = 0;
		do {
		
		System.out.println("   -: Welcome Student :-   ");
		System.out.println("\n1. Add \n2. Remove \n3. Search \n4. All Students \n5. Exit");
		System.out.print("\nEnter Choice Number : ");
		choice = sc.nextInt();
		sc.nextLine();
		
		
		switch(choice) {
		case 1:
			System.out.println("\nAdd Student Info :- ");
				System.out.print("\nEnter Student Name : ");
				st1.setName(sc.nextLine());
				
				System.out.print("\nEnter Gender : ");
				st1.setGender(sc.nextLine());
				
				System.out.print("\nEnter Address : ");
				st1.setAddress(sc.nextLine());
								
				String insert1 = "insert into student_one(name, gender, address) values(?,?,?);";
				try {
					PreparedStatement ps1 = conn.prepareStatement(insert1);
					ps1.setString(1, st1.getName());
					ps1.setString(2, st1.getGender());
					ps1.setString(3, st1.getAddress());
					ps1.executeUpdate();
					System.out.println("\nStudent Added Succesfully ..!!"+st1.toString());
					System.out.print("\n============================================================\n");
				}catch(SQLException e) {
					e.printStackTrace();
				}
				
		break;
		case 2:
				System.out.print("\nRemove Student :- ");
				System.out.print("\nEnter Student Id : ");
				int rId = sc.nextInt();
				sc.nextLine();
				int db_id = 0;
				boolean flag1 = false ;
				
				try {
					
					String selectAll1 = "select * from student_one";
					PreparedStatement ps1 = conn.prepareStatement(selectAll1);
					
					String sql2 = "delete from student_one where id = "+rId+";";
					PreparedStatement ps2 = conn.prepareStatement(sql2);
					
					ResultSet rs = ps1.executeQuery();
					
					while(rs.next()) {
						
						db_id = rs.getInt("id");
						
						if(rId == st1.getId()) {							
							flag1 = true;	
							st1.setId(db_id);
							st1.setName(rs.getString("name"));
							st1.setGender(rs.getString("gender"));
							st1.setAddress(rs.getString("address"));
						}
					}
					
					if(flag1) {
						System.out.println(st1.toString());
						System.out.print("Student Removed  Succesfully..!!\n");
						ps2.executeUpdate();
					}else {
						System.out.println("\n"+rId+" is not Present..");
					}
					
				}catch(SQLException e) {
					e.printStackTrace();
				}
		
		break;
		case 3 : 
				System.out.print("\nSearch Student :- ");
				System.out.print("\nEnter Student Id : ");
				int sId = sc.nextInt();
				sc.nextLine();
				String selectAll1 = "select * from student_one" ;
				boolean flag2 = false;
				int sId1 = 0;
				
				try {					
					PreparedStatement ps3 = conn.prepareStatement(selectAll1);
					
					ResultSet rs = ps3.executeQuery();
					while(rs.next()) {
						sId1 = rs.getInt("id");
						
						if(sId == sId1) {							
							flag2 = true;	
							st1.setId(sId1);							
							st1.setName(rs.getString("name"));
							st1.setGender(rs.getString("gender"));
							st1.setAddress(rs.getString("address"));
						}
					}
					
					if(flag2) {
						System.out.print(st1.toString());
					}else {
						System.out.println("\n"+sId+" is not Present.. Please Try Adding Student...!");
					}					
				}catch(SQLException e) {
					e.printStackTrace();
				}
				
		break;
		case 4:	
				System.out.print("\nAll Students :- ");
				
				try {
					selectAll1 = "select * from student_one" ;
					PreparedStatement ps4 = conn.prepareStatement(selectAll1);
					ResultSet rs4 = ps4.executeQuery();
											
					while(rs4.next()) {
						st1.setId(rs4.getInt("id"));
						st1.setName(rs4.getString("name"));
						st1.setGender(rs4.getString("gender"));
						st1.setAddress(rs4.getString("address"));
						
							System.out.println(st1.toString());						
						}
				}catch(SQLException e) {
					e.printStackTrace();
				}
						
		break;
		case 5:
				System.out.println("\nThanks For Using..\nExiting...");
				break;
		default : System.out.print("\nEnter a Valid Operation number ...!!");
		
			}
		
		}while(choice != 5);		
	}
}
