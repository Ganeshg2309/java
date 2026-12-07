//types of constructure 
//i) default construre ii) parameterised constructure


class Car
{
String color;
int speed;
Car(String c, int s)
{
color=c;
speed=s;
}

public static void main(String[] args)
{
Car c1=new Car("blue",180);
System.out.println(c1.color+"	"+c1.speed);
}
}