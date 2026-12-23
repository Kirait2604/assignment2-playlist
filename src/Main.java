public class Main {
    public static void main(String[] args) {
        Artist lana = new Artist("Lana Del Rey", "pop", 2010);
        Artist society = new Artist("Society", "industrial-metal", 2012);

        Song s1 = new Song("Kira", lana, 209);
        Song s2 = new Song("Born to die", lana, 286);
        Song s3 = new Song("The Smoke", society, 248);
        Song s4 = new Song("All That We've Become", society, 215);

        System.out.println("Invalid data:");
        System.out.println(new Artist("", null, 1800));
        System.out.println(new Song(null, null, -5));

        Playlist first = new Playlist("Morning", 10);
        first.add(s1);
        first.add(s2);
        first.add(s3);

        Playlist second = new Playlist("Evening", 10);
        second.add(s1);
        second.add(s4);

        for (int i = 0; i < 3; i++) {
            first.playAll();
        }
        s1.like();
        s1.like();
        s3.like();

        System.out.println("    Reports    ");
        first.printReport();
        second.printReport();

        System.out.println("    Shared song    ");
        System.out.println("First: " + first.get(0).getPlays()
                + ", second: " + second.get(0).getPlays());

        System.out.println("    moveUp, remove, mostPlayed    ");
        first.moveUp(2);
        first.printReport();
        System.out.println("Removed: " + first.remove(0));
        first.printReport();
        System.out.println("Most played: " + first.mostPlayed());

        System.out.println("    getSongs is a copy    ");
        Song[] copy = first.getSongs();
        copy[0] = null;
        System.out.println("In playlist: " + first.get(0));
    }
}