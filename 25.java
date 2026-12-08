/*Method overloading
1) when class has two or more methods of the same name but different parameters passed to respective methods called. This method is called method overloading.
2) So this is third example here i am using different datatype variables inside methods
*/

class A{
void add(int a,double b){
System.out.println("sum is :"+(a+b));
}
void add(double a,int b){
System.out.println("sum is :"+(a+b));
}
}

class Add{
public static void main(String[] args){
A a=new A();
a.add(2,10.1);
a.add(23.33,10);
}
}
