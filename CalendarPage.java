import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;

public class CalendarPage extends JPanel {

    // FazaTrack color theme
    private final Color PURPLE = new Color(121, 80, 197);
    private final Color DARK_PURPLE = new Color(48, 38, 93);
    private final Color BACKGROUND = new Color(245, 241, 252);

    // Calendar variables
    private YearMonth currentMonth;
    private LocalDate selectedDate;

    private JLabel monthLabel;
    private JPanel calendarPanel;
    private JTextArea assignmentArea;

    // Store assignments by their due dates
    private HashMap<LocalDate, ArrayList<String>> deadlines =
        new HashMap<>();

    public CalendarPage() {

        currentMonth = YearMonth.now();
        selectedDate = LocalDate.now();

        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JLabel title = new JLabel(
            "FazaTrack Calendar", SwingConstants.CENTER
        );

        title.setFont(new Font("Monospaced", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBackground(DARK_PURPLE);
        title.setOpaque(true);
        title.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(title, BorderLayout.NORTH);

        // Main calendar content
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBackground(BACKGROUND);

        // Month navigation
        JPanel navigation = new JPanel(new BorderLayout(10, 10));
        navigation.setBackground(BACKGROUND);

        JButton previousButton = new JButton("<");
        JButton nextButton = new JButton(">");

        monthLabel = new JLabel("", SwingConstants.CENTER);
        monthLabel.setFont(new Font("Arial", Font.BOLD, 22));
        monthLabel.setForeground(DARK_PURPLE);

        navigation.add(previousButton, BorderLayout.WEST);
        navigation.add(monthLabel, BorderLayout.CENTER);
        navigation.add(nextButton, BorderLayout.EAST);

        content.add(navigation, BorderLayout.NORTH);

        // Calendar grid
        calendarPanel = new JPanel(new GridLayout(0, 7, 5, 5));
        calendarPanel.setBackground(BACKGROUND);

        content.add(calendarPanel, BorderLayout.CENTER);

        // Assignment display
        assignmentArea = new JTextArea(5, 20);
        assignmentArea.setEditable(false);
        assignmentArea.setFont(new Font("Arial", Font.PLAIN, 14));
        assignmentArea.setLineWrap(true);
        assignmentArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(assignmentArea);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Assignments Due")
        );

        content.add(scrollPane, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);

        // Button actions
        previousButton.addActionListener(e -> {
            currentMonth = currentMonth.minusMonths(1);
            selectedDate = currentMonth.atDay(1);
            updateCalendar();
        });

        nextButton.addActionListener(e -> {
            currentMonth = currentMonth.plusMonths(1);
            selectedDate = currentMonth.atDay(1);
            updateCalendar();
        });

        updateCalendar();
    }

    // Display the selected month
    private void updateCalendar() {

        calendarPanel.removeAll();

        monthLabel.setText(
            currentMonth.getMonth() + " " + currentMonth.getYear()
        );

        String[] weekdays = {
            "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"
        };

        // Display weekday headings
        for (String day : weekdays) {

            JLabel label = new JLabel(day, SwingConstants.CENTER);

            label.setOpaque(true);
            label.setBackground(DARK_PURPLE);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 14));

            calendarPanel.add(label);
        }

        // Find the starting day of the month
        LocalDate firstDay = currentMonth.atDay(1);

        int startDay = firstDay.getDayOfWeek().getValue() % 7;

        // Add empty spaces before the first day
        for (int i = 0; i < startDay; i++) {
            calendarPanel.add(new JLabel(""));
        }

        // Create a button for each date
        for (int day = 1; day <= currentMonth.lengthOfMonth(); day++) {

            LocalDate date = currentMonth.atDay(day);

            JButton dayButton = new JButton(String.valueOf(day));

            dayButton.setBackground(Color.WHITE);
            dayButton.setForeground(DARK_PURPLE);
            dayButton.setFont(new Font("Arial", Font.BOLD, 14));
            dayButton.setFocusPainted(false);
            dayButton.setOpaque(true);

            // Mark dates that have assignments
            if (deadlines.containsKey(date)) {
                dayButton.setText(day + " *");
                dayButton.setBackground(new Color(220, 205, 250));
            }

            // Highlight the selected date
            if (date.equals(selectedDate)) {
                dayButton.setBackground(PURPLE);
                dayButton.setForeground(Color.WHITE);
            }

            dayButton.addActionListener(e -> {
                selectedDate = date;
                updateCalendar();
            });

            calendarPanel.add(dayButton);
        }

        calendarPanel.revalidate();
        calendarPanel.repaint();

        showAssignments(selectedDate);
    }

    // Display assignments for the selected date
    private void showAssignments(LocalDate date) {

        assignmentArea.setText("Selected Date: " + date + "\n\n");

        ArrayList<String> assignments = deadlines.get(date);

        if (assignments == null || assignments.isEmpty()) {

            assignmentArea.append("No assignments due on this date.");

        } else {

            for (String assignment : assignments) {
                assignmentArea.append("- " + assignment + "\n");
            }
        }
    }

    // Add an assignment deadline
    public void addDeadline(LocalDate date, String assignmentName) {

        if (!deadlines.containsKey(date)) {
            deadlines.put(date, new ArrayList<>());
        }

        deadlines.get(date).add(assignmentName);

        updateCalendar();
    }

    // Clear deadlines before refreshing shared data
    public void clearDeadlines() {

        deadlines.clear();

        updateCalendar();
    }
}