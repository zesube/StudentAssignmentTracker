import javax.swing.*;
import java.awt.*;

public class HomePage extends JPanel {

    // FazaTrack color theme
    private final Color PURPLE = new Color(121, 80, 197);
    private final Color DARK_PURPLE = new Color(48, 38, 93);
    private final Color BACKGROUND = new Color(245, 241, 252);

    // Dashboard variables
    private JLabel courseCount;
    private JLabel assignmentCount;
    private JLabel completedCount;
    private JProgressBar progressBar;

    public HomePage() {

        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(DARK_PURPLE);

        JLabel title = new JLabel("FazaTrack", SwingConstants.CENTER);
        title.setFont(new Font("Monospaced", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Student Tracker System", SwingConstants.CENTER
        );

        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));

        header.add(title);
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // Welcome message
        JLabel welcome = new JLabel("Welcome, Student!");
        welcome.setFont(new Font("Arial", Font.BOLD, 24));
        welcome.setForeground(DARK_PURPLE);

        // Main dashboard content
        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(BACKGROUND);

        content.add(welcome, BorderLayout.NORTH);

        // Dashboard cards
        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(BACKGROUND);

        courseCount = new JLabel("0");
        assignmentCount = new JLabel("0");
        completedCount = new JLabel("0");

        cards.add(createCard("Total Courses", courseCount));
        cards.add(createCard("Assignments", assignmentCount));
        cards.add(createCard("Completed", completedCount));

        content.add(cards, BorderLayout.CENTER);

        // Assignment progress
        JPanel progressPanel = new JPanel(new BorderLayout(10, 10));
        progressPanel.setBackground(Color.WHITE);
        progressPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel progressTitle = new JLabel("Assignment Progress");
        progressTitle.setFont(new Font("Arial", Font.BOLD, 18));
        progressTitle.setForeground(DARK_PURPLE);

        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setForeground(PURPLE);

        progressPanel.add(progressTitle, BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.CENTER);

        content.add(progressPanel, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);
    }

    // Create a dashboard card
    private JPanel createCard(String title, JLabel count) {

        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(PURPLE);
        card.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(Color.WHITE);

        count.setHorizontalAlignment(SwingConstants.CENTER);
        count.setFont(new Font("Arial", Font.BOLD, 32));
        count.setForeground(Color.WHITE);

        card.add(label);
        card.add(count);

        return card;
    }

    // Update dashboard information
    public void updateDashboard(int courses, int assignments,
                                int completed) {

        courseCount.setText(String.valueOf(courses));
        assignmentCount.setText(String.valueOf(assignments));
        completedCount.setText(String.valueOf(completed));

        int progress = 0;

        if (assignments > 0) {
            progress = (int) ((double) completed / assignments * 100);
        }

        progressBar.setValue(progress);
    }
}
