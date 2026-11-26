package com.rebuildbank;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Units;

@ConfigGroup(RebuildBankConfig.GROUP)
public interface RebuildBankConfig extends Config
{
	String GROUP = "rebuildbank";

	@ConfigSection(name = "Untradeables", description = "Untradeables already in your bank when you start", position = 10)
	String untradeableSection = "untradeables";

	@ConfigSection(name = "Timer overlay", description = "In-game timer", position = 20)
	String overlaySection = "overlay";

	@ConfigItem(
		keyName = "showRebuildView",
		name = "Show temporary bank",
		description = "Show your temporary bank instead of your real bank. Can also be toggled from the button in the bank.",
		position = 1
	)
	default boolean showRebuildView()
	{
		return true;
	}

	@ConfigItem(
		keyName = "buyTradeables",
		name = "Buy from hidden bank",
		description = "Lets you withdraw tradeables from your real (hidden) bank by paying for them.<br>"
			+ "Each one costs its Grand Exchange price, paid only with coins in your temporary bank - "
			+ "the coins in your real bank are never used "
			+ "(anything your coins can't cover shows as debt).<br>"
			+ "Off: you can only withdraw what's in your temporary bank.",
		position = 2
	)
	default boolean buyTradeables()
	{
		return false;
	}

	@ConfigItem(
		keyName = "limitGeBuys",
		name = "Limit GE buys",
		description = "Blocks confirming a Grand Exchange buy offer that costs more than the coins you can spend: "
			+ "coins in your inventory and temporary bank, minus any coins you owe your real bank.<br>"
			+ "If the GE takes coins from your bank, they come out of your temporary bank's coins.<br>"
			+ "Only while you're viewing your temporary bank - in the real bank view, GE offers aren't limited.",
		position = 3
	)
	default boolean limitGeBuys()
	{
		return true;
	}

	@ConfigItem(
		keyName = "valueUntradeables",
		name = "Value untradeables",
		description = "Count untradeable items in your temporary bank at their high alch value (otherwise 0 gp)",
		position = 4
	)
	default boolean valueUntradeables()
	{
		return false;
	}

	@ConfigItem(
		keyName = "carriedAreBorrowed",
		name = "Starting items are owed",
		description = "On: tradeables you're wearing or carrying when you press Start came from your real bank, "
			+ "so they show as owed (in red) until you deposit them back. Eating, spending or dropping them "
			+ "keeps them owed until you replace them.<br>"
			+ "Untradeables you start with are locked like the ones in your bank once you deposit them.<br>"
			+ "Off: everything you start with is yours and counts as progress.<br>"
			+ "Untradeables you get during the run are always yours.",
		position = 5
	)
	default boolean carriedAreBorrowed()
	{
		return true;
	}

	@ConfigItem(
		keyName = "chatMessages",
		name = "Chat messages",
		description = "Show chat messages for deposits, withdrawals and rule breaks",
		position = 6
	)
	default boolean chatMessages()
	{
		return true;
	}

	@ConfigItem(
		keyName = "notifyGoal",
		name = "Notify on goal",
		description = "Send a notification when the goal is reached",
		position = 7
	)
	default boolean notifyGoal()
	{
		return true;
	}

	// ---- untradeables ----

	@ConfigItem(
		keyName = "untradeableMode",
		name = "Unlock cost",
		description = "Untradeables already in your bank when you start:<br>"
			+ "Locked: they can't be unlocked at all.<br>"
			+ "Free: right-click them in the bank and choose Unlock, for free.<br>"
			+ "Perdu price: pay once per item what Perdu charges to repair/replace it.<br>"
			+ "Custom price: pay once per item the price in your unlock list.<br>"
			+ "Paid only with coins in your temporary bank - the coins in your real bank are never used "
			+ "and stay where they are.<br>"
			+ "Untradeables you get during the run are always yours.",
		position = 11,
		section = untradeableSection
	)
	default UntradeableMode untradeableMode()
	{
		return UntradeableMode.NOT_ALLOWED;
	}

