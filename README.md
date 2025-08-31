# command-pt-j21

## Command Pattern – Kurzüberblick

Das Command-Design-Pattern kapselt eine Aktion (Befehl) als Objekt. Dadurch können Befehle:

- geloggt, rückgängig gemacht (Undo) und wiederholt (Redo) werden,
- in Warteschlangen/Stacks gepackt oder als Makros kombiniert werden,
- vom Auslöser (Invoker) entkoppelt werden – dieser kennt nur das Command-Interface, nicht die konkrete Implementierung.

Rollen im Pattern:

- Command: definiert die Schnittstelle (`execute`, optional `undo`).
- ConcreteCommand: implementiert einen konkreten Befehl und ruft den Receiver an.
- Receiver: führt die eigentliche Arbeit aus (Fachlogik/Operationen).
- Invoker: löst Commands aus und verwaltet z. B. Undo/Redo.
- Client: baut die Objekte zusammen (legt fest, welches Command welchen Receiver nutzt).

## Umsetzung in diesem Projekt

- `src/main/java/de/jemadem/app/command/Command.java`: Command-Interface (`execute`, `undo`, `description`).
- `src/main/java/de/jemadem/app/command/TextDocument.java`: Receiver (einfaches Text-Dokument mit `insert`, `deleteLast`).
- `src/main/java/de/jemadem/app/command/InsertTextCommand.java`: ConcreteCommand zum Einfügen von Text.
- `src/main/java/de/jemadem/app/command/DeleteTextCommand.java`: ConcreteCommand zum Löschen der letzten N Zeichen.
- `src/main/java/de/jemadem/app/command/CommandInvoker.java`: Invoker mit Undo-/Redo-Stacks.
- `src/main/java/de/jemadem/app/Main.java`: Client/Demo – baut alles zusammen und zeigt die Abläufe.

### Undo/Redo-Strategie

- Nach jedem `run(command)` wird das Command ausgeführt, auf den Undo-Stack gelegt und der Redo-Stack geleert.
- `undo()` poppt vom Undo-Stack, ruft `undo()` des Commands auf und legt es auf den Redo-Stack.
- `redo()` poppt vom Redo-Stack, führt das Command erneut aus und legt es wieder auf den Undo-Stack.

## Ausführen

Projekt bauen und Demo starten:

```bash
./gradlew run
```

Tests ausführen:

```bash
./gradlew test
```

## Beispielausgabe (Main)

```text
Inhalt: Hallo Welt!
Undid: Insert "!"
Nach Undo: Hallo Welt
Nach Löschen: Hallo We
Nothing to redo
Nach Redo: Hallo We
```

## Wann einsetzen?

- Wenn Aktionen entkoppelt, protokolliert, rückgängig gemacht oder geplant werden sollen.
- Wenn eine flexible Zuordnung von Auslösern (Buttons, Menüeinträge, Hotkeys) zu Aktionen benötigt wird.

## Vorteile / Trade-offs

- Vorteile: Entkopplung, Undo/Redo, Komposition (Makros), einfache Erweiterbarkeit.
- Trade-offs: Zusätzliche Klassen/Komplexität; Zustandsverwaltung für `undo()` muss bedacht werden.
