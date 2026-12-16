package webentwicklung;

public class Course {
	public int id;
	public String name;
	public Date startDate;
	public Date endDate;
	public Student[] students = new Student[2];
	
	public String toString() {
		String result = "";
		for(int i = 0; i < students.length; i++) {
			result += students[i].toString() + "\n";
		}
	return result;
	}

}
