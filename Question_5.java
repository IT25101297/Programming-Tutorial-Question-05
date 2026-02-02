public class Question_5
{
    public static int add ( int a , int b )
    {
        return a + b;
    }

    public static int multiply ( int a , int b )
    {
        return a * b;
    }

    public static int square ( int a )
    {
        return a * a;
    }

    public static void main (String [] args)
    {
        int ex1 = square( add( multiply(3,4) , multiply(5,7) ) );

        int ex2 = add( square( add(4,7) ) , square( add(8,3) ) );

        System.out.println("Answer for question number one is : " + ex1);

        System.out.println("Answer for question number two is : " + ex2); 
    }
}