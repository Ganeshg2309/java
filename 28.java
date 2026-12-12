/*Access control modifiers
means controlling who can access variables methods, constructors and class in java programming.
i) private
ii) default 
iii)pritected
iv)public

ii) defalult: if no modifier is declared means it is a default and it is only accessable within the same pacakage.

*/

package pack1;
class Student{
int age=21;
void display(){
System.out.println("age" +age);
}

public class Main {
public static void main(String[] args){
Student s1=new Student();
System.out.println("student age is:"age);
s1.display();
}
}
}
