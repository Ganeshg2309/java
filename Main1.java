/*Access control modifiers
means controlling who can access variables methods, constructors and class in java programming.
i) private
ii) default 
iii)pritected
iv)public

iv) 

*/
package pack2;
import pack1.College;
public class Main extends College{
public static void main(String[] args){

Main obj=new Main();
System.out.println(obj.branch);
obj.display();
}
}