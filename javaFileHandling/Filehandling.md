# Java File Handling – Java I/O

## 1. Introduction to Java I/O

### Definition

Java I/O (Input/Output) is used to read data from sources and write data to destinations such as files, memory, and streams.

**Simple Telugu:**

Java program ద్వారా files లో data చదవడం (Read), data రాయడం (Write), update చేయడం మరియు delete చేయడం కోసం Java I/O ఉపయోగిస్తాం.

### Why do we use Java I/O?

- To store application data permanently.
- To read information from files.
- To generate reports.
- To process uploaded files.
- To import and export data.
- To work with text and binary files.

### Java I/O Package

```java
import java.io.*;
```

Important packages:

| Package | Purpose |
|---|---|
| `java.io` | Traditional input/output operations |
| `java.nio.file` | Modern file operations |
| `java.nio` | Buffers and channels |

### Node.js Comparison

| Node.js | Java |
|---|---|
| `fs` module | `java.io` |
| `fs.readFile()` | `FileReader` / `Files.readString()` |
| `fs.writeFile()` | `FileWriter` / `Files.writeString()` |
| `fs.appendFile()` | `FileWriter` with append mode |
| `fs.existsSync()` | `File.exists()` / `Files.exists()` |
| `fs.unlink()` | `File.delete()` / `Files.delete()` |

---

## 2. File Class

### Definition

The `File` class represents a file or directory path and provides methods to perform file-related operations.

**Simple Telugu:**

File class అనేది file లేదా directory ని represent చేస్తుంది. కానీ `new File()` రాయగానే actual file create అవ్వదు.

### Syntax

```java
File file = new File("student.txt");
```

### Example – Create a File

```java
import java.io.File;
import java.io.IOException;

class FilePractice {

    public static void main(String[] args) {

        try {
            File file = new File("student.txt");

            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Important File Methods

| Method | Purpose |
|---|---|
| `createNewFile()` | Creates a new empty file |
| `exists()` | Checks whether file exists |
| `getName()` | Returns file name |
| `getPath()` | Returns path |
| `getAbsolutePath()` | Returns absolute path |
| `length()` | Returns file size in bytes |
| `delete()` | Deletes a file or empty directory |
| `isFile()` | Checks whether it is a file |
| `isDirectory()` | Checks whether it is a directory |
| `mkdir()` | Creates one directory |
| `mkdirs()` | Creates directories including parent directories |

### Use Cases

- Check whether a file exists before reading.
- Create files for reports.
- Check file size.
- Delete unwanted files.
- Check whether a given path represents a directory.

---

## 3. Types of Streams in Java

### Definition

A stream is a flow of data between a source and a destination.

Java I/O has two major stream categories.

### A. Byte Streams

Byte streams process data in bytes (8-bit units).

Main abstract classes:

- `InputStream` – Reads bytes.
- `OutputStream` – Writes bytes.

Examples:

```java
FileInputStream input = new FileInputStream("photo.jpg");

FileOutputStream output = new FileOutputStream("copy.jpg");
```

**Use cases:**

- Images
- PDF files
- Audio files
- Videos
- Binary files

### B. Character Streams

Character streams process text characters.

Main abstract classes:

- `Reader` – Reads characters.
- `Writer` – Writes characters.

Examples:

```java
FileReader reader = new FileReader("student.txt");

FileWriter writer = new FileWriter("student.txt");
```

**Use cases:**

- Text files
- CSV files
- Text-based reports
- Configuration files

### Byte Streams vs Character Streams

| Byte Streams | Character Streams |
|---|---|
| Process bytes | Process characters |
| `InputStream` | `Reader` |
| `OutputStream` | `Writer` |
| Suitable for binary data | Suitable for text data |
| Example: FileInputStream | Example: FileReader |

---

## 4. File Creation

### Definition

Creating a new physical file using Java.

### Syntax

```java
File file = new File("student.txt");
file.createNewFile();
```

### Important Difference

```java
File file = new File("student.txt");
```

Creates only a File object representing the path.

```java
file.createNewFile();
```

Creates the actual empty file if it does not exist.

### Use Cases

- Create employee files.
- Create log files.
- Generate report files.

---

## 5. FileWriter – Writing Data

### Definition

`FileWriter` is a character-stream class used to write text data into a file.

**Simple Telugu:**

Java program నుంచి text ని file లో save చేయడానికి FileWriter ఉపయోగిస్తాం.

### Syntax

```java
FileWriter writer = new FileWriter("student.txt");

