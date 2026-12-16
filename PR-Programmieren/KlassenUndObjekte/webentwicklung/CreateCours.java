package webentwicklung;

public class CreateCours {

	public static void main(String[] args) {
		// Modul WB Webentwicklung
		Course coursWB = new Course();
		coursWB.id = 1;
		coursWB.name = "Webentwicklung";
		// Starttermin
		Date date = new Date();
		date.year = 2022;
		date.month = 11;
		date.day = 10;
		coursWB.startDate = date;
		//Endtermin
		date = new Date();
		date.year = 2022;
		date.month = 11;
		date.day = 20;
		coursWB.endDate = date;
	
		
		// 1 Mitlernende
		Date bday1 = new Date();
		bday1.year = 2001;
		bday1.month = 4;
		bday1.day = 15;

		Student student1 = new Student();
		student1.id = 101;
		student1.firstname = "Anna";
		student1.lastname = "Müller";
		student1.birthday = bday1;
		coursWB.students[0] = student1;

		//2 Mitlernende
		Date bday2 = new Date();
		bday2.year = 1999;
		bday2.month = 9;
		bday2.day = 28;

		Student student2 = new Student();
		student2.id = 102;
		student2.firstname = "Tim";
		student2.lastname = "Weber";
		student2.birthday = bday2;
		coursWB.students[1] = student2;
	
		System.out.println(coursWB);
		
	}
}
