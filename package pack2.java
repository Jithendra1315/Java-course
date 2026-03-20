package pack2;
import pack1.A;
public class D extends A{
 public void showD(){
System.out.println("Inside subclass D(same package)");
System.out.println("public ="+obj.pub);
System.out.println("protected="+obj.pro):
System.out.println("default="+obj.def);
System.out.println("private="+obj.pri);
}
public static void main(Strings[]args){
D obj=new D();
obj.showD();
}
}