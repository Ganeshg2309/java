/*Method overloading
when class has two or more methods of the same name but different parameters passed to respective methods called. This method is called method overloading.

*/
class A{
int add(int a, int b){
return a+b;
}
float add(float a, int b){
return a+b;
}

}

class Main{
public static void main(String[] args){
A a=new A();
System.out.println("sum is:"+a.add(2,3));
System.out.println("sum is:"+a.add(5.1f,5));
}}