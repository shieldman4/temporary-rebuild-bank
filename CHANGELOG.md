# Changelog

Each released version has a Git tag (e.g. `v1.0.0`) pointing at the exact code the Plugin Hub published.
To look at or restore an old version, see "Backups and restoring" in the developer guide.

## 1.1.1 (26 Nov 2026)

### Fixed
- **Clearing debt no longer costs progress.** When a withdrawal is more than the temporary bank holds (e.g. Perdu or a shop paying from the real bank), the temporary bank's part is still used first, but it's now remembered. Clearing that debt gives it back, as far as the real bank still holds it. Debt repaid by depositing works as before.

### Added
- **Move-X / Move-All to real bank** replaces "Move to real bank", so you can move part of a stack. Move-X asks how many with RuneLite's chatbox input.
- **Move-X / Move-All to temp bank** in the real bank view counts real-bank items towards the temporary bank. It isn't offered for locked untradeables.
- **Rule breaks** are now recorded: click the count in the side panel to see what each one was (in-game time, item and amount), or reset the count. Clearing an item's debt also removes its rule breaks. Rule breaks from before 1.1.1 have no details.

## 1.1.0 (26 Nov 2026)

Released as commit `955787d`. The `v1.1.0` tag is on `5115b7f`, an earlier build that never shipped (it was tagged before the GE price fix).

### Added
- **Limit GE buys** setting (on by default). Confirming a Grand Exchange buy offer is blocked when it costs more than the coins you can spend: inventory coins + temporary bank coins (platinum tokens count as 1,000), minus coins still owed to the real bank. Sell offers are never blocked.
- If the GE takes payment from the bank (possible since the 30 Sep 2026 game update), that part of the offer is set aside until the bank is next opened. That stops two offers in a row from spending the same temp coins twice.
- The GE limit only applies in the temporary bank view, like withdraw blocking. The real bank view isn't limited.
- **Only my unlock list** preset for "Unlockable items": only the items you list can be unlocked.
- **Customizable overlay**: separate on/off switches for time left, elapsed time, net value, GP/hr, owed and PK stats. The goal can be shown hidden, as a percentage, as a value, or both. The goal no longer depends on the other stats being on.
- **Pause / Resume** button. While paused, the timer stops, the real bank is shown, and nothing is blocked or tracked. On resume, the bank as it is then becomes the new starting point.
- Right-click **Clear debt** on a single owed item in the temp bank's owed section, and right-click **Move to real bank** on any temp bank item, to take a stack that wasn't obtained fairly out of the temporary bank. Both are client-only `MenuAction.RUNELITE` entries.
- **Clear debt** button, shown only when something is owed. It forgives owed items and unpaid costs after a confirmation, for debt made by mistake (e.g. Perdu or the GE taking coins from the real bank).

### Changed
- "Always allow" and "Custom costs" are merged into one **My unlock list**: one item per line, with an optional price (`Fire cape: 1m`). Listed items are unlockable whatever the preset (unless Unlock cost is Locked), and their price is used with *Custom price*. "Always allow" is renamed to "My unlock list" and "Never allow" to "Never unlockable".
- Rune pouches are no longer offered automatically with *Only my unlock list*. Add them to the list.
- The bank's view button explains that the run is paused instead of switching views while paused.
- Uses `client.getMenu().createMenuEntry` instead of the deprecated `client.createMenuEntry`.

### Migration
- Existing "Custom costs" entries are moved into My unlock list automatically. A name already in the list keeps the list's version, and a price from the old costs is never lost.
- If "Show value, GP/hr and PKs" was off, net value, GP/hr, PK stats and the goal start off too.

### Notes
- Coins the GE takes from the bank already came out of temporary bank coins first, with anything beyond that becoming owed. That hasn't changed and is now covered by a unit test.
- Buy offers are detected with `GE_NEWOFFER_TYPE == 0`, the same check core's Item Stats plugin uses for its GE buy info. Anything else is never blocked.
- The GE takes bank coins at Confirm ("Payment has been taken from your bank"). Coins beyond the temp coins are tracked as owed.
- The offer price is read with `getVarpLongValue`: since the Beyond Max Cash update it's a 64-bit varp, and `getVarpValue` throws for it.

## 1.0.0 (22 Nov 2026)
- First Plugin Hub release (runelite/plugin-hub#20878).
