import java.util.Scanner;
class Random2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of a triangle : ");
        double radius = sc.nextDouble();

        double res1 =  3.14159 * radius*radius ;
        System.out.println("Area of circle is : "+res1);
        
 
    }
}