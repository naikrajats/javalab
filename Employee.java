public class Employee
{
    int id;
    String name;
    double salary;
    Employee(int id,String name,double salary)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void raisesalary(double percent)
    {
        salary=salary+(salary*percent/100);
    }
    void printdeatials()
    {
        System.out.println("Employee id"+id);
        System.out.println("employee name"+name);
        System.out.println("employee salary"+salary);

    }
    public static void main(String[] args)
    {
        Employee e1=new Employee(102,"Rajat",20000.00);
        System.out.println("Employee details before Salary raise:");
        e1.printdeatials();
        e1.raisesalary(25);
        System.out.println("Employee details after Salary raise:");
        e1.printdeatials();
    }
}
    

