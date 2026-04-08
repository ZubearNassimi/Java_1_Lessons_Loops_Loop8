package Lessons.Loops;

/*
	Demonstrates for loop
	For loop does not have to have the body of code within its block
*/
public class Loop8
{
    public static void main (String args[ ])
    {
        int array[ ] = {1, 2, 3, 4, 5};
        int  sum = 0;

        for (int index = 0; index < array.length; sum += array[index++],System.out.println(sum));

        System.out.println("The sum =  " + sum);
    }
}

