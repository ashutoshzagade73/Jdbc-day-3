package mavenstudentservice;

import mavenentities.*;
import mavenstudentdao.Studentdao;
//import mavenstudentdao.Studentdao;

public class Studentservice {

	public void insertData(Student s) throws Exception {
		Studentdao sd = new Studentdao();
		sd.insertData(s);
	}

}
