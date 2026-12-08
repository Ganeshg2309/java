//method overloading with same function names and diff type of data
class overload{
void add(int a,int b)
{
System.out.println(a+b);
}
void add(float a, float b)
{
System.out.println(a+b);
}

 	

public static void main(String[] args)
{
overload obj=new overload();
obj.add(1,3);
obj.add(3,8);
}
}

 
