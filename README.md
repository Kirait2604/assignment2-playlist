# Assignment 2. Playlist

This program is the core of a music app. It has artists, songs and playlists. Songs count plays and likes. Playlists keep songs in order, and one song can be in several playlists.

![Class diagram](docs/classes.png)

## How to compile and run

javac -d out src/*.java
java -cp out Main
java -cp out LabTests

![Main output](docs/screenshots/main.png)

![Tests](docs/screenshots/test.png)

## Questions
1. You cannot change an Artist because it has final fields and no setters, so getArtist() can safely return the object itself. getSongs() returns a copy because if someone changes the original array or deletes elements, the playlist can break.

2. Because a `Song` can exist without a `Playlist`. If you remove a song from a playlist, the song object still exists. Also, the same song can be in two playlists at the same time (like `s1` in `Morning` and `Evening`).

3. In `Playlist.remove(int index)`, at first I forgot to clear the last cell with `songs[count - 1] = null` after shifting the songs left, so the old reference stayed in the array. I fixed it by setting that cell to `null` before doing `count--`. Also in `Song.likeRate()`, I first wrote `return likes / plays;`, but it always returned `0.0` because both variables are `int` (integer division). I fixed it by casting `likes` to `double`: `return (double) likes / plays;`.

## AI use
I used Claude (Anthropic). It helped me set up IntelliJ and GitHub, helped fix errors and checked some gramma mistake in this README. 