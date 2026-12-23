public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("The Weeknd", "R&B", 2007);
        Song a = new Song("Blinding Lights", artist, 185);
        Song b = new Song("Meruyert", artist, 100);
        check("duration 185 is 3:05", a.duration().equals("3:05"));
        check("artist text", artist.toString().equals("The Weeknd (R&B, since 2007)"));
        Playlist p = new Playlist("Test", 2);
        check("add works", p.add(a) && p.getCount() == 1);
        a.play();
        check("like after play", a.like() && a.likeRate() == 1.0);
        check("year 1900 is kept", new Artist("X", "pop", 1900).getDebutYear() == 1900);
        check("3600 seconds is kept", new Song("X", artist, 3600).getSeconds() == 3600);
        check("capacity 0 becomes 1", new Playlist("X", 0).getCapacity() == 1);
        check("capacity 101 becomes 100", new Playlist("X", 101).getCapacity() == 100);
        p.add(b);
        check("full playlist rejects a song", !p.add(new Song("C", artist, 10)));
        check("blank name", new Artist(" ", "pop", 2000).getName().equals("Unknown artist"));
        check("bad length is unknown", new Song("X", artist, -1).duration().equals("-:--"));
        check("no second like for one play", !a.like());
        check("null song rejected", !new Playlist("X", 5).add(null));
        Playlist q = new Playlist("Q", 5);
        q.add(a);
        check("same song twice rejected", !q.add(a));
        check("bad index gives null", q.remove(5) == null);
        Song[] copy = q.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", q.get(0) == a);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
