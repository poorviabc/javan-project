import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ProjectUI extends JFrame {

    private ArrayList<Task> tasks = new ArrayList<>();
    private DefaultListModel<String> taskListModel = new DefaultListModel<>();
    private JList<String> taskList = new JList<>(taskListModel);
    private JTextField taskField = new JTextField(20);

    public ProjectUI() {
        setTitle("To-Do List");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton addBtn = new JButton("Add Task");
        JButton editBtn = new JButton("Edit Selected");
        JButton deleteBtn = new JButton("Delete Selected");
        JButton clearBtn = new JButton("Clear All");
        JButton completeBtn = new JButton("Mark Completed");

        // Input panel (task field + buttons in proper layout)
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout(5, 5));
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4, 5, 5));
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(completeBtn);

        inputPanel.add(new JLabel("Task:"), BorderLayout.WEST);
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addBtn, BorderLayout.EAST);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(taskList);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        addBtn.addActionListener(_ -> addTask());
        editBtn.addActionListener(_ -> editTask());
        deleteBtn.addActionListener(_ -> deleteTask());
        clearBtn.addActionListener(_ -> clearTasks());
        completeBtn.addActionListener(_ -> markCompleted());
    }

    // Add a new task
    private void addTask() {
        String text = taskField.getText().trim();
        if (!text.isEmpty()) {
            Task task = new Task(text);
            tasks.add(task);
            updateTaskList();
            taskField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Enter a task first!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Edit selected task
    private void editTask() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            Task task = tasks.get(index);
            String newText = JOptionPane.showInputDialog(this, "Edit Task:", task.getText());
            if (newText != null && !newText.trim().isEmpty()) {
                task.setText(newText.trim());
                updateTaskList();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a task to edit!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Delete selected task
    private void deleteTask() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            tasks.remove(index);
            updateTaskList();
        } else {
            JOptionPane.showMessageDialog(this, "Select a task to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Clear all tasks
    private void clearTasks() {
        if (!tasks.isEmpty()) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to clear all tasks?", "Confirm",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                tasks.clear();
                updateTaskList();
            }
        }
    }

    // Mark task as completed
    private void markCompleted() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            Task task = tasks.get(index);
            task.setCompleted(!task.isCompleted()); // toggle completed
            updateTaskList();
        } else {
            JOptionPane.showMessageDialog(this, "Select a task to mark as completed!", "Warning",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    // Update the list display
    private void updateTaskList() {
        taskListModel.clear();
        for (Task t : tasks) {
            if (t.isCompleted()) {
                taskListModel.addElement("<html><strike>" + t.getText() + "</strike></html>");
            } else {
                taskListModel.addElement(t.getText());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProjectUI().setVisible(true));
    }
}

// Task class
class Task {
    private String text;
    private boolean completed;

    public Task(String text) {
        this.text = text;
        this.completed = false;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
