interface MyIntyerface 
{
    public void method1();
    public void method2();
}
class main5 implements MyIntyerface 
{
    public void method1() 
    {
        System.out.println("This is method 1");
    }
    public void method2() 
    {
        System.out.println("This is method 2");
    }
    public static void main(String[] args) 
    {
        MyIntyerface obj = new main5();
        obj.method1();
        obj.method2();
    }
}
    