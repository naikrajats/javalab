abstract class shape
{
    double dim1;
    double dim2;
    abstract double calculatearea();
    abstract double calculateperimeter();
}
class Circle extends shape
{
    Circle(double raduis)
    {
        this.dim1=raduis;
    }
    double calculatearea()
    {
        return Math.PI*dim1*dim1;
    }
    double calculateperimeter()
    {
        return 2*Math.PI*dim1;
    }
}
class Triangle extends shape
{
    Triangle(double dim1,double dim2)
    {
        this.dim1=dim1;
        this.dim2=dim2;

    }
    double calculatearea()
    {
        return 0.5*dim1*dim2;

    }
    double calculateperimeter()
    {
        return dim1+dim2+Math.sqrt(dim1*dim1+dim2*dim2);
    }
}

public class Main2 
{
    public static void main(String args[])
    {
        shape circle=new Circle(3.4);
        shape triangle=new Triangle(4.5,6.7);
        System.out.println("Area of circle:"+circle.calculatearea()+" Perimeter of circle:"+circle.calculateperimeter());
        System.out.println("Area of triangle:"+triangle.calculatearea()+" Perimeter of triangle:"+triangle.calculateperimeter());
}
}
    

