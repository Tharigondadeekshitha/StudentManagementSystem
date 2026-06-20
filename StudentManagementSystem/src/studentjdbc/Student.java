package studentjdbc;

public class Student {
        public int Id;
        public String Name;
        public String Branch;
        public int Year;
        public String Email;
        public int Cgpa;
		public Student(int id, String name, String branch, int year, String email, int cgpa) {
			super();
			Id = id;
			Name = name;
			Branch = branch;
			Year = year;
			Email = email;
			Cgpa = cgpa;
		}
		public int getId() {
			return Id;
		}
		public void setId(int id) {
			Id = id;
		}
		public String getName() {
			return Name;
		}
		public void setName(String name) {
			Name = name;
		}
		public String getBranch() {
			return Branch;
		}
		public void setBranch(String branch) {
			Branch = branch;
		}
		public int getYear() {
			return Year;
		}
		public void setYear(int year) {
			Year = year;
		}
		public String getEmail() {
			return Email;
		}
		public void setEmail(String email) {
			Email = email;
		}
		public int getCgpa() {
			return Cgpa;
		}
		public void setCgpa(int cgpa) {
			Cgpa = cgpa;
		}
		
		
}
