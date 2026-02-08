import java.util.Scanner;

public class Task_2 {
    public static class Walls {
        String Flavor;
        int NoOfScoops;
        String ConeType;

        // Making these constants static final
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

        public void printOrder() {
            System.out.println("--- Current Order Summary ---");
            System.out.println("Flavor: " + Flavor);
            System.out.println("Scoops: " + NoOfScoops);
            System.out.println("Cone Type: " + ConeType);
            System.out.println("---------------------------");
        }

        // Static methods to print options
        public static void printFlavors() {
            System.out.println("Choices: chocolate, vanilla, strawberry, mango, tutti fruiti, almond crunch, coffee");
        }

        public static void printConeTypes() {
            System.out.println("Sugar, waffle");
        }
    }

    public static void main(String[] args) {
        final Walls serving = new Walls();  // make the Walls object final
        final Scanner input = new Scanner(System.in);  // scanner can be final

        int choice;
        int n;
        String flavor = serving.Flavor;
        int scoop = serving.NoOfScoops;
        String cone = serving.ConeType;
        int Total;

        do {
            System.out.println("------Welcome to the WALLS Ice Delights------");
            System.out.println("Choose one of the following options");
            System.out.println(" 1) I want to order a Classic 1 scoop Vanilla delight on Sugar cone. ");
            System.out.println(" 2) I would like to order manually. ");
            System.out.println(" 3) Checkout.");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nA person who values Classics, Great choice :) ");
                    serving.printOrder();
                    break;

                case 2:
                    System.out.println("Welcome to the world of creamy delights with endless possibilities");
                    do {
                        System.out.println("1.  ---Flavours---");
                        System.out.println("2.  ---Cone Type---");
                        System.out.println("3.  ---Number of Scoops---");
                        System.out.println("4.  ---Main Menu---");
                        n = input.nextInt();

                        switch (n) {
                            case 1:
                                Walls.printFlavors();
                                flavor = input.next();
                                serving.setFlavor(flavor);
                                System.out.println("Flavor set to: " + flavor);
                                break;

                            case 2:
                                Walls.printConeTypes();
                                cone = input.next();
                                serving.setConeType(cone);
                                System.out.println("Cone set to: " + cone);
                                break;

                            case 3:
                                System.out.println("Up to you (Go Wild)");
                                scoop = input.nextInt();
                                serving.setNoOfScoops(scoop);
                                System.out.println("Scoops set to: " + scoop);
                                break;

                            case 4:
                                break;
                        }
                    } while (n != 4);
                    serving.printOrder();
                    break;

                case 3:
                    System.out.println("Get your Wallet ready ;) ");
                    System.out.println("Your Final Order: ");
                    serving.printOrder();
                    Total = serving.getPrice();
                    System.out.println("Total Price : Rs." + Total);
                    System.out.println("Thank You for ordering. Come again :) ");
                    break;
            }
        } while (choice != 3);

    }
}
