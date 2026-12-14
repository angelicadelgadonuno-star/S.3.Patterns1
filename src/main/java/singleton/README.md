# Undo Singleton Pattern

A small Java project that uses the Singleton pattern to build a simple
undo command history.

## What it does

- Add commands to a shared history.
- Undo the last command.
- Show all commands in the history.

## Why Singleton

There is only one `Undo` object in the whole application. Every part of
the program shares the same history.

## Main methods

- `addCommand(String command)` — adds a command.
- `undoCommand()` — removes and returns the last command.
- `showHistory()` — returns all commands as a String.
- `clearHistory()` — removes all commands.

## Example

    Undo undo = Undo.getInstance();
    undo.addCommand("mkdir folder");
    undo.addCommand("cd folder");
    undo.showHistory(); // "mkdir folder, cd folder"
    undo.undoCommand();
    undo.showHistory(); // "mkdir folder"

## How to run

    mvn test

## Author

Angelica Delgado Nuno