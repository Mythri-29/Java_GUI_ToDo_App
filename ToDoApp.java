import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame {

    private DefaultListModel<String> taskModel;
    private JList<String> taskList;
    private JTextField taskField;
    private JButton addButton;
    private JButton deleteButton;

    public ToDoApp() {

        setTitle("To-Do List App");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);

        taskField = new JTextField(20);

        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        JPanel panel = new JPanel();

        panel.add(taskField);
        panel.add(addButton);
        panel.add(deleteButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String task = taskField.getText().trim();

                if (!task.isEmpty()) {
                    taskModel.addElement(task);
                    taskField.setText("");
                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter a task!"
                    );
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedIndex = taskList.getSelectedIndex();

                if (selectedIndex != -1) {
                    taskModel.remove(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please select a task to delete!"
                    );
                }
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ToDoApp().setVisible(true);
            }
        });
    }
}