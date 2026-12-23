public class LabTests {
    private static int passed = 0;
    private static int failed = 0;


    private static void check(String name,boolean condition){
        if (condition){passed++;
        System.out.println("PASS: " + name);
        }
        else {failed++;
        System.out.println("FAIL: " + name);
        }
    }


    public static void main(String[] args){
        Artist a = new Artist("Lana Del Rey", "pop", 2010);
        Song s = new Song("Born to die", a, 286);
        Playlist p = new Playlist("test", 5);

        check("artist text", a.toString().equals("Lana Del Rey (pop, since 2010)"));
        check("duration", s.duration().equals("4:46"));
        check("add song", p.add(s));
        s.play();
        check("like after play", s.like());

        check("year 1900", new Artist("A", "pop", 1900).getDebutYear()== 1900);
        check("3600 seconds", new Song("B", a, 3600).getSeconds() == 3600);
        check("3601 seconds", new Song("C", a, 3601).getSeconds() == 0);
        check("capacity 0", new Playlist("D", 0).getCapacity()== 1);


        check("blank name", new Artist(" ", "pop", 2000).getName().equals("Unknown artist"));
        check("second like", !s.like());
        check("duplicate song", !p.add(s));
        check("null song", !p.add(null));
        check("bad index", p.get(-1) == null);



        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs is a copy", p.get(0) == s);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
