package classPackage;

import interfacePackage.RatStatusInterface;

/**
 * Holds a rat's constant ID and its changeable state.
 * State: 1 lost/dead, 0 alive and waiting to move, -1 finished.
 */
public class RatStatus implements RatStatusInterface
{
	private final String ratID;
	private int ratState;

	public RatStatus(String pID, int pState)
	{
		ratID = pID;
		ratState = pState;
	}
	public String getRatID()
	{
		return ratID;
	}
	public int getRatState()
	{
		return ratState;
	}
	public void setRatState(int pRatState)
	{
		ratState = pRatState;
	}
}
