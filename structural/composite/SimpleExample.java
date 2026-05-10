package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class SimpleExample {
    public static void main(String[] args) {
        File file1 = new File("resume.pdf");
        File file2 = new File("cat.png");

        Folder myFolder = new Folder("Documents");
        myFolder.add(file1);
        myFolder.add(file2);

        Folder root = new Folder("root");
        root.add(myFolder);
        root.add(new File("notes.txt"));

        root.show();
    }
}

// Component interface
interface FileSystemItem {
    void show();
}

// Leaf (Single object)
class File implements FileSystemItem {
    private String name;

    public File(String name) {
        this.name = name;
    }

    @Override
    public void show() {
        System.out.println("File: " + this.name);
    }
}

// Composite (Group objects)
class Folder implements FileSystemItem {
    private String name;
    private List<FileSystemItem> items = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemItem item) {
        items.add(item);
    }

    @Override
    public void show() {
        System.out.println("Folder: " + this.name);

        for(FileSystemItem item: items) {
            item.show();
        }
    }
}