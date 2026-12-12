/* ONE NEW EXAMPLE FOR ACCESS MODIFIERS 

PUBLIC , PROTECTED, PRIVATE, DEFAULT

*/

class Test{
int a; //default access
public int b; //public access
private int c; //provate access

void setc(int i){
c=i;
}

int getc(){
return c;
}
}

class AccessTest{
public static void main(String[] args){
Test ob=new Test();
ob.a=10;
ob.b=20;

// ob.c=100; this will gives error

// you must access c through its methods 

ob.setc(100);

System.out.println("a,b, and c:" +ob.a + " " + ob.b+ " " +ob.getc());
}
}
