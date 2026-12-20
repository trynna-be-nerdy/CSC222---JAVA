package classPackage;

import java.util.Random;

import interfacePackage.RatInterface;

/**
 * A rat. Has a unique ID and an exhaustion level (starts at the maximum).
 * Each wearDown() lowers it by 1 and the rat dies when it drops below 0;
 * refresh() raises it by 1, up to the maximum. move() picks a random direction.
 */
public class Rat implements RatInterface
{
	private static final int MAX_EXHAUSTION = 20;
	private static final String[] DIRECTIONS = { "N", "NW", "W", "SW", "S", "SE", "E", "NE" };
	private static final Random random = new Random();
	private static int counter = 0;

	private final String id;
	private int exhaustion = MAX_EXHAUSTION;
	private int aliveState = 0; // 0 alive, 1 dead of exhaustion

	public Rat()
	{
		counter++;
		id = "Rat" + counter;
	}
	public String move()
	{
		return DIRECTIONS[random.nextInt(DIRECTIONS.length)];
	}
	public int getAliveState()
	{
		return aliveState;
	}
	public void refresh()
	{
		if (exhaustion < MAX_EXHAUSTION)
		{
			exhaustion++;
		}
	}
	public void wearDown()
	{
		exhaustion--;
		if (exhaustion < 0)
		{
			aliveState = 1;
		}
	}
	public String getId()
	{
		return id;
	}
}
