import javax.swing.*;
import java.awt.*;

public class FazaTrack extends JFrame {

    // FazaTrack color theme
    private final Color PURPLE = new Color(121, 80, 197);
    private final Color DARK_PURPLE = new Color(48, 38, 93);
    private final Color BACKGROUND = new Color(245, 241, 252);

    // Navigation variables
    private CardLayout cardLayout;
    private JPanel pages;

    // Application pages
    private HomePage homePage;
    private CalendarPage calendarPage;

    public FazaTrack() {

        // Main application window
        setTitle("FazaTrack - Student Tracker System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create navigation sidebar
        JPanel sidebar = new JPanel(new BorderLayout(10, 10));
        sidebar.setBackground(DARK_PURPLE);
        sidebar.setPreferredSize(new Dimension(190, 0));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        // Sidebar title
        JLabel logo = new JLabel(
            "FazaTrack", SwingConstants.CENTER
        );

        logo.setFont(new Font("Monospaced", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);

        sidebar.add(logo, BorderLayout.NORTH);

        // Navigation buttons
        JPanel navigation = new JPanel(new GridLayout(4, 1, 10, 10));
        navigation.setBackground(DARK_PURPLE);

        JButton homeButton = createButton("Home");
        JButton coursesButton = createButton("Courses");
        JButton assignmentsButton = createButton("Assignments");
        JButton calendarButton = createButton("Calendar");

        navigation.add(homeButton);
        navigation.add(coursesButton);
        navigation.add(assignmentsButton);
        navigation.add(calendarButton);

        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBackground(DARK_PURPLE);
        menuPanel.add(navigation, BorderLayout.NORTH);

        sidebar.add(menuPanel, BorderLayout.CENTER);

        // Sidebar footer
        JLabel footer = new JLabel(
            "Student Tracker", SwingConstants.CENTER
        );

        footer.setForeground(Color.WHITE);
        sidebar.add(footer, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);

        // Create CardLayout for switching pages
        cardLayout = new CardLayout();
        pages = new JPanel(cardLayout);

        // Initialize application pages
        homePage = new HomePage();
        calendarPage = new CalendarPage();

        // Add pages to CardLayout
        pages.add(homePage, "Home");
        pages.add(calendarPage, "Calendar");

        // Temporary pages until integration
        pages.add(createPlaceholder("Courses"), "Courses");
        pages.add(createPlaceholder("Assignments"), "Assignments");

        add(pages, BorderLayout.CENTER);

        // Navigation button actions
        homeButton.addActionListener(e -> {
            cardLayout.show(pages, "Home");
        });

        coursesButton.addActionListener(e -> {
            cardLayout.show(pages, "Courses");
        });

        assignmentsButton.addActionListener(e -> {
            cardLayout.show(pages, "Assignments");
        });

        calendarButton.addActionListener(e -> {
            cardLayout.show(pages, "Calendar");
        });

        // Display homepage when application starts
        cardLayout.show(pages, "Home");
    }

    // Create a navigation button
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(PURPLE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);

        button.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        return button;
    }

    // Create temporary pages
    private JPanel createPlaceholder(String title) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        JLabel label = new JLabel(
            title + " Page - Coming Soon",
            SwingConstants.CENTER
        );

        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(DARK_PURPLE);

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            FazaTrack app = new FazaTrack();
            app.setVisible(true);
        });
    }
}