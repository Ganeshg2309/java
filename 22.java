/* Constructure 
constructure is a special method that runs automaticlly when we create an object.
it is used to set starting values of the objects.

Rules to create the constructures.
i) constructure name should be same as class name.
ii) no return type(not even void).
iii)Runs automatically.
iv) used to initialize objects.

ex 1) */

class Student{
String name;
int marks;
Student(){
name="Rahul";
marks=95;
System.out.println("constructur called");
}

void Display(){
System.out.println("name"+name);
System.out.println("marks"+marks);
}
}

class main{
public static void main(String[] args){
Student s1=new Student();
s1.Display();
}
}


