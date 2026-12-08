/*Constructer overloading

creating more than one constructor in a same class with different paramaters.

*/

class Student{
int id;
String name;


Student(){
id=1;
name="abc";
};

Student(int a,String b){
id=a;
name=b;
}

void display(){
System.out.println("ID:"+id);
System.out.println("name:"+name);
}

public static void main(String[] args){

Student s1=new Student();
Student s2=new Student(2,"ganesh");

s1.display();
s2.display();
}
}



