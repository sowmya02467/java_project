import java.io.FileWriter;
import java.io.IOException;
//when u are running this java file remove the  this ditals indo //1. Write vs Append
// Operation	What happens?
// Write	Existing data gets replaced
// Append	New data gets added at the end
// Telugu explanation:
// - Write అంటే file లో ఉన్న పాత data తొలగించి కొత్త data రాయడం.
// - Append అంటే పాత data అలాగే ఉంచి చివరలో కొత్త data add చేయడం.
// 2. Syntax
class FileAppendPractice {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("student.txt", true);

            writer.write("\nRole: Backend Developer");

            writer.close();

            System.out.println("Data appended successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}