public class object1{
	String name;
	int age;
	String branch;
	object1(String Name, int Age, String Branch){
		name=Name;
		age=Age;
		branch=Branch;
		System.out.println("Object is created.");
	}public static void main(String[] args){
		object1 s1=new object1("XYZ",21,"CSE");
		System.out.println("Name: "+s1.name);
		System.out.println("Age: "+s1.age);
		System.out.println("Branch: "+s1.branch);
		object1 s2=new object1("ABC",24,"ECE");
		System.out.println("Name: "+s2.name);
		System.out.println("Age: "+s2.age);
		System.out.println("Branch: "+s2.branch);
	}
}