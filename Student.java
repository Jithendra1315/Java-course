class Student
{
String name;
int age;
String course;
Student()
{
name="NOT assigned";
age=0;
course="Not selected";
}

Student(String n)
{
name=n;
age=0;
course="Not selected";
}

Student(String n,int a)
{
name=n;
age=a;
course="Not selected";
}

Student(String n,int a,String c)
{
name=n;
age=a;
course=c;
}
void display()
{
System.out.println("Name : "+name);
System.out.println("Age : "+age);
System.out.println("Course : "+course);
System.out.println();

}
public static void main(String[] args)
{
Student s1=new Student();
Student s2=new Student("king");
Student s3=new Student("Kanna",19);
Student s4=new Student("ramu",10,"java");
System.out.println("Students deatils created with default constructor");
s1.display();
System.out.println("Students deatils created with parameterised  constructor(String)");
s2.display();
System.out.println("Students deatils created with parameterised  constructor(String,int)");
s3.display();
System.out.println("Students deatils created with parameterised  constructor(String,int,string)");
s4.display();
}
}