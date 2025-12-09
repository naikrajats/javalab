class Shape 
{
    public void draw()
    {
        System.out.println("Drawing Shape");

    }
    public void erase()
    {
        System.out.println("Erasing Shape");

    }

}
class Circle extends Shape
{
    public void draw()
    {
        System.out.println("Drawing circle");

    }
    public void erase()
    {
        System.out.println("Erasing circle");
    }
}
class Triangle extends Shape
{
    public void draw()
    {
        System.out.println("Drawing triangle");
   }
   public void erase()
   {
       System.out.println("Erasing triangle");
   }
}
class Square extends Shape
{
    public void draw()
    {
        System.out.println("Drawing square");
    }
    @Override
    public void erase()
    {
        System.out.println("Erasing square");
    }
}
class main
{
    public static void main(String[] args)
    {
        Shape shape= new Shape();
        Circle circle=new Circle();
        Triangle triangle=new Triangle();   
        Square square=new Square();
        Shape [] shapes={shape,circle,triangle,square};
        for(Shape s:shapes)
        {
            s.draw();
            s.erase();
        }
    }
}
    

