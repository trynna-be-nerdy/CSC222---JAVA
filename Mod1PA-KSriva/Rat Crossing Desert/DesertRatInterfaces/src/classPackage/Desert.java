package classPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import interfacePackage.CellInterface;
import interfacePackage.DesertInterface;
import interfacePackage.HoleInterface;
import interfacePackage.RatInterface;
import interfacePackage.RatStatusInterface;

/**
 * The desert grid. Builds a CellInterface[][] of Cells and Holes, starts rats
 * at (0,0), moves a rat one cell when told to, keeps each rat's path, and
 * reports the final statistics and map. The exit is the last cell (size-1,size-1).
 */
public class Desert implements DesertInterface
{
	private static final double HOLE_CHANCE = 0.10;

	private final int size;
	private final CellInterface[][] grid;
	private final HashMap<String, int[]> locations = new HashMap<String, int[]>();
	private final HashMap<String, ArrayList<int[]>> paths = new HashMap<String, ArrayList<int[]>>();
	private ArrayList<int[]> successfulPath = null;
	private String successfulRatID = null;
	private int ratsStarted = 0;

	public Desert()
	{
		size = ControlDriver.askSize();
		grid = new CellInterface[size][size];
		Random random = new Random();
		Hole.resetHoles();
		for (int r = 0; r < size; r++)
		{
			for (int c = 0; c < size; c++)
			{
				int[] loc = { r, c };
				boolean endpoint = (r == 0 && c == 0) || (r == size - 1 && c == size - 1);
				if (!endpoint && random.nextDouble() < HOLE_CHANCE)
				{
					grid[r][c] = ObjectGenerator.createNewHoleCell(loc);
				}
				else
				{
					grid[r][c] = ObjectGenerator.createNewCell(loc);
				}
			}
		}
	}
	public RatStatusInterface startRat()
	{
		RatInterface rat = ObjectGenerator.createNewRat();
		ratsStarted++;
		String id = rat.getId();
		ArrayList<int[]> path = new ArrayList<int[]>();
		path.add(new int[] { 0, 0 });
		paths.put(id, path);
		int[] where = grid[0][0].receiveRat(rat);
		locations.put(id, where);
		RatStatusInterface status = ObjectGenerator.createNewRatStatus(id, 0);
		status.setRatState(stateAfterMove(rat, where));
		return status;
	}
	public RatStatusInterface moveRat(String pRatID)
	{
		RatStatusInterface status = ObjectGenerator.createNewRatStatus(pRatID, 0);
		int[] loc = locations.get(pRatID);
		RatInterface rat = (loc == null) ? null : grid[loc[0]][loc[1]].retrieveRat(pRatID);
		if (rat == null)
		{
			// The rat is gone (it escaped down a hole).
			locations.remove(pRatID);
			status.setRatState(1);
			return status;
		}
		int[] next = nextLocation(loc, rat.move());
		int[] where = grid[next[0]][next[1]].receiveRat(rat);
		paths.get(pRatID).add(where);
		locations.put(pRatID, where);
		status.setRatState(stateAfterMove(rat, where));
		return status;
	}
	private int[] nextLocation(int[] pLoc, String pDirection)
	{
		int dr = 0;
		int dc = 0;
		if (pDirection.startsWith("N"))
		{
			dr = -1;
		}
		else if (pDirection.startsWith("S"))
		{
			dr = 1;
		}
		if (pDirection.endsWith("W"))
		{
			dc = -1;
		}
		else if (pDirection.endsWith("E"))
		{
			dc = 1;
		}
		int r = pLoc[0] + dr;
		int c = pLoc[1] + dc;
		if (r < 0 || r >= size || c < 0 || c >= size)
		{
			// Would leave the desert: the rat stays where it is, but it still counts as a move.
			return pLoc;
		}
		return new int[] { r, c };
	}
	private int stateAfterMove(RatInterface pRat, int[] pWhere)
	{
		if (pRat.getAliveState() != 0)
		{
			locations.remove(pRat.getId());
			return 1;
		}
		if (pWhere[0] == size - 1 && pWhere[1] == size - 1)
		{
			successfulPath = paths.get(pRat.getId());
			successfulRatID = pRat.getId();
			return -1;
		}
		return 0;
	}
	public void displayStatistics()
	{
		int died = 0;
		int disappeared = 0;
		for (int r = 0; r < size; r++)
		{
			for (int c = 0; c < size; c++)
			{
				died += grid[r][c].returnTheDead().size();
				if (grid[r][c] instanceof HoleInterface)
				{
					disappeared += ((HoleInterface) grid[r][c]).countLostSouls();
				}
			}
		}
		System.out.println();
		System.out.println("Desert size: " + size + " x " + size);
		System.out.println("Rats used to find a path across the desert: " + ratsStarted);
		System.out.println("Rats that died of exhaustion: " + died);
		System.out.println("Rats that disappeared down holes: " + disappeared);
		if (successfulPath != null)
		{
			System.out.println(successfulRatID + " crossed the desert in " + (successfulPath.size() - 1) + " moves. Path:");
			for (int i = 0; i < successfulPath.size(); i++)
			{
				int[] p = successfulPath.get(i);
				System.out.print("(" + p[0] + "," + p[1] + ")");
				if (i < successfulPath.size() - 1)
				{
					System.out.print(((i + 1) % 8 == 0) ? " ->\n" : " -> ");
				}
			}
			System.out.println();
		}
	}
	public void printMap()
	{
		System.out.println();
		System.out.println("Map (C = cell, H = hole, * = on the successful path):");
		for (int r = 0; r < size; r++)
		{
			StringBuilder row = new StringBuilder();
			for (int c = 0; c < size; c++)
			{
				boolean onPath = false;
				if (successfulPath != null)
				{
					for (int[] p : successfulPath)
					{
						if (p[0] == r && p[1] == c)
						{
							onPath = true;
							break;
						}
					}
				}
				row.append(grid[r][c].getCellType()).append(onPath ? "* " : "  ");
			}
			System.out.println(row);
		}
	}
}
