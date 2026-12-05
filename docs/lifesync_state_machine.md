# LifeSync - Application Workflow & State Machine

This document outlines the state machine and screen/workflow transitions for **LifeSync**, an ergonomic Magic: The Gathering life counter.

## State Transition Diagram (Mermaid)

```mermaid
stateDiagram-v2
    [*] --> LifeSelectionScreen : App Launch

    state LifeSelectionScreen {
        [*] --> ChoosingLife
        ChoosingLife --> Starting20Life : Tap 20 Life
        ChoosingLife --> Starting40Life : Tap 40 Life
    }

    Starting20Life --> PlayerCountScreen : Proceeds
    Starting40Life --> PlayerCountScreen : Proceeds

    state PlayerCountScreen {
        [*] --> ChoosingCount
        ChoosingCount --> TwoPlayers : Tap 2 Players
        ChoosingCount --> ThreePlayers : Tap 3 Players
        ChoosingCount --> FourPlayers : Tap 4 Players
        ChoosingCount --> LifeSelectionScreen : Tap Back
    }

    TwoPlayers --> GameBoardScreen : Init Game
    ThreePlayers --> GameBoardScreen : Init Game
    FourPlayers --> GameBoardScreen : Init Game

    state GameBoardScreen {
        [*] --> ActivePlay
        ActivePlay --> AdjustingLife : Tap +/- 1 or +/- 5
        ActivePlay --> ManagingCommanderDamage : Tap Cmdr Dmg Button
        ActivePlay --> RenamingPlayer : Tap Player Name
        ActivePlay --> ConcedingPlayer : Tap Concede Button
        ActivePlay --> UtilitiesDialog : Tap 🎲 Utilities
        
        ManagingCommanderDamage --> ActivePlay : Close Dialog (Auto-reduces Life)
        RenamingPlayer --> ActivePlay : Save Name
        ConcedingPlayer --> ActivePlay : Toggle Concede / Un-concede
        UtilitiesDialog --> ActivePlay : Close Utilities
        
        ActivePlay --> ResettingGame : Tap Reset
        ResettingGame --> ActivePlay : Reset Life & Counters
    }

    GameBoardScreen --> LifeSelectionScreen : Tap New Game Setup
```

## Workflow Summary
1. **Life Selection:** Selects starting life (20 for Standard/Modern, 40 for Commander/EDH).
2. **Player Count:** Selects 2, 3, or 4 players.
3. **Game Board:** Renders distinct player cards with life totals, high-contrast buttons, commander damage tracking, renaming, concession toggles, and MTG utilities (dice roll / coin flip).
