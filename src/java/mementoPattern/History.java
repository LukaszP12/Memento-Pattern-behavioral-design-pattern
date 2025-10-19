package mementoPattern;

import java.util.Stack;

class History {
    private Stack<EditorMemento> history = new Stack<>();

    public void save(Editor editor) {
        history.push(editor.save());
    }

    public void undo(Editor editor){
        if (!history.isEmpty()){
            editor.restore(history.pop());
        }
    }
}
