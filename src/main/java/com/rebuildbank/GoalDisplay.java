package com.rebuildbank;

/** How the goal is shown in the timer overlay. */
public enum GoalDisplay
{
	OFF("Hidden"),
	PERCENT("Percentage"),
	VALUE("Value"),
	BOTH("Value and percentage");

	private final String label;

	GoalDisplay(String label)
	{
		this.label = label;
	}

	@Override
	public String toString()
	{
		return label;
	}
}
