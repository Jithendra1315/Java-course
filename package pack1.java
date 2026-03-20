package aus.it.class;
public class C{
public void show B1(){
A obj=new A();
System.out.println("Inside subclass B(same package)");
System.out.println("public ="+obj.pub);
System.out.println("protected="+obj.pro):
System.out.println("default="+obj.def);
System.out.println("private="+obj.pri);
}
public static void main(Strings[]args){
C obj=new C();
obj.showC();
}
}