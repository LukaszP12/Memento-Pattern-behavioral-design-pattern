package mementoVsCommand.command;

public class CommandDemo {
    public static void main(String[] args) {
        Document doc = new Document();
        CommandHistory history = new CommandHistory();

        history.execute(new WriteCommand(doc, "Hello "));
        history.execute(new WriteCommand(doc, "World!"));

        System.out.println(doc.getText()); // Hello World!

        history.undo();
        System.out.println(doc.getText()); // Hello

        history.undo();
        System.out.println(doc.getText()); // (empty)
    }
}
