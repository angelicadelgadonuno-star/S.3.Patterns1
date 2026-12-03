package singleton;

import java.util.Stack;

public class Undo {

    private static Undo instance;
    private Stack<String> commands;

    private Undo() {
        this.commands = new Stack<>();
    }

    public static Undo getInstance() {
        if (instance == null) {
            instance = new Undo();
        }
        return instance;
    }

    public void addCommand(String command) {
        commands.push(command);
    }

    public String undoCommand() {
        if (commands.empty()) {
            return null;
        }
        return commands.pop();
    }

    public String showHistory() {
        if (commands.empty()) {
            return "Commands history is empty";
        }
        return String.join(", ", commands);
    }

    public void clearHistory() {
        commands.clear();
    }
}


