//constructor is a special method that runs automatically when we create an object.
//it is used to ser starting values of the objects.
//constructor name should be same as class name not retrn type, runs automaticlyy.used to initialize object.

class Student{
String name;
int marks;
Student()
{
name="ganesh";
marks=95;
System.out.println("constructure called");
}

void display()
{
System.out.println("name" +name);
System.out.println("marks" +marks);
}
}
class main
{
public static void main(
String[] args){
Student s1=new Student();
s1.display();
}
}

	