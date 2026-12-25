# Whack-a-Mole

COMPX202/Y05853 Assignment Two

guanbolin, 20243006970

## Build and run

Open the repository folder in Android Studio, sync Gradle, and run the `app` configuration on a device or emulator running Android 7.0 (API 24) or later. The project compiles with Android SDK Platform 36. The included Gradle wrapper uses Gradle 9.6.0 and works with the JDK bundled with a compatible Android Studio release.

With the Android SDK and JDK configured, run the following command in PowerShell.

```powershell
.\gradlew.bat :app:assembleDebug :app:lintDebug
```

Use `./gradlew :app:assembleDebug :app:lintDebug` on macOS or Linux.

## Play

- Select **Play Game** to start a 30-second round. One mole appears at a time in the 3 脳 3 grid. Tap it before it moves to score one point.
- After the timer ends, enter a name, select one of the six avatar colours, and select **Submit**.
- The leaderboard shows the five highest scores on the device. Earlier results rank first when scores are tied. Scores survive app restarts.
- Android Back returns from the game, the score form, or the leaderboard to the main menu.

## Java classes

`GameActivity` owns one `GameLogic` instance, which updates the time, score, and nine `Mole` objects. `PlayerActivity` creates a `Player` with the final score, and both the form and `LeaderboardActivity` use the same `Leaderboard` singleton. The singleton stores score records using Android's `SharedPreferences`.

The game artwork and avatars come from the assignment's supplied resources.
