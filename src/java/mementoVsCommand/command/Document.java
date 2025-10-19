package mementoVsCommand.command;

class Document {
    private StringBuilder text = new StringBuilder();
    public void write(String s) { text.append(s); }
    public void erase(int length) { text.delete(text.length() - length, text.length()); }
    public String getText() { return text.toString(); }
}
