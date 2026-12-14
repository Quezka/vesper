# Changelog

## [0.8.0] - 2026-12-14

- **Easier to read:** bigger text in Settings and on the clock, with readable hints, a larger battery line and date, and bigger app names and times on notification cards.
- Settings and Close on the clock, and every settings row, are bigger targets.
- The Permissions card says when every permission is already on, instead of looking empty.
- The Quire switch is off while Quire isn't installed, and says why.

## [0.7.0] - 2026-11-30

- **The clock opens on a locked phone.** Plugging in with the screen off or locked now lights the screen and brings the clock up over the lock screen.
- On Xiaomi phones a new row in Access points to the two extra permissions Xiaomi needs ("Show on Lock screen" and "Open new windows while running in the background").

## [0.6.1] - 2026-11-15

- **New icon**, drawn like every other Quezka app: the same rounded square in its own plain colour with a white symbol.

## [0.6.0] - 2026-11-14

- The suite's new **Material 3 tonal** colours: a soft tonal background and darker text.

## [0.5.0] - 2026-11-09

The suite's new shared look (one design system for every app, `suite-rs/design/tokens.json`):

- **Neutral greys** instead of blue-tinted backgrounds, sidebars and borders; indigo stays as the one accent colour.
- **One type scale** shared with every app: body text 16 sp, nothing smaller than 13 px;
  titles and buttons follow the same sizes everywhere.
- The same corner radii and spacing in every app.

## [0.4.3] - 2026-11-09
- The settings are plain again: no colour wash behind them, solid cards, as the rest of the suite now does glass
  (only on the bars and menus that float over content).

## [0.4.2] - 2026-11-08
- **Brighter colours and the glass look**, as across the suite: Vesper's settings sit on a soft wash of colour, with
  see-through cards. The bedside clock itself stays plain black, for the night.

## [0.4.1] - 2026-11-04
- The same indigo and colours as the rest of the suite, computer included.

## [0.4.0] - 2026-11-04
- **Looks like the rest of the suite.** The Manrope typeface, also on the clock, Quire's colours and cards with no border.

## [0.3.1] - 2026-10-26
- **Starts after a switch-off on the charger.** If the phone was switched off, plugged in and then switched back on,
  the clock never opened, because the plug-in happened before Vesper was running. Now, when the phone has finished
  starting and a charger is connected, the clock opens straight away.

## [0.3.0] - 2026-10-20
- **Quire on the clock.** With Quire 0.33 or newer on the same phone, the clock shows the focus timer while it runs,
  what is on now or comes next (with a countdown), what starts tomorrow, and how many tasks are due. Allow it once in
  Vesper's settings (Quire section); it is read on the phone only and never includes grades.

## [0.2.0] - 2026-10-20
- The notification list scrolls (up to 30 apps instead of 5).
- Notifications show the app's launcher icon.
- App names that Android hides from other apps (such as YouTube) are read correctly; if one still cannot be read, a readable name is made from the package.

## [0.1.0] - 2026-10-20
- First release: a bedside clock that opens when the phone starts charging.
- Big thin clock, date and battery on a black screen that shifts a few pixels now and then (OLED burn-in).
- Notifications of your other apps, one card per app, long-press to hide an app.
- Night tint, 24-hour or AM/PM, optional seconds, brightness, portrait and landscape layouts.
- Opens by itself on plug-in (display-over-apps or a full-screen alert), from a quick-settings tile, or from the app.
- Over-the-air updates from the GitHub releases of Quezka/vesper.
- English, Russian and Italian.
