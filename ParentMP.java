import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public abstract class ParentMP {

    String filepath;

    ParentMP(String filepath) {
        this.filepath = filepath;
    }

    void setup(Scanner sobj) {
        try {
            File file = new File(filepath);
            if (!file.exists()) {
                System.out.println("Error: File not found at " + file.getAbsolutePath());
                return;
            }
            AudioInputStream aobj = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(aobj);

            while (true) {
                System.out.println("******************");
                System.out.println("Audio file found");
                System.out.println("******************");
                System.out.println("1. Play");
                System.out.println("2. Stop");
                System.out.println("3. Reset");
                System.out.println("4. Exit");
                System.out.println();
                int choice = sobj.nextInt();
                sobj.nextLine();

                switch (choice) {
                    case 1:
                        clip.start();
                        print();
                        break;
                    case 2:
                        clip.stop();
                        break;
                    case 3:
                        clip.setMicrosecondPosition(0);
                        break;
                    case 4:
                        System.out.println("Returning to main menu...");
                        clip.stop();
                        return;

                    default:
                        System.out.println("Bhaijaan sahi akshar bhare!");
                }
            }
        } catch (UnsupportedAudioFileException e) {
            System.out.println("The audio file is unsupported: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("An error has occured: " + e.getMessage());
        } catch (LineUnavailableException e) {
            System.out.println("The line isn't available: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("Program exited unexpectedly");
        }
    }

    void print() {
        System.out.println("Lyrics would be here");
    }
}
