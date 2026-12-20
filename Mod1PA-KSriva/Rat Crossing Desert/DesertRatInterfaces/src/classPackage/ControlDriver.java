package classPackage;

import java.util.ArrayList;
import java.util.Scanner;

import interfacePackage.DesertInterface;
import interfacePackage.RatStatusInterface;

/**
 * Static driver class. Creates the desert, controls the timing of each rat
 * move, starts a new rat whenever one dies or disappears, and repeats with a
 * new desert if the user asks. Talks to the desert only through its interface.
 */
public class ControlDriver
{
	private static final Scanner input = new Scanner(System.in);

	private ControlDriver()
	{
	}
	/** Asks the user for the desert size (at least 2). */
	static int askSize()
	{
		while (true)
		{
			System.out.print("Enter the size of the desert (N for an N x N grid, 2 or more): ");
			String line = input.nextLine().trim();
			try
			{
				int n = Integer.parseInt(line);
				if (n >= 2)
				{
					return n;
				}
			}
			catch (NumberFormatException e)
			{
				// ask again
			}
			System.out.println("Please enter a whole number of 2 or more.");
		}
	}
	public static void main(String[] args)
	{
		boolean again = true;
		while (again)
		{
			DesertInterface desert = ObjectGenerator.createNewDesert();
			ArrayList<String> ratIDs = new ArrayList<String>();
			RatStatusInterface status = desert.startRat();
			ratIDs.add(status.getRatID());
			while (status.getRatState() != -1)
			{
				if (status.getRatState() == 1)
				{
					// The rat is gone: forget it and send a new rat in from the start.
					ratIDs.remove(status.getRatID());
					status = desert.startRat();
					ratIDs.add(status.getRatID());
				}
				else
				{
					status = desert.moveRat(status.getRatID());
				}
			}
			desert.displayStatistics();
			desert.printMap();
			System.out.print("\nRun again with a new desert? (y/n): ");
			again = input.nextLine().trim().toLowerCase().startsWith("y");
		}
	}
}
