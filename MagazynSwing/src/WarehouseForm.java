import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class WarehouseForm extends JFrame {
    private JPanel mainPanel;
    private JTextField nameField;
    private JTextField qtyField;
    private JTextField catField;
    private JButton addButton;
    private JButton deleteButton;
    private JTable inventoryTable;
    private JScrollPane scrollPane;

    private ItemTableModel model;
    private int nextId = 1;

    public WarehouseForm() {
        // 1. Inicjalizacja modelu i przypisanie go do TABELI
        model = new ItemTableModel();
        inventoryTable.setModel(model);

        // 2. Obsługa dodawania produktu
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int qty = Integer.parseInt(qtyField.getText()); // Walidacja liczby
                String cat = catField.getText();

                if (!name.isEmpty() && !cat.isEmpty()) {
                    model.addItem(new Item(nextId++, name, qty, cat));
                    // Czyszczenie pól po dodaniu
                    nameField.setText("");
                    qtyField.setText("");
                    catField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Wypełnij wszystkie pola!");
                }
            } catch (NumberFormatException ex) {
                // Obsługa błędu, gdy ilość nie jest liczbą
                JOptionPane.showMessageDialog(this, "Ilość musi być liczbą całkowitą!", "Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 3. Obsługa usuwania zaznaczonego wiersza
        deleteButton.addActionListener(e -> {
            int selected = inventoryTable.getSelectedRow(); // Pobieramy wiersz z TABELI
            if (selected != -1) {
                model.removeItem(selected);
            } else {
                JOptionPane.showMessageDialog(this, "Proszę najpierw zaznaczyć produkt w tabeli.");
            }
        });

        // Podstawowa konfiguracja okna
        this.add(mainPanel);
        this.setTitle("System Magazynowy");
        this.setSize(800, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Centrowanie okna na ekranie
    }

    public static void main(String[] args) {
        // Uruchomienie aplikacji
        SwingUtilities.invokeLater(() -> {
            WarehouseForm frame = new WarehouseForm();
            frame.setVisible(true);
        });
    }
}