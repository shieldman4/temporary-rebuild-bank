# Changelog

Each released version has a Git tag (e.g. `v1.0.0`) pointing at the exact code the Plugin Hub published.
To look at or restore an old version, see "Backups and restoring" in the developer guide.

## 1.1.0 (in testing, not released yet)

### Added
- **Limit GE buys** setting (on by default). Confirming a Grand Exchange buy offer is blocked when it costs more than the coins you can spend: inventory coins + temporary bank coins (platinum tokens count as 1,000), minus coins still owed to the real bank. Sell offers are never blocked.
- If the GE takes payment from the bank (possible since the 30 Sep 2026 game update), that part of the offer is set aside until the bank is next opened. That stops two offers in a row from spending the same temp coins twice.

### Notes
- Coins the GE takes from the bank already came out of temporary bank coins first, with anything beyond that becoming owed. That hasn't changed and is now covered by a unit test.
- Needs in-game confirmation: the buy/sell flag (`GE_NEWOFFER_TYPE`, assumed 1 = sell), and whether the GE takes bank coins at Confirm or when the offer fills.

## 1.0.0 (22 Nov 2026)
- First Plugin Hub release (runelite/plugin-hub#20878).
