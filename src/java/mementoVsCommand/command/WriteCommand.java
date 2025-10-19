package mementoVsCommand.command;

class WriteCommand implements Command{
    private Document doc;
    private String text;
    public WriteCommand(Document doc, String text) { this.doc = doc; this.text = text; }
    public void execute() { doc.write(text); }
    public void undo() { doc.erase(text.length()); }
}
