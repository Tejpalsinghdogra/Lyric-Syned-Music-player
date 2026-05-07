import java.util.Scanner;

public class MainMP {
    public static void main (String[] args) {
        try (Scanner sobj = new Scanner(System.in)) {
            System.out.println("****************************************");
            System.out.println("Welcome to console based music player");

            while (true) {
                System.out.println("**********************");
                System.out.println("Select a song");
                System.out.println("**********************");
                System.out.println("1. Karan Aujla (Wavy)");
                System.out.println("2. Jaskaran (Deewana)");
                System.out.println("3. Navaan Sandhu (Ki dassan)");
                System.out.println("4. Exit Program");
                System.out.println();

                System.out.print("Enter your choice:");
                int choice = sobj.nextInt();
                sobj.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("You selected Karan Aujla(Wavy)");
                        Karanchild1 kobj = new Karanchild1("Lyric-Syned-Music-player/audio/wavy.wav");
                        kobj.setup(sobj);
                        break;

                    case 2:
                        System.out.println("You selected Jaskaran(Deewana)");
                        JaskaranChild2 jobj = new JaskaranChild2("Lyric-Syned-Music-player/audio/deewana.wav");
                        jobj.setup(sobj);
                        break;

                    case 3:
                        System.out.println("You selected Navaan Sandhu(Ki dassan)");
                        NavaanChild3 nobj = new NavaanChild3("Lyric-Syned-Music-player/audio/ki dassan.wav");
                        nobj.setup(sobj);
                        break;

                    case 4:
                        System.out.println("Exiting program");
                        return;

                    default:
                        System.out.println("Enter a valid value!!");
                }
            }
        }
    }
}
