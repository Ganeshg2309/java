/* this class defines an integer stack that can hold 10 values . 
*/

class Stack{

private int [] stck=new int [10];
private int tos;

Stack(){
tos=-1;
}

void push(int item){

if(tos==9)
System.out.println("stack is full");
else
stck[++tos]=item;
}

int pop(){
if(tos<0)
{
System.out.println("stack is empty");
return 0;
}
else
	return stck[tos--];
}
}
class TestStack{
public static void main(String[] args){
Stack s1=new Stack();
Stack s2=new Stack();

for(int i=0;i<10;i++) 
s1.push(i);

for(int i=0;i<10;i++)
s2.push(i);

System.out.println("Stack in s1:");
for(int i=0;i<10;i++)
System.out.println(s1.pop());
System.out.println("stack in s2:");
for(int i=0;i<10;i++)
System.out.println(s2.pop());
}
}

