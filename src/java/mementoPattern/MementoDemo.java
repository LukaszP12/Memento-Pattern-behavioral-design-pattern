package mementoPattern;

public class MementoDemo {
    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.type("Hello ");
        history.save(editor);

        editor.type("World!");
        history.save(editor);

        editor.type(" Extra text.");

        System.out.println(editor.getContent()); // Hello World! Extra text.
        history.undo(editor);
        System.out.println(editor.getContent()); // Hello World!
        history.undo(editor);
        System.out.println(editor.getContent()); // Hello
    }
}
