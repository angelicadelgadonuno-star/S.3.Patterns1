package singleton;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UndoTest {

    @BeforeEach
    void setUp() {
        Undo.getInstance().clearHistory();
    }

    @Test
    void getInstanceReturnsSameInstance() {
        assertSame(Undo.getInstance(), Undo.getInstance());
    }

    @Test
    void addCommandStoresCommand() {
        Undo.getInstance().addCommand("mkdir folder");
        Undo.getInstance().addCommand("cd folder");
        assertEquals("mkdir folder, cd folder", Undo.getInstance().showHistory());
    }

    @Test
    void undoCommandUndoLastCommandCorrectly() {
        Undo.getInstance().addCommand("mkdir folder");
        Undo.getInstance().addCommand("cd folder");

        String removedCommand = Undo.getInstance().undoCommand();
        assertEquals("cd folder", removedCommand);
        assertEquals("mkdir folder", Undo.getInstance().showHistory());
    }

    @Test
    void showHistoryShowsCorrectly() {
    }


}