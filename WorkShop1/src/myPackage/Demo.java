package myPackage;

class Person {
      private String name;
      private String email;
      private int phone;
      
      Person(String name,String email,int phone){
    	  this.name= name;
    	  this.email = email;
    	  this.phone = phone;
      }
      
      void display() {
    	  System.out.println("Person name: " + name);
    	  System.out.println("email is: " + email);
    	  System.out.println("phone no is:  " +phone);
      }
         
      
}

 class Student extends Person{
	 int stud_id= 12516;
	 String Enrolled_Course ="java";
	 

	    Student(String name, String email, int phone) {
	        super(name, email, phone);
	    }
	 
	 void displayDetail() {
		 System.out.println("Student id: " + stud_id);
		 System.out.println("enrollemt course: " + Enrolled_Course);
	 }
 }
 
 class Demo {
	 public static void main(String[] args) {
		Student s1 = new Student("raj","scx",212);
		s1.displayDetail();
		s1.display();
	}
 }
 
