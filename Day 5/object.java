public class object{
String name;
int age;
String branch;
	public static void main(String[] args){
		object s1=new object();
		s1.name="Akshay";
		s1.age=21;
		s1.branch="CSE";
		System.out.println("Name: "+s1.name);
		System.out.println("Age: "+s1.age);
		System.out.println("Branch: "+s1.branch);
		System.out.println("---------------------------------------------");
		object s2=new object();
		s2.name="Scott";
		s2.age=23;
		s2.branch="ECE";
		System.out.println("Name: "+s2.name);
		System.out.println("Age: "+s2.age);
		System.out.println("Branch: "+s2.branch);
		System.out.println("---------------------------------------------");
		
		}
	}
}