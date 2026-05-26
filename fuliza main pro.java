import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.NumberFormat;
import java.util.Random;

public class FulizaBoostApp extends JFrame {

    private final JComboBox<String> limitBox;
    private final JLabel feeLabel;
    private final JLabel selectedLabel;
    private final JTextArea activityArea;
    private final JTextArea chatArea;
    private final JTextField chatInput;
    private final JTextField phoneField;
    private final JTextField idField;

    private final int[] limits = {
            3000,5000,10000,15000,20000,
            30000,40000,50000,60000,70000
    };

    private final int[] fees = {
            149,199,299,499,999,
            3549,5549,7549,8549,10549
    };

    private final String[] names = {
            "Brian M.","James D.","Lopnnah E.","Mark V.","Maclas R.",
            "Winnie N.","John T.","Joy H.","Risper B.","Salome M.",
            "Mercy W.","Kevin M.","Janet N.","Faith W.","James O.",
            "Linet K.","Samuel M.","Eric F.","Diana N.","Kelvin K.",
            "Sharon W.","Purity N.","Dennis K.","Naomi W.","Peter M.",
            "Ann W.","Cliff O.","Victor K.","Esther N.","Irene W.",
            "Fred M.","Paul O.","Lucy N.","Carol W.","Benard K.",
            "George M.","Caren N.","Felix O.","Mildred W.","Nick M.",
            "Steve O.","Brenda K.","Alex N.","Edwin M.","Tabby W.",
            "Sheila N.","Chris O.","Joan K.","Mike M.","Betty W.",
            "David K.","Priscah N.","Collins M.","Ruth W.","Dennis O.",
            "Gladys K.","Martin N.","Hellen M.","Tony W.","Victor O.",
            "Judith K.","Leonard N.","Merceline M.","Oscar W.","Kelvin O.",
            "Phoebe K.","Ian N.","Yvonne M.","Benson W.","Dan O.",
            "Lucy K.","Arnold N.","Beatrice M.","Brian W.","Charles O.",
            "Edna K.","Evans N.","Faith M.","Gideon W.","Henry O.",
            "Ivy K.","Jackline N.","Kelly M.","Lawrence W.","Maurice O.",
            "Nancy K.","Oliver N.","Patricia M.","Quincy W.","Robert O.",
            "Susan K.","Timothy N.","Unity M.","Vincent W.","Walter O.",
            "Yvette K.","Zack N.","Angela M.","Brayan W.","Cynthia O."
    };

    private final Random random = new Random();

    public FulizaBoostApp() {

        setTitle("Fuliza Limit Boost");
        setSize(950, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel();
        main.setBackground(new Color(240, 253, 244));
        main.setLayout(new BorderLayout(15,15));
        main.setBorder(new EmptyBorder(20,20,20,20));

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(240,253,244));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("FULIZA LIMIT BOOST");
        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setForeground(new Color(5,150,105));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Increase your Fuliza limit instantly");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);

        // CENTER
        JPanel center = new JPanel(new GridLayout(1,2,15,15));
        center.setBackground(new Color(240,253,244));

        // LEFT PANEL
        JPanel left = new JPanel();
        left.setLayout(new BorderLayout(10,10));
        left.setBackground(Color.WHITE);
        left.setBorder(new EmptyBorder(20,20,20,20));

        JLabel liveTitle = new JLabel("Live Activity");
        liveTitle.setFont(new Font("Arial", Font.BOLD, 22));

        activityArea = new JTextArea();
        activityArea.setEditable(false);
        activityArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane activityScroll = new JScrollPane(activityArea);

        left.add(liveTitle, BorderLayout.NORTH);
        left.add(activityScroll, BorderLayout.CENTER);

        // RIGHT PANEL
        JPanel right = new JPanel();
        right.setBackground(Color.WHITE);
        right.setLayout(new BorderLayout(10,10));
        right.setBorder(new EmptyBorder(20,20,20,20));

        JLabel chatTitle = new JLabel("Chat With Zuri");
        chatTitle.setFont(new Font("Arial", Font.BOLD, 22));

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.append("Zuri: Hello 👋 Welcome to Fuliza Boost.\n\n");

        JScrollPane chatScroll = new JScrollPane(chatArea);

        JPanel chatBottom = new JPanel(new BorderLayout(10,10));

        chatInput = new JTextField();

        JButton sendBtn = new JButton("Send");
        sendBtn.setBackground(new Color(5,150,105));
        sendBtn.setForeground(Color.WHITE);

        sendBtn.addActionListener(this::sendMessage);

        chatBottom.add(chatInput, BorderLayout.CENTER);
        chatBottom.add(sendBtn, BorderLayout.EAST);

        right.add(chatTitle, BorderLayout.NORTH);
        right.add(chatScroll, BorderLayout.CENTER);
        right.add(chatBottom, BorderLayout.SOUTH);

        center.add(left);
        center.add(right);

        // BOTTOM PANEL
        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(20,20,20,20));
        bottom.setLayout(new GridLayout(8,1,10,10));

