package classPackage;

import java.util.ArrayList;

import interfacePackage.HoleInterface;
import interfacePackage.RatInterface;

/**
 * A hole in the desert. When a rat enters, the hole randomly lets the rat
 * escape (disappear), transports it to another hole, or leaves it here.
 */
public final class Hole extends Cell implements HoleInterface
{
	private static final double ESCAPE_CHANCE = 0.10;
	private static final double TRANSPORT_CHANCE = 0.80;
	private static final ArrayList<Hole> holes = new ArrayList<Hole>();

	private int lostSouls = 0;
	private final int[] holeLocation;

	public Hole(int[] pLocation)
	{
		super(pLocation, 'H');
		holeLocation = pLocation.clone();
		holes.add(this);
	}
	/** Forgets the holes of a previous desert. */
	public static void resetHoles()
	{
		holes.clear();
	}
	@Override
	public int[] receiveRat(RatInterface pRat)
	{
		double roll = random.nextDouble();
		if (roll < ESCAPE_CHANCE)
		{
			// The rat vanishes: it is not stored anywhere, so retrieveRat() will return null.
			lostSouls++;
			return holeLocation.clone();
		}
		if (roll < ESCAPE_CHANCE + TRANSPORT_CHANCE && holes.size() > 1)
		{
			Hole target;
			do
			{
				target = holes.get(random.nextInt(holes.size()));
			} while (target == this);
			return target.houseRat(pRat);
		}
		return houseRat(pRat);
	}
	public int countLostSouls()
	{
		return lostSouls;
	}
}
