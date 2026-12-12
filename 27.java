/*Access control modifiers
means controlling who can access variables methods, constructors and class in java programming.
i) private
ii) default 
iii)pritected
iv)public

i) private: private variables or methods can be accesed only within the same class. it can't be accesed from another class.

*/
package pack1;

class Student
{
private int age=18;
void display(){
System.out.println("age:"+age);
}
}
class main{
public static void main(String[] args)
{
Student s1=new Student();
//System.out.println(s1.age);    // we cant access age variable in main class because 
s1.display();
}
}