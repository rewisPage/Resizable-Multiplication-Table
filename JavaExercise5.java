package prototype;

import java.util.Scanner;

public class JavaExercise5 
{

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner (System.in);
		
		// Size of the multiplication table
		System.out.print("Enter the multiplication table size: ");
		int size = scanner.nextInt();
        
		int[][] multiplicationTable = new int[size][size];
        
		// Dynamically generate the multiplication table
        for (int i = 0; i < size; i++) 
        {
            for (int j = 0; j < size; j++) 
            {
                multiplicationTable[i][j] = (i + 1) * (j + 1);
            }
        }
		
		// Display output
        System.out.println("MULTIPLICATION TABLE");
        for (int i = 0; i < multiplicationTable.length; i++)
		{
			for (int j = 0; j < multiplicationTable[i].length; j++ )
			{
				System.out.print(multiplicationTable[i][j] + "\t");
			}
			System.out.println();
		}
        scanner.close();
	}
}
