# Assignment 2 — Playlist
   1. What the program does
   This project implements the core of a simple music application using object-oriented programming in Java. It consists of three main classes: Artist, Song, and Playlist. An Artist stores information about a musician and cannot be changed after creation. A Song belongs to one artist, keeps track of its duration, plays, and likes, and enforces the rule that likes cannot exceed plays. A Playlist manages a fixed-capacity array of songs in order, prevents duplicates, supports reordering and removing without gaps, and allows the same song object to be shared across multiple playlists.
   2. ## 2. How to compile and run

Requires **Java 17 or newer**. From the root folder of the project (`assignment2-playlist/`):


javac -d out src/*.java
java -cp out Main
java -cp out LabTests

### Main output

![Main 1](docs/Screenshots/photo_1_2026-12-21_17-48-48.jpg)
![Main 2](docs/Screenshots/photo_2_2026-12-21_17-48-48.jpg)
![Main 3](docs/Screenshots/photo_3_2026-12-21_17-48-48.jpg)

### LabTests output

![LabTests 1](docs/Screenshots/photo_4_2026-12-21_17-48-48.jpg)
![LabTests 2](docs/Screenshots/photo_5_2026-12-21_17-48-48.jpg)
![LabTests 3](docs/Screenshots/photo_6_2026-12-21_17-48-48.jpg)
![LabTests 4](docs/Screenshots/photo_7_2026-12-21_17-48-48.jpg)

![classes table](docs/Classes/classes diagram.jpeg)

   3. Why may getArtist() return the object itself, while getSongs() must return a new array?
      Artist is immutable: all of its fields are final and it has no setters, so returning the reference directly is safe because external code cannot modify the artist's state. Playlist, on the other hand, stores its songs in a mutable array. If getSongs() returned the internal array directly, outside code could overwrite elements or insert null values, breaking the playlist's encapsulation and internal count. Returning a new copy of length count protects the internal array.

      Why is the link between Playlist and Song an aggregation?
      It is an aggregation because a Song can exist independently of any Playlist. Songs are created outside the playlist, can belong to several playlists at the same time, and are not destroyed when removed from a playlist.

      One bug I met and how I fixed it:
      In Song.likeRate(), I initially wrote return likes / plays;, which performed integer division and always returned 0.0 whenever likes < plays. I fixed it by casting one of the operands to double: (double) likes / plays, and returning 0.0 when plays == 0. 

   4. AI
    <P>AI code completion in the IDE is turned off. I used Gemini to review the assignment requirements and draft the structure of this README.md. All Java code in src/ was written and tested by myself.