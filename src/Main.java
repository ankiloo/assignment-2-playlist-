public class Main {
        public static void main(String[] args) {
            Artist weeknd = new Artist("The Weeknd", "R&B", 2007);
            Artist beyonce = new Artist("Beyonce", "pop", 2002);

            Song first = new Song("Blinding Lights", weeknd, 200);
            Song second = new Song("Meruyert", weeknd, 210);
            Song third = new Song("Halo", beyonce, 261);
            Song fourth = new Song("Crazy in Love", beyonce, 236);

            System.out.println("=== Invalid data ===");
            System.out.println(new Artist("  ", null, 1500));
            System.out.println(new Song(null, null, -5));

            Playlist study = new Playlist("Study", 10);
            study.add(first);
            study.add(second);
            study.add(third);

            Playlist dance = new Playlist("Dance", 5);
            dance.add(second);
            dance.add(fourth);

            study.playAll();
            study.playAll();
            dance.playAll();
            first.like();
            second.like();
            second.like();

            System.out.println("\n=== Reports ===");
            study.printReport();
            dance.printReport();

            System.out.println("\n=== Shared song ===");
            System.out.println("Plays in Study: " + study.get(1).getPlays());
            System.out.println("Plays in Dance: " + dance.get(0).getPlays());
            System.out.println("Same object: " + (study.get(1) == dance.get(0)));

            System.out.println("\n=== moveUp, remove, mostPlayed ===");
            study.moveUp(2);
            study.printReport();
            System.out.println("Removed: " + study.remove(0));
            study.printReport();
            System.out.println("Most played: " + study.mostPlayed());

            System.out.println("\n=== getSongs() returns a copy ===");
            Song[] copy = study.getSongs();
            copy[0] = null;
            System.out.println("copy[0] = " + copy[0]);
            System.out.println("study.get(0) = " + study.get(0));
        }
    }
