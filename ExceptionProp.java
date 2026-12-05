class ExceptionProp{
static int method2 (int a, int b)
{
int c = a/b;
return c;
}
static void method1()
{
int r= method2(10,0);
System.out.println(r);
}
public static void main(String args[])
{
method1();
}
}