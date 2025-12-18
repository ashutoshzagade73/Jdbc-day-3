package mavenstudentcontrol;

import java.util.Scanner;

import mavenentities.*;
import mavenstudentservice.*;

//import mavenstudentdao.Studentdao;
//import mavenstudentservice.Studentservice;

public class Studentcontrol {

	public void insertData(Student s) throws Exception {
		Studentservice ss = new Studentservice();
		ss.insertData(s);
	}

	public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter ur ID here..!");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter ur Name here..!");
		String name = sc.nextLine();

		System.out.println("Enter ur City here..!");
		String city = sc.nextLine();

		Student s = new Student(id, name, city);
		Studentcontrol ss = new Studentcontrol();
		ss.insertData(s);

	}

}

