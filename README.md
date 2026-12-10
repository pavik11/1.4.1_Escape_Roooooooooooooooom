# AP CSA 1.4.1 – Escape Room

A graphical Java Escape Room game built using the PLTW 1.4.1 starter framework (`GameGUI` and `UserInput`). The player navigates an 8×5 grid from the starting tile to the far-right wall in the fewest steps while avoiding walls and invisible traps, collecting prizes, and maximizing their score.

---

## Team & Pair Programming Workflow

We built this project using a shared GitHub repository (`TheBattleCats642/1.4.1_Escape_Rooooooooooooooooom`), a tracked project backlog, and Driver/Navigator pair programming with individual commits from each partner's GitHub account.

### Task Ownership & Backlog Split

<img width="968" height="363" alt="image" src="https://github.com/user-attachments/assets/c5ba8cc6-183a-4c46-b5a1-d1fc10d4ffc2" />

---

## How to Run

1. Open the repository folder (`1.4.1_Escape_Rooooooooooooooooom`) in VS Code with the **Extension Pack for Java** installed.
2. Ensure the image assets (`grid.png`, `coin.png`, `player.png`) are accessible in the working directory when executing `EscapeRoom.java` (either run from inside `CSA_Problem1_EscapeRoom_Starter` or place the `.png` assets in the root directory).
3. Run `EscapeRoom.main()` and enter commands in the terminal to navigate the board.

---

## Game Controls & Scoring Rules

| Command(s) | Action | Score Impact |
| :--- | :--- | :--- |
| `right` (`r`), `left` (`l`), `up` (`u`), `down` (`d`) | Moves the player 1 grid space (60 px) | `0` if clear; `-5` if hitting a wall or going off-grid |
| `jump` (`jr`), `jumpleft` (`jl`), `jumpup` (`ju`), `jumpdown` (`jd`) | Jumps over 1 space (120 px) | `0` if clear; `-5` if blocked by a wall or off-grid |
| `pickup` (`p`) | Picks up a coin on the current tile | `+10` if a prize is present; `-10` if no prize is present |
| Trap check / `springTrap` | Detects and springs an adjacent invisible trap | `+5` if a trap is sprung; `-5` if no unsprung trap exists |
| `replay` | Prints current step count and resets player, prizes, and traps | `+10` if at the far-right column; `-10` if replayed early |
| `help` (`?`) | Displays all valid commands in the console | `0` (no score penalty) |
| `quit` (`q`) | Ends the game loop and prints final score and steps | `+10` if at the far-right column; `-10` if quitting early |
| *Any unrecognized input* | Alerts the player of an invalid command | `-5` penalty |

---

## Project Structure

* `CSA_Problem1_EscapeRoom_Starter/EscapeRoom.java` – Main game loop, command parsing, score tracking, and game-end logic.
* `CSA_Problem1_EscapeRoom_Starter/GameGUI.java` – Swing GUI board rendering, collision detection, traps, prizes, and replay mechanics.
* `CSA_Problem1_EscapeRoom_Starter/UserInput.java` – Console input helper methods.
* `grid.png`, `coin.png`, `player.png` – Board background, prize, and player sprite assets.

## Code Pictures
Pavi's Code: <img width="605" height="478" alt="image" src="https://github.com/user-attachments/assets/b69832e3-3b57-4248-ab47-a8030642e8b9" />
Pavi's Output: <img width="1189" height="786" alt="image" src="https://github.com/user-attachments/assets/3eaa91ac-4cf3-4966-b8a4-032422224fc5" />