writer.write("Hello Java");

writer.close();
```

### Complete Example

```java
import java.io.FileWriter;
import java.io.IOException;

class FileWriterPractice {

    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Name: Sowmya");
            writer.write("\nRole: Backend Developer");

            writer.close();

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Output in student.txt

```text
Name: Sowmya
Role: Backend Developer
```

### Important Methods

| Method | Purpose |
|---|---|
| `write()` | Writes characters or text |
| `flush()` | Pushes pending buffered output |
| `close()` | Closes the writer |

### Important Point

By default:

```java
new FileWriter("student.txt");
```

Overwrites existing file content.

---

## 6. Append Mode

### Definition

Append means adding new data at the end of an existing file without removing its previous content.

**Simple Telugu:**

పాత data ని delete చేయకుండా చివరలో కొత్త data add చేయడాన్ని Append అంటారు.

### Syntax

```java
FileWriter writer = new FileWriter("student.txt", true);
```

- `true` – Append mode.
- `false` – Overwrite mode.
- Default – `false`.

### Example

```java
import java.io.FileWriter;
import java.io.IOException;

class AppendPractice {

    public static void main(String[] args) {

        try (FileWriter writer =
                new FileWriter("student.txt", true)) {

            writer.write("\nSkills: Java, Node.js");

            System.out.println("Data appended successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Use Cases

- Adding employee records.
- Adding application logs.
- Appending transaction details.
- Maintaining text-based history.

---

## 7. FileReader – Reading Data

### Definition

`FileReader` is a character-stream class used to read text data from a file.

**Simple Telugu:**

File లో ఉన్న text ని Java program ద్వారా చదవడానికి FileReader ఉపయోగిస్తాం.

### Syntax

```java
FileReader reader = new FileReader("student.txt");

int character;

while ((character = reader.read()) != -1) {
    System.out.print((char) character);
}

reader.close();
```

### Complete Example

```java
import java.io.FileReader;
import java.io.IOException;

class FileReaderPractice {

