
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Note Title:");
        String title = in.nextLine();
        System.out.println("Content (press enter with empty line if you want to end):");
        String content = "";
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.isEmpty()) break;
            content += "\n" + line;
        }
        Note note = new Note(1, title, content);
        System.out.println(note.title);
        System.out.println(note.content);
        in.close();
    }
}
