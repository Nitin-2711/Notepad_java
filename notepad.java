 import javax.swing.*;
import javax.swing.undo.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class notepad extends JFrame implements ActionListener {

    JTextArea textArea;
    JFileChooser fileChooser;
    UndoManager undoManager;

    public notepad() {
        // Frame setup
        setTitle("My Notepad");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Text Area
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        // Undo Manager
        undoManager = new UndoManager();
        textArea.getDocument().addUndoableEditListener(undoManager);

        // File Chooser
        fileChooser = new JFileChooser();

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        addMenuItem(fileMenu, "New");
        addMenuItem(fileMenu, "Open");
        addMenuItem(fileMenu, "Save");
        addMenuItem(fileMenu, "Print");
        addMenuItem(fileMenu, "Exit");

        // Edit Menu
        JMenu editMenu = new JMenu("Edit");
        addMenuItem(editMenu, "Cut");
        addMenuItem(editMenu, "Copy");
        addMenuItem(editMenu, "Paste");
        addMenuItem(editMenu, "Undo");
        addMenuItem(editMenu, "Redo");

        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        setJMenuBar(menuBar);

        setVisible(true);
    }

    private void addMenuItem(JMenu menu, String name) {
        JMenuItem item = new JMenuItem(name);
        item.addActionListener(this);
        menu.add(item);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            switch (command) {
                case "New":
                    textArea.setText("");
                    break;

                case "Open":
                    if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                        File file = fileChooser.getSelectedFile();
                        BufferedReader reader = new BufferedReader(new FileReader(file));
                        textArea.read(reader, null);
                        reader.close();
                    }
                    break;

                case "Save":
                    if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                        File file = fileChooser.getSelectedFile();
                        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                        textArea.write(writer);
                        writer.close();
                    }
                    break;

                case "Print":
                    textArea.print();
                    break;

                case "Exit":
                    System.exit(0);
                    break;

                case "Cut":
                    textArea.cut();
                    break;

                case "Copy":
                    textArea.copy();
                    break;

                case "Paste":
                    textArea.paste();
                    break;

                case "Undo":
                    if (undoManager.canUndo()) undoManager.undo();
                    break;

                case "Redo":
                    if (undoManager.canRedo()) undoManager.redo();
                    break;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(notepad::new);
    }
}

    

