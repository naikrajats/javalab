 class stack
{
    int [] stck =new int[10];
    int tos=-1;
    void push(int item)
    {
        if(tos==9)
        {
            System.out.println("Stack is overfflow");
        }
        else 
        {
            stck[++tos]=item;

            
        }
        
    }
    int pop()
    {
        if(tos<0)
        {
            System.out.println("Stack is under flow");

        }
        else
            return stck[tos--];

        
        return 0;
    }
}
class lab2
{
    public static void main(String[] args) 
    {
        stack st=new stack();
        for(int i=0;i<10;i++)
        {
            st.push(i);
        }
        for(int i=0;i<10;i++)
        {
            int x=st.pop();
            System.out.println(x);
        }
    }
    
}   