        JLabel limitLabel = new JLabel("Select Fuliza Limit");
        limitLabel.setFont(new Font("Arial", Font.BOLD, 20));

        String[] options = {
                "3000","5000","10000","15000","20000",
                "30000","40000","50000","60000","70000"
        };

        limitBox = new JComboBox<>(options);

        selectedLabel = new JLabel("Selected: Ksh 20,000");
        selectedLabel.setFont(new Font("Arial", Font.BOLD, 18));
        selectedLabel.setForeground(new Color(5,150,105));

        feeLabel = new JLabel("Fee: Ksh 999");
        feeLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        limitBox.addActionListener(e -> updateSelection());

        idField = new JTextField();
        idField.setBorder(BorderFactory.createTitledBorder("ID Number"));

        phoneField = new JTextField();
        phoneField.setBorder(BorderFactory.createTitledBorder("Phone Number"));

        JButton payBtn = new JButton("PAY NOW");
        payBtn.setBackground(new Color(5,150,105));
        payBtn.setForeground(Color.WHITE);
        payBtn.setFont(new Font("Arial", Font.BOLD, 18));

        payBtn.addActionListener(e -> processPayment());

        bottom.add(limitLabel);
        bottom.add(limitBox);
        bottom.add(selectedLabel);
        bottom.add(feeLabel);
        bottom.add(idField);
        bottom.add(phoneField);
        bottom.add(payBtn);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        add(main);

        startLiveActivity();
    }

    private void updateSelection() {

        int index = limitBox.getSelectedIndex();

        selectedLabel.setText(
                "Selected: Ksh " + format(limits[index])
        );

        feeLabel.setText(
                "Fee: Ksh " + format(fees[index])
        );
    }

    private void processPayment() {

        String phone = phoneField.getText().trim();

        if(!phone.matches("07\\d{8}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Safaricom number",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "📲 STK Push Sent Successfully to " + phone +
                        "\n\nComplete payment on your phone.",
                "Payment",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void sendMessage(ActionEvent e) {

        String message = chatInput.getText().trim();

        if(message.isEmpty()) return;

        chatArea.append("You: " + message + "\n");

        String response = "Your request is being processed.";

        String lower = message.toLowerCase();

        if(lower.contains("hello") || lower.contains("hi")) {
            response = "Hello 👋 How can I assist you?";
        }
        else if(lower.contains("limit")) {
            response = "Choose your preferred Fuliza package.";
        }
        else if(lower.contains("payment")) {
            response = "Payments are processed via M-Pesa.";
        }
        else if(lower.contains("how long")) {
            response = "Most activations take 1 to 2 minutes.";
        }

        chatArea.append("Zuri: " + response + "\n\n");

        chatInput.setText("");
    }

    private void startLiveActivity() {

        Timer timer = new Timer(7000, e -> {

            int amount = limits[random.nextInt(limits.length)];

            String name = names[random.nextInt(names.length)];

            String text =
                    name + " approved for Ksh " +
                            format(amount) + "\n";

            activityArea.insert(text,0);

            if(activityArea.getText().length() > 1500) {
                activityArea.setText(
                        activityArea.getText().substring(0,1200)
                );
            }

        });

        timer.start();
    }

    private String format(int n) {

        return NumberFormat.getInstance().format(n);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new FulizaBoostApp().setVisible(true);

        });
    }
}