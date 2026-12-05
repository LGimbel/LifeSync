# Android Application Paper: LifeSync

## Title of Application
**LifeSync** (Magic: The Gathering Life & Commander Damage Counter)

## Purpose of Application
LifeSync is designed to solve common ergonomic pain points in tabletop Magic: The Gathering games, particularly in Commander (EDH) format. Beyond tracking standard life totals for 2 to 4 players, it uniquely tracks incoming commander damage from each opponent's commander per player, automatically reducing life totals and warning players when lethal commander damage (21+) or 0 life is reached. It also includes built-in tabletop utilities such as coin flipping and D6/D20 dice rolling.

## Audience of Application
Fans and players of **Magic: The Gathering**, especially Commander/EDH format players who require tracking multiple opponent commander damage counters simultaneously alongside life totals.

## Operating System
Android (Targeting Android 13+ / API 33+, fully edge-to-edge compliant).

## Genre of Application
Utilities / Tabletop Board Game Companion.

## Cost of Application (once published)
Free (Ad-free / Open-source utility app).

---

## Design Elements

### Elements to be Included
- Starting life selection (20 vs 40).
- Player count configuration (2-4 players).
- Distinct player color coding (Crimson, Blue, Green, Amber card backgrounds).
- Large, high-contrast life totals and quick-adjustment buttons (`-5`, `-1`, `+1`, `+5`).
- Commander damage tracking modal dialog per player.
- Player renaming with auto-text highlighting.
- Concession toggle ("Concede" / "Un-concede").
- Tabletop utilities (Coin flip, D6 & D20 dice roller).

### Android Components
- `AppCompatActivity` (`MainActivity`) managing dynamic view inflation and state.
- `MaterialToolbar` and Material3 UI components (`MaterialButton`, `CardView`, `MaterialAlertDialogBuilder`, `EditText`).
- Dynamic programmatic layout inflation for 2, 3, or 4 player quadrants/cards.

### Storyboards of Every Screen to be Built
1. **Life Selection Screen:** Minimalist dark fantasy landing view with prominent 20 and 40 starting life selection buttons.
2. **Player Count Screen:** Selection view allowing the user to choose 2, 3, or 4 players with a back navigation button.
3. **Game Board Screen:** Responsive grid/stack of player cards with high-contrast color tinting, life counters, quick +/- buttons, commander damage triggers, concede buttons, and top header action buttons (Utilities, Reset, New Game).
4. **Dialog Overlays:**
   - *Commander Damage Dialog:* Lists opposing commanders with +/- adjustments.
   - *Rename Dialog:* EditText prompt with pre-filled player name and auto-text selection.
   - *MTG Utilities Dialog:* Coin flip and D6/D20 dice roller.

### Color Choices and UI Elements
- **Background:** Deep dark charcoal (`#121212`) for comfortable low-light tabletop gaming.
- **Surface & Cards:** Dark card surfaces (`#1E1E1E`) with distinct player color background tints (`#361E1E`, `#1E2C36`, `#1E3622`, `#362B1E`).
- **Accents:** Brighter gold (`#F0C040`) for primary highlights, borders, and mana aesthetics.
- **Buttons:** High-contrast surface variants (`#3C3C3C`) with bold white text and gold primary stroke outlines.

### View Selection
- Standard Android XML View hierarchy utilizing `ConstraintLayout`, `LinearLayout`, `CardView`, and programmatically inflated layout rows for dynamic player counts and commander damage trackers.

### Layout Selection
- Responsive vertical/grid layouts adapting smoothly across phone and tablet screens.

### Menu Items
- Dedicated buttons for **🎲 Utilities**, **Reset**, and **New Game Setup**.

---

## State Transition & Architecture
For a detailed breakdown of screen navigation, user interactions, and state transitions, see [lifesync_state_machine.md](lifesync_state_machine.md).

---

## Items Working Now

### Features Currently Working in the Prototype
- **Setup Flow:** Complete 20/40 starting life selection and 2-4 player count configuration.
- **Dynamic Game Board:** Fully working 2, 3, and 4 player responsive boards with distinct player color themes.
- **Life Tracking:** Quick adjust buttons (`-5`, `-1`, `+1`, `+5`) with automatic defeat and skull indicators (`💀`).
- **Commander Damage Tracking:** Per-opponent commander damage counters that automatically deduct normal life and warn of fatal damage (21+).
- **Player Renaming:** Tap-to-rename with auto-highlighting EditText for fast setup.
- **Concession Toggle:** Concede button toggling to "Un-concede" to easily correct mistakes.
- **Tabletop Utilities:** Built-in coin flip and D6/D20 dice roller dialog.

### Features to be Finished Later
- currently not much as I have been playing Magic with this application for several weeks and fixing any pain points to get where I have now.

### Features in the Next Release
- Battery saver / screen dimming mode for long game sessions.
- Game history and match duration timer.
- Poison and energy counter tracking.

---

## Maintenance

### Maintenance Schedule
- This application is primarily for my own use, although I would most likely end up publishing it with a permissive open source license so if you desire features that are not currently in the design feel free to fork it and add them yourself.

### Other Operating Systems
- nope