    public static void main(String[] args) {

        try (FileReader reader =
                new FileReader("student.txt")) {

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Important Methods

| Method | Purpose |
|---|---|
| `read()` | Reads one character |
| `close()` | Closes the reader |

### Important Point – EOF

EOF means End Of File.

When `reader.read()` reaches the end of the file, it returns `-1`.

```java
while ((character = reader.read()) != -1) {
    System.out.print((char) character);
}
```

**Remember:** `read()` returns an integer, not a character directly.

---

## 8. BufferedReader – Reading Line by Line

### Definition

`BufferedReader` reads text efficiently using a buffer and provides a method to read complete lines.

**Simple Telugu:**

File లో ఉన్న data ని ఒక్కో character కాకుండా ఒక్కో line చొప్పున చదవడానికి BufferedReader ఉపయోగిస్తాం.

### Syntax

```java
BufferedReader reader =
    new BufferedReader(new FileReader("student.txt"));
```

### Complete Example

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class BufferedReaderPractice {

    public static void main(String[] args) {

        try (BufferedReader reader =
                new BufferedReader(new FileReader("student.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Important Methods

| Method | Purpose |
|---|---|
| `readLine()` | Reads one complete line |
| `read()` | Reads one character |
| `close()` | Closes the reader |

### Important Point

`readLine()` returns `null` when the end of the file is reached.

### Use Cases

- Reading CSV or text files line by line.
- Processing employee records.
- Reading configuration files.
- Processing large text files without loading all lines into memory.

---

## 9. BufferedWriter – Writing Data

### Definition

`BufferedWriter` is a character-stream class that writes text efficiently using a buffer.

**Simple Telugu:**

Data ని buffer లో temporarily store చేసి efficient గా file లో write చేయడానికి BufferedWriter ఉపయోగిస్తాం.

### Syntax

```java
BufferedWriter writer =
    new BufferedWriter(new FileWriter("student.txt"));
```

### Complete Example

```java
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class BufferedWriterPractice {

    public static void main(String[] args) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("student.txt"))) {

            writer.write("Name: Sowmya");
            writer.newLine();

            writer.write("Role: Backend Developer");
            writer.newLine();

            writer.write("Skills: Java, Node.js");

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Important Methods

| Method | Purpose |
|---|---|
| `write()` | Writes text |
| `newLine()` | Adds a line separator |
| `flush()` | Forces buffered output to be written |
| `close()` | Closes the writer and flushes pending data |

### Append Mode

```java
BufferedWriter writer =
    new BufferedWriter(
        new FileWriter("student.txt", true)
    );
```

### Use Cases

- Writing employee details.
- Generating reports.
- Writing large text files.
- Creating log files.
- Writing CSV content.

---

## 10. FileReader vs BufferedReader

| FileReader | BufferedReader |
|---|---|
| Reads characters | Reads lines or characters |
| Uses `read()` | Uses `readLine()` and `read()` |
| Does not provide its own additional character buffer | Uses an internal buffer |
| Suitable for basic character reading | Convenient and efficient for buffered reading |

## 11. FileWriter vs BufferedWriter

| FileWriter | BufferedWriter |
|---|---|
| Writes characters directly through the writer | Buffers character output |
| Basic writing operations | Provides buffered writing |
| Does not provide `newLine()` | Provides `newLine()` |
| Can be used directly | Commonly wraps FileWriter |

**Important:** BufferedWriter does not replace FileWriter. It wraps a Writer such as FileWriter.

---

## 12. Try-with-resources

### Definition

Try-with-resources automatically closes resources after the try block finishes.

Introduced in Java 7.

**Simple Telugu:**

File open చేసిన తర్వాత manually close చేయాల్సిన అవసరం లేకుండా Java automatic గా close చేస్తుంది.

### Syntax

```java
try (Resource resource = new Resource()) {

    // Use resource

} catch (Exception e) {

    System.out.println(e.getMessage());

}
```

### Example

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class TryWithResourcesPractice {

    public static void main(String[] args) {

        try (BufferedReader reader =
                new BufferedReader(new FileReader("student.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Why use Try-with-resources?

- Automatically closes resources.
- Avoids resource leaks.
- Reduces unnecessary code.
- Works even when an exception occurs.
- Makes code cleaner and safer.

### Important Point

The resource must implement `AutoCloseable` (or its subinterface `Closeable`).

`close()` automatically runs when the try block exits.

---

## 13. Reading and Writing Together

### Definition

Reading and writing together means storing information in a file and retrieving that information using the same Java application.

### Complete Example

```java
import java.io.*;

class FileReadWrite {

    public static void main(String[] args) {

        // Writing data
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("employee.txt"))) {

            writer.write("Employee Name: Sowmya");
            writer.newLine();

            writer.write("Role: Backend Developer");
            writer.newLine();

            writer.write("Skills: Java, Node.js");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Reading data
        try (BufferedReader reader =
                new BufferedReader(new FileReader("employee.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Execution Flow

1. Java opens employee.txt for writing.
2. BufferedWriter writes employee information.
3. Writer closes automatically.
4. BufferedReader opens the same file.
5. `readLine()` reads each line.
6. Java displays the information.

### Use Cases

- Employee management applications.
- Student management applications.
- Report generation.
- Import/export functionality.
- File-based data processing.

---

## 14. Serialization and Deserialization

### Serialization – Definition

Serialization is the process of converting a Java object into a byte stream so that it can be stored or transferred.

**Simple Telugu:**

Java object ని bytes రూపంలోకి convert చేయడాన్ని Serialization అంటారు.

### Deserialization – Definition

Deserialization is the reverse process of converting a byte stream back into a Java object.

**Simple Telugu:**

Bytes రూపంలో ఉన్న data ని మళ్లీ Java object గా మార్చడాన్ని Deserialization అంటారు.

### Difference

| Serialization | Deserialization |
|---|---|
| Object → Byte stream | Byte stream → Object |
| Stores or transfers object state | Reconstructs object |
| `ObjectOutputStream` | `ObjectInputStream` |

### Important Classes

| Class / Interface | Purpose |
|---|---|
| `Serializable` | Marker interface |
| `ObjectOutputStream` | Writes serialized objects |
| `ObjectInputStream` | Reads serialized objects |
| `FileOutputStream` | Writes bytes to a file |
| `FileInputStream` | Reads bytes from a file |

### Syntax

```java
class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;
}
```

### Serialization Example

```java
import java.io.*;

class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class SerializationPractice {

    public static void main(String[] args) {

        Employee employee = new Employee(101, "Sowmya");

        try (ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("employee.ser"))) {

            out.writeObject(employee);

            System.out.println("Object serialized");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Deserialization Example

```java
import java.io.*;

class DeserializationPractice {

    public static void main(String[] args) {

        try (ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("employee.ser"))) {

            Employee employee = (Employee) in.readObject();

            System.out.println(employee.id);
            System.out.println(employee.name);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Important Concepts

**1. Serializable**

- It is a marker interface.
- It does not contain methods to implement.
- The class must implement it for standard Java object serialization.

**2. serialVersionUID**

Identifies the version of a serializable class.

```java
private static final long serialVersionUID = 1L;
```

**3. transient**

Prevents an instance field from being serialized through default Java serialization.

```java
transient String password;
```

**4. static fields**

Static fields belong to the class, not to individual objects, so they are not part of the default serialized object state.

**Security:** Never deserialize untrusted or unknown serialized data. Native Java deserialization can introduce security vulnerabilities.

### Node.js Comparison

```javascript
const employee = {
    id: 101,
    name: "Sowmya"
};

const data = JSON.stringify(employee);

const restored = JSON.parse(data);
```

Java native serialization is binary object serialization. Node.js JSON serialization is text-based serialization. They are conceptually related but not identical.

---

# 15. Important Differences – Quick Revision

| Concept | Main purpose |
|---|---|
| File | Represents file or directory path |
| FileReader | Reads characters |
| FileWriter | Writes characters |
| BufferedReader | Reads buffered text, line by line |
| BufferedWriter | Writes buffered text |
| FileInputStream | Reads bytes |
| FileOutputStream | Writes bytes |
| ObjectInputStream | Deserializes objects |
| ObjectOutputStream | Serializes objects |
| Try-with-resources | Automatically closes resources |

### Important Return Values

| Method | Return value |
|---|---|
| `createNewFile()` | `true` or `false` |
| `exists()` | `true` or `false` |
| `delete()` | `true` or `false` |
| `read()` | Character value or `-1` |
| `readLine()` | String or `null` |
| `length()` | File size in bytes |

---

# 16. Important Interview Questions and Answers

### Basic Questions

**Q1. What is Java I/O?**

Java I/O is used to read and write data between a program and external sources or destinations.

**Q2. What is the File class?**

File class represents a file or directory path and provides file-related operations.

**Q3. Does `new File()` create an actual file?**

No. It creates a File object representing a path. `createNewFile()` creates the actual file.

**Q4. What are the two major types of streams in Java?**

Byte streams and Character streams.

**Q5. What is the difference between InputStream and OutputStream?**

InputStream reads bytes; OutputStream writes bytes.

**Q6. What is the difference between Reader and Writer?**

Reader reads characters; Writer writes characters.

### Intermediate Questions

**Q7. What is FileWriter?**

FileWriter is a character-stream class used to write text into files.

**Q8. What is FileReader?**

FileReader is a character-stream class used to read text from files.

**Q9. What is BufferedReader?**

BufferedReader reads text efficiently and provides `readLine()` to read complete lines.

**Q10. What is BufferedWriter?**

BufferedWriter writes text efficiently using a buffer.

**Q11. What is the difference between read() and readLine()?**

`read()` reads one character and returns `-1` at EOF. `readLine()` reads one line and returns `null` at EOF.

**Q12. What is the difference between write mode and append mode?**

Write mode replaces existing content. Append mode preserves existing content and adds new data at the end.

**Q13. What is flush()?**

It forces pending buffered output to be written to the destination.

**Q14. Is flush() required before close()?**

No. Closing a BufferedWriter automatically flushes pending data.

**Q15. What is Try-with-resources?**

It automatically closes resources that implement AutoCloseable.

### Advanced Questions

**Q16. What is Serialization?**

Converting a Java object into a byte stream.

**Q17. What is Deserialization?**

Converting a byte stream back into a Java object.

**Q18. What is Serializable?**

A marker interface used to enable standard Java object serialization.

**Q19. What is serialVersionUID?**

It identifies the version of a serializable class.

**Q20. What is transient?**

It prevents an instance field from being serialized through default serialization.

**Q21. What is EOF?**

EOF means End Of File. It indicates there is no more data to read.

**Q22. Why is BufferedReader preferred for reading large text files?**

It reads using a buffer and provides convenient line-by-line processing without loading the entire file into memory.

**Q23. Can FileWriter write images or PDF files?**

FileWriter is intended for character data. Use byte streams such as FileOutputStream for binary files.

**Q24. What happens if the file does not exist when using FileReader?**

A FileNotFoundException occurs.

**Q25. Why should we close file resources?**

To release system resources and prevent resource leaks.

---

# 17. Real-Time Use Cases in Backend Development

| Scenario | Java I/O concept |
|---|---|
| Read employee CSV file | BufferedReader |
| Generate employee report | BufferedWriter |
| Upload image | FileInputStream / FileOutputStream or modern file APIs |
| Copy PDF file | Byte streams |
| Append application logs | BufferedWriter append mode |
| Store a serialized Java object | ObjectOutputStream |
| Restore a serialized object | ObjectInputStream |
| Process large text files | BufferedReader |

**Important backend note:** In real Spring Boot applications, file uploads commonly use `MultipartFile`, and modern Java applications often use `java.nio.file.Files` and `Path`. Java native serialization is not the default choice for REST API data exchange; JSON is more common.

---

# 18. Revision Checklist

Use this checklist to track your preparation.

- [ ] Java I/O introduction
- [ ] File class and methods
- [ ] Byte Streams
- [ ] Character Streams
- [ ] File creation
- [ ] FileWriter
- [ ] Append mode
- [ ] FileReader
- [ ] BufferedReader
- [ ] BufferedWriter
- [ ] Try-with-resources
- [ ] Reading and Writing together
- [ ] Serialization
- [ ] Deserialization
- [ ] Serializable
- [ ] serialVersionUID
- [ ] transient
- [ ] Interview questions

---

## Final Revision Tip

Remember these important pairs:

```text
Read character       → FileReader
Write character      → FileWriter

Read line            → BufferedReader
Write buffered text  → BufferedWriter

Read bytes           → FileInputStream
Write bytes          → FileOutputStream

Serialize object     → ObjectOutputStream
Deserialize object   → ObjectInputStream
```

**My suggestion:** Practice the examples in VS Code instead of only memorizing definitions. Understanding when and why to use each class will help you in Java backend interviews.