package behavioral.memento;

import java.util.Stack;

public class SimpleExample {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.write("Hello ");
        history.save(editor.save());

        editor.write("World ");
        history.save(editor.save());

        editor.write("!!!");
        System.out.println("Current: " + editor.getContent());

        //undo
        editor.restore(history.undo());
        System.out.println("After under: " + editor.getContent());

        // Undo again
        editor.restore(history.undo());
        System.out.println("After second undo: " + editor.getContent());
    }
}

// Memento (Snapshot object)
class EditorMemento {
    private final String content;

    public EditorMemento(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}

// Originator (Text Editor)
class TextEditor {
    private String content = "";

    public void write(String text) {
        content += text;
    }

    public String getContent() {
        return content;
    }

    // Save state
    public EditorMemento save() {
        return new EditorMemento(content);
    }

    // Resotre state
    public void restore(EditorMemento memento) {
        content = memento.getContent();
    }
}

// Caretaker (History Manager)
class History {
    private Stack<EditorMemento> stack = new Stack<>();

    public void save(EditorMemento memento) {
        stack.push(memento);
    }

    public EditorMemento undo() {
        if(!stack.isEmpty()) {
            return stack.pop();
        }
        return null;
    }
}