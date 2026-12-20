package classPackage;

import interfacePackage.CellInterface;
import interfacePackage.DesertInterface;
import interfacePackage.HoleInterface;
import interfacePackage.RatInterface;
import interfacePackage.RatStatusInterface;

/**
 * @author Larry
 *
 */
public class ObjectGenerator
{
	public static DesertInterface createNewDesert()
	{
		return new Desert();
	}
	public static CellInterface createNewCell(int[] pLocation)
	{
		return new Cell(pLocation);
	}
	public static HoleInterface createNewHoleCell(int[] pLocation)
	{
		return new Hole(pLocation);
	}
	public static RatInterface createNewRat()
	{
		return new Rat();
	}
	public static RatStatusInterface createNewRatStatus(String pID, int pState)
	{
		return new RatStatus(pID, pState);
	}
}
