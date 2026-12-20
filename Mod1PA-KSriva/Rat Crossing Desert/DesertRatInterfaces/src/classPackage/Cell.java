package classPackage;

import java.util.ArrayList;
import java.util.Random;

import interfacePackage.CellInterface;
import interfacePackage.RatInterface;

/**
 * A normal desert cell. Stores its location, houses a rat between moves,
 * wears the rat down or refreshes it, and keeps a graveyard of rats that
 * died of exhaustion in this cell.
 */
public class Cell implements CellInterface
{
	protected static final Random random = new Random();

	private final int[] myLocation;
	private final char cellType;
	private RatInterface rat = null;
	private final ArrayList<RatInterface> graveyard = new ArrayList<RatInterface>();

	public Cell(int[] pLocation)
	{
		this(pLocation, 'C');
	}
	protected Cell(int[] pLocation, char pCellType)
	{
		myLocation = pLocation.clone();
		cellType = pCellType;
	}
	public char getCellType()
	{
		return cellType;
	}
	public int[] receiveRat(RatInterface pRat)
	{
		return houseRat(pRat);
	}
	/** Randomly wears down or refreshes the rat, then houses it (or buries it if it died). */
	protected int[] houseRat(RatInterface pRat)
	{
		if (random.nextBoolean())
		{
			pRat.wearDown();
		}
		else
		{
			pRat.refresh();
		}
		if (pRat.getAliveState() == 0)
		{
			rat = pRat;
		}
		else
		{
			storeTheDead(pRat);
		}
		return myLocation.clone();
	}
	public RatInterface retrieveRat(String pRatId)
	{
		if (rat != null && rat.getId().equals(pRatId))
		{
			RatInterface found = rat;
			rat = null;
			return found;
		}
		return null;
	}
	public void storeTheDead(RatInterface pRat)
	{
		graveyard.add(pRat);
	}
	public ArrayList<RatInterface> returnTheDead()
	{
		return graveyard;
	}
}
