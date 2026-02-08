import javax.swing.*;
import java.awt.*;

public class WallsGUI {

    public static class Walls {
        String Flavor;
        int NoOfScoops;
        String ConeType;

        private static final String Flavors[] = {"chocolate","vanilla","strawberry","mango","tutti fruiti","almond crunch","coffee"};
        private static final String ConeTypes[] = {"sugar","waffle"};
        private static final int BASE_PRICE = 100;
        private static final int EXTRA_SCOOP_PRICE = 75;
        private static final int WAFFLE_CONE_PRICE = 40;

        public Walls() {
            this.Flavor = Flavors[1];  // vanilla
            this.NoOfScoops = 1;
            this.ConeType = ConeTypes[0]; // sugar
        }

        public void setConeType(String coneType) {
            ConeType = coneType;
        }

        public void setFlavor(String flavor) {
            Flavor = flavor;
        }

        public void setNoOfScoops(int noOfScoops) {
            NoOfScoops = noOfScoops;
        }

        public int getPrice() {
            int price = BASE_PRICE;
            int add = 0;
            if (NoOfScoops > 1) {
                for (int i = NoOfScoops; i > 1; i--) {
                    add += EXTRA_SCOOP_PRICE;
                }
            }
            price += add;

            if (ConeType.equals("waffle")) {
                price += WAFFLE_CONE_PRICE;
            }
            return price;
        }

        public String getSummary() {
            return "Flavor: " + Flavor + "\n" +
                    "Scoops: " + NoOfScoops + "\n" +
                    "Cone Type: " + ConeType + "\n";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Walls serving = new Walls();

            JFrame frame = new JFrame("WALLS Ice Delights");
            frame.setSize(500, 400);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(10, 10));

            // Title
            JLabel title = new JLabel("WALLS Ice Delights", SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 24));
            frame.add(title, BorderLayout.NORTH);

            // Center panel
            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(new GridLayout(4, 2, 10, 10));

            // Flavor
            JComboBox<String> flavorBox = new JComboBox<>(new String[]{
                    "chocolate","vanilla","strawberry","mango","tutti fruiti","almond crunch","coffee"
            });
            flavorBox.setSelectedItem(serving.Flavor);

            // Cone
            JComboBox<String> coneBox = new JComboBox<>(new String[]{"sugar", "waffle"});
            coneBox.setSelectedItem(serving.ConeType);

            // Scoops
            JSpinner scoopSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

            // Summary area
            JTextArea summaryArea = new JTextArea(5, 20);
            summaryArea.setEditable(false);
            summaryArea.setBorder(BorderFactory.createTitledBorder("Current Order"));

            // Buttons
            JButton updateBtn = new JButton("Update Order");
            JButton checkoutBtn = new JButton("Checkout");

            centerPanel.add(new JLabel("Select Flavor:"));
            centerPanel.add(flavorBox);

            centerPanel.add(new JLabel("Select Cone Type:"));
            centerPanel.add(coneBox);

            centerPanel.add(new JLabel("Number of Scoops:"));
            centerPanel.add(scoopSpinner);

            centerPanel.add(updateBtn);
            centerPanel.add(checkoutBtn);

            frame.add(centerPanel, BorderLayout.CENTER);
            frame.add(new JScrollPane(summaryArea), BorderLayout.SOUTH);

            // Refresh summary
            Runnable refreshSummary = () -> {
                summaryArea.setText(serving.getSummary() + "Total Price: Rs. " + serving.getPrice());
            };

            refreshSummary.run();

            // Button actions
            updateBtn.addActionListener(e -> {
                serving.setFlavor((String) flavorBox.getSelectedItem());
                serving.setConeType((String) coneBox.getSelectedItem());
                serving.setNoOfScoops((Integer) scoopSpinner.getValue());
                refreshSummary.run();
            });

            checkoutBtn.addActionListener(e -> {
                int total = serving.getPrice();
                JOptionPane.showMessageDialog(frame,
                        "Your Final Order:\n\n" + serving.getSummary() +
                                "\nTotal Price: Rs. " + total +
                                "\n\nThank you for ordering!",
                        "Checkout",
                        JOptionPane.INFORMATION_MESSAGE);
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
