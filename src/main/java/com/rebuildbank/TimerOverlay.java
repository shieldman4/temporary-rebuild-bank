package com.rebuildbank;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.components.ComponentConstants;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

/** In-game timer. Counts down to the time limit, then flashes slowly. */
class TimerOverlay extends OverlayPanel
{
	private static final Color FLASH_COLOR = new Color(170, 20, 20, 200);
	private static final long FLASH_PERIOD_MS = 1000; // 1s on, 1s off
	private static final int WIDE = 160;

	private final RebuildBankPlugin plugin;
	private final RebuildBankConfig config;

	@Inject
	TimerOverlay(RebuildBankPlugin plugin, RebuildBankConfig config)
	{
		super(plugin);
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.TOP_LEFT);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		RebuildSession s = plugin.getSession();
		if (!config.showOverlay() || s == null)
		{
			return null;
		}

		long elapsedSecs = s.challengeTicks() * RebuildSession.TICK_MILLIS / 1000;
		long limitSecs = Math.max(0, config.timeLimitMinutes()) * 60L;
		boolean overTime = limitSecs > 0 && elapsedSecs >= limitSecs;
		boolean flashOn = overTime && !s.isComplete() && (System.currentTimeMillis() / FLASH_PERIOD_MS) % 2 == 0;

		panelComponent.setPreferredSize(new Dimension(ComponentConstants.STANDARD_WIDTH, 0));
		panelComponent.setBackgroundColor(flashOn ? FLASH_COLOR : ComponentConstants.STANDARD_BACKGROUND_COLOR);
		panelComponent.getChildren().add(TitleComponent.builder()
			.text("Rebuild Bank")
			.color(s.isComplete() ? Color.GREEN : Color.ORANGE)
			.build());

		if (s.baselinePending)
		{
			panelComponent.getChildren().add(LineComponent.builder().left("Open your bank to start").build());
			return super.render(graphics);
		}

		if (s.paused || s.resyncPending)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left(s.paused ? "Paused" : "Resumed - open your bank")
				.leftColor(Color.YELLOW)
				.build());
		}
		if (limitSecs > 0 && config.overlayTimeLeft())
		{
			String left = overTime
				? "+" + RebuildSession.formatSeconds(elapsedSecs - limitSecs)
				: RebuildSession.formatSeconds(limitSecs - elapsedSecs);
			line(overTime ? "Time's up" : "Time left", left, overTime ? Color.RED : Color.WHITE);
		}
		if (config.overlayElapsed())
		{
			line("Elapsed", RebuildSession.formatSeconds(elapsedSecs), Color.WHITE);
		}
		GoalDisplay goal = config.overlayGoal();
		if (s.hasGoal() && goal != GoalDisplay.OFF)
		{
			if (goal == GoalDisplay.BOTH)
			{
				// "12.5m / 50m (25%)" doesn't fit the standard overlay width
				panelComponent.setPreferredSize(new Dimension(WIDE, 0));
			}
			line("Goal", goalText(s, goal), s.isComplete() ? Color.GREEN : Color.WHITE);
		}
		if (config.overlayNetValue())
		{
			line("Net value", Amounts.shortFormat(plugin.getCachedNetValue()), Color.WHITE);
		}
		if (config.overlayGpHr())
		{
			line("GP/hr", Amounts.shortFormat(RebuildSession.gpPerHour(plugin.getCachedNetValue(), s.challengeTicks())), Color.WHITE);
		}
		if (config.overlayOwed() && plugin.getCachedOwedValue() > 0)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("Owed")
				.leftColor(Color.RED)
				.right("-" + Amounts.shortFormat(plugin.getCachedOwedValue()))
				.rightColor(Color.RED)
				.build());
		}
		if (config.overlayPks() && s.pkKills > 0)
		{
			line("PKs", Long.toString(s.pkKills), Color.WHITE);
			line("Avg kill", Amounts.shortFormat(s.averageKillValue()), Color.WHITE);
		}
		return super.render(graphics);
	}

	private void line(String left, String right, Color rightColor)
	{
		panelComponent.getChildren().add(LineComponent.builder()
			.left(left)
			.right(right)
			.rightColor(rightColor)
			.build());
	}

	/** "12.5m / 50m", "25%" or "12.5m / 50m (25%)"; for an item goal the numbers are item counts. */
	static String goalText(long progress, long target, boolean complete, GoalDisplay display)
	{
		long pct = target <= 0 ? 0 : Math.max(0, Math.min(100, progress * 100 / target));
		String value = Amounts.shortFormat(Math.min(progress, target)) + " / " + Amounts.shortFormat(target);
		String percent = complete ? "Done!" : pct + "%";
		switch (display)
		{
			case VALUE:
				return complete ? value + " Done!" : value;
			case BOTH:
				return value + " (" + percent + ")";
			case PERCENT:
			default:
				return percent;
		}
	}

	private String goalText(RebuildSession s, GoalDisplay display)
	{
		return goalText(plugin.getCachedGoalProgress(), s.goalTarget, s.isComplete(), display);
	}
}