	@ConfigItem(
		keyName = "untradeableFilter",
		name = "Unlockable items",
		description = "Which existing untradeables can be unlocked:<br>"
			+ "Perdu items: things Perdu repairs or sells back (fire/infernal cape, defenders, void, god capes...).<br>"
			+ "Combat gear: any untradeable gear with combat stats (adds skillcapes, cosmetic defenders...).<br>"
			+ "Everything: every untradeable, including quest items and clue junk (not recommended).<br>"
			+ "Only my unlock list: just the items you list below, nothing else.<br>"
			+ "Items in your unlock list are unlockable whichever preset you pick (unless Unlock cost is Locked).<br>"
			+ "Rune pouches are offered with every preset except 'Only my unlock list' (you can only own one).<br>"
			+ "Charged, degraded or combined versions of tradeable gear (tentacle, bowfa, crystal armour, degraded "
			+ "barrows, charged chainmace/Tumeken's shadow...) are never untradeables - they count as normal items.",
		position = 12,
		section = untradeableSection
	)
	default UntradeableFilter untradeableFilter()
	{
		return UntradeableFilter.COMBAT;
	}

	@ConfigItem(
		keyName = "untradeableAlwaysAllow",
		name = "My unlock list",
		description = "Untradeables that are unlockable whatever the preset (unless Unlock cost is Locked), "
			+ "one per line. Add a price to use with "
			+ "Unlock cost 'Custom price', e.g.<br>Fire cape: 1m<br>Infernal cape: 5m<br>Graceful*<br>"
			+ "A trailing * matches any ending. Items without a price cost the 'Cost for other items'.",
		position = 13,
		section = untradeableSection
	)
	default String untradeableAlwaysAllow()
	{
		return "Fire cape: 1m\nInfernal cape: 5m";
	}

	@ConfigItem(
		keyName = "untradeableNeverAllow",
		name = "Never unlockable",
		description = "Untradeables that can never be unlocked, comma separated or one per line. "
			+ "A trailing * matches any ending. Wins over everything else.",
		position = 14,
		section = untradeableSection
	)
	default String untradeableNeverAllow()
	{
		return "";
	}

	@ConfigItem(
		keyName = "defaultUntradeableCost",
		name = "Cost for other items",
		description = "Unlock cost for items without a price in your unlock list (Custom price) or that Perdu "
			+ "doesn't handle (Perdu price). Accepts 1m, 500k etc.",
		position = 15,
		section = untradeableSection
	)
	default String defaultUntradeableCost()
	{
		return "1m";
	}

	// ---- overlay ----

	@ConfigItem(
		keyName = "showOverlay",
		name = "Show overlay",
		description = "Show the timer and stats overlay in the game. Choose the lines below.",
		position = 21,
		section = overlaySection
	)
	default boolean showOverlay()
	{
		return true;
	}

	@Units(Units.MINUTES)
	@ConfigItem(
		keyName = "timeLimitMinutes",
		name = "Time limit",
		description = "Counts down from this; when it hits zero the timer flashes. 0 = no limit. Set it from the side panel.",
		hidden = true,
		position = 22,
		section = overlaySection
	)
	default int timeLimitMinutes()
	{
		return 60;
	}

	@ConfigItem(
		keyName = "overlayTimeLeft",
		name = "Time left",
		description = "Time left on your time limit (only when one is set in the side panel). "
			+ "The overlay still flashes when time runs out.",
		position = 23,
		section = overlaySection
	)
	default boolean overlayTimeLeft()
	{
		return true;
	}

	@ConfigItem(
		keyName = "overlayElapsed",
		name = "Elapsed time",
		description = "In-game time since you pressed Start",
		position = 24,
		section = overlaySection
	)
	default boolean overlayElapsed()
	{
		return true;
	}

	@ConfigItem(
		keyName = "overlayGoal",
		name = "Goal",
		description = "How to show your goal: hidden, a percentage, the value (e.g. 12.5m / 50m), or both. "
			+ "Only shown when you have a goal.",
		position = 25,
		section = overlaySection
	)
	default GoalDisplay overlayGoal()
	{
		return GoalDisplay.BOTH;
	}

	@ConfigItem(
		keyName = "overlayNetValue",
		name = "Net value",
		description = "Temporary bank value minus anything owed",
		position = 26,
		section = overlaySection
	)
	default boolean overlayNetValue()
	{
		return true;
	}

	@ConfigItem(
		keyName = "overlayGpHr",
		name = "GP/hr",
		description = "Net value per hour of in-game time",
		position = 27,
		section = overlaySection
	)
	default boolean overlayGpHr()
	{
		return true;
	}

	@ConfigItem(
		keyName = "overlayOwed",
		name = "Owed",
		description = "Value you owe your real bank (only when there is any)",
		position = 28,
		section = overlaySection
	)
	default boolean overlayOwed()
	{
		return true;
	}

	@ConfigItem(
		keyName = "overlayPks",
		name = "PK stats",
		description = "Player kills and average kill value (only after your first PK)",
		position = 29,
		section = overlaySection
	)
	default boolean overlayPks()
	{
		return true;
	}
}
