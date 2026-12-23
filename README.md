# Playlist

This program is the core of a music app. It stores artists, songs and playlists. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in a fixed order, and one song can be in several playlists. Bad input is stored as an unknown value, so the program does not crash.

![Class diagram](docs/classes.png)

## Compile and run

    javac -d out src/*.java
    java -cp out Main
    java -cp out LabTests

![Main output](docs/screenshots/Screenshot%202026-12-23%20at%2017.30.39.png)
![Tests](docs/screenshots/Screenshot%202026-12-23%20at%2017.31.27.png)
## Questions

**Why may getArtist() return the object, but getSongs() must return a new array?**
Artist cannot change, so it is safe to share it. An array can be changed. If getSongs() returned the real array, other code could break the playlist.

**Why is Playlist and Song an aggregation?**
The playlist holds songs but does not own them. A song can be in several playlists and can exist without any playlist.

**One bug I met and how I fixed it**
On GitHub I got a src folder inside another src folder, because I typed src/ in the file name while I was already inside src. I fixed it by editing the file path and removing the extra src.

## AI use

I used Claude to edit and refine the wording of the documentation/text, help generate the class diagram, and ask clarifying questions to better understand certain concepts. All code was written by me manually, and AI code completion in the IDE was turned off.
