# Rainbeat

A simple rhythm game made for those who like to relax and play games with music.

## The Problem

I have always enjoyed playing rhythm games and have wanted to make one myself, but before coming to Purdue, I didn't have the knowledge or experience in coding required to do so. 
This project serves to test my current knowledge and what I have learned in order to create a rhythm game for users to play and enjoy.

## How It Works

The current MVP allows for users to start a chart from the main menu and press four keys, corresponding to four lanes, and time their key presses with the notes once each note hits the bottom of the screen. The user will continue to press keys corresponding with the notes until the chart has finished or the application is closed. The number of hits and misses will be displayed on the left side of the screen during this stage. Once a chart is completed, a completion screen will pop up and the user will be able to see their hit and miss counts for the chart they played. After exiting this screen, the user will then be able to play again or exit the game.

Future updates will contain a song selection menu, song synchronization with charts, additional statistics, and additional features.

![System diagram](https://github.com/Korra-os/Rainbeat/blob/main/System%20Diagram.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** javax.swing, java.awt, java.util
- **External tools:** IDE: IntelliJ IDEA, Git, GitHub
- **Data storage:** .txt files (for storing charts)

## Running Rainbeat

**Requirements:** Java JDK

**Installation Using Git:**
1. Clone the repository: `git clone https://github.com/Korra-os/Rainbeat.git`
2. Navigate to the project directory: `cd Rainbeat`
3. Compile the Java files: `javac *.java`
4. Run the game: `java Main`

**Installation Without Git:**
1. Open the [Rainbeat GitHub Repository](https://github.com/Korra-os/Rainbeat/tree/main)
2. Click on the green **Code** button
3. Select **Download ZIP**
4. Extract the downloaded ZIP file
5. Open a terminal inside of the extracted folder containing the `.java` files and `sample.txt`
6. Compile the Java files: `javac *.java`
7. Run the game: `java Main`

## Controls

| Key | Action |
|---|---|
| D | Hit lane 1 (red) |
| F | Hit lane 2 (green) |
| J | Hit lane 3 (blue) |
| K | Hit lane 4 (yellow) |

## Example Input (sample.txt)

```
# Guide:
# 0 = Lane 1 | 1 = Lane 2 | 2 = Lane 3 | 3 = Lane 4
# Note Lane  | Comma      | Timing in milliseconds
# ==================================================

# 4 Notes and 4 Lanes
0, 2000
1, 2500
2, 3000
3, 3500

# Jack Testing (consecutive notes in the same lane)
0, 4500
0, 4650
1, 4800
1, 4950
2, 5100
2, 5250
3, 5400
3, 5550

# 4 Notes at once
0, 7000
1, 7000
2, 7000
3, 7000
```

## Example Output

- Four notes will appear on screen in their respective lanes once a chart is started.
- A user will be able to press D, F, J, or K to hit notes.
- The number of hits and misses will be counted during the chart.
- Once a chart is completed, a completion screen with the amount of hits and misses will be displayed.

## Roadmap

- [x] Adding customizable charts through a .txt file
- [x] Adding visible hitboxes for knowing when to hit notes
- [ ] Music synchronization with charts
- [ ] Pause, restart, and exit ability while playing a map
- [ ] Tracking statistics such as score, accuracy, keys per second, and health
- [ ] Settings menu to configure key bindings and optimizations for gameplay
- [ ] Interactive song menu for users to select from a list of songs to play a map from.

## Demo

[Click Here](https://www.youtube.com/watch?v=G7B-KH1bGlg&feature=youtu.be)

## Author

Troy Cole, [GitHub](https://github.com/Korra-os).
