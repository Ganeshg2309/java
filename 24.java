/*Method overloading
1) when class has two or more methods of the same name but different parameters passed to respective methods called. This method is called method overloading.
2) this is second example , see we can use same method but have to use 1more parameteres in methods,so finally compiler must recognise your methods properly and easily

*/
class A{
void add(int a, int b){
System.out.println("sum is:"+(a+b));
}
void add(int a, int b, int c){
System.out.println("sum is:"+(a+b+c));
}

}

class Main{
public static void main(String[] args){
A a=new A();
//System.out.println("sum is:"+a.add(2,3));
//System.out.println("sum is:"+a.add(5.1f,5));


a.add(1,2,3);
a.add(10,20,30);
}
}