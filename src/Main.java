import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<Drink> menu = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            showMenu();

            choice = inputInt("Nhập lựa chọn: ");

            switch (choice) {

                case 1:
                    addDrink();
                    break;

                case 2:
                    displayMenu();
                    break;

                case 3:
                    applyPromotion();
                    break;

                case 4:
                    deleteDrink();
                    break;

                case 5:
                    statistics();
                    break;

                case 6:
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    // MENU
    public static void showMenu() {

        System.out.println("\n========= COFFEE SHOP PRO =========");
        System.out.println("1. Thêm món vào menu");
        System.out.println("2. Hiển thị menu");
        System.out.println("3. Áp dụng giảm giá");
        System.out.println("4. Xóa món");
        System.out.println("5. Thống kê giá trung bình");
        System.out.println("6. Thoát");
    }

    // ADD DRINK
    public static void addDrink() {

        System.out.println("\n1. Coffee");
        System.out.println("2. Fruit Tea");

        int type = inputInt("Chọn loại: ");

        String id = inputString("Nhập ID: ");
        String name = inputString("Nhập tên món: ");
        double price = inputDouble("Nhập giá: ");

        switch (type) {

            case 1:

                Coffee coffee = new Coffee(
                        id,
                        name,
                        price
                );

                menu.add(coffee);

                System.out.println("Đã thêm Coffee!");
                break;

            case 2:

                FruitTea fruitTea = new FruitTea(
                        id,
                        name,
                        price
                );

                menu.add(fruitTea);

                System.out.println("Đã thêm Fruit Tea!");
                break;

            default:
                System.out.println("Loại không hợp lệ!");
        }
    }

    // DISPLAY MENU
    public static void displayMenu() {

        if (menu.isEmpty()) {

            System.out.println("Menu đang rỗng!");
            return;
        }

        System.out.println("\n========= MENU ĐỒ UỐNG =========");

        for (Drink drink : menu) {

            drink.displayInfo();

            System.out.println("------------------------");
        }
    }

    // APPLY PROMOTION
    public static void applyPromotion() {

        if (menu.isEmpty()) {

            System.out.println("Menu đang rỗng!");
            return;
        }

        double percent = inputDouble(
                "Nhập phần trăm giảm giá: "
        );

        for (Drink drink : menu) {

            // Interface
            drink.applyDiscount(percent);
        }

        System.out.println("Áp dụng giảm giá thành công!");
    }

    // DELETE
    public static void deleteDrink() {

        String id = inputString("Nhập ID món cần xóa: ");

        Drink found = findById(id);

        if (found == null) {

            System.out.println("Không tìm thấy món!");
            return;
        }

        menu.remove(found);

        System.out.println("Xóa món thành công!");
    }

    // FIND BY ID
    public static Drink findById(String id) {

        for (Drink drink : menu) {

            if (drink.getId().equalsIgnoreCase(id)) {

                return drink;
            }
        }

        return null;
    }

    // STATISTICS
    public static void statistics() {

        if (menu.isEmpty()) {

            System.out.println("Menu đang rỗng!");
            return;
        }

        double total = 0;

        for (Drink drink : menu) {

            total += drink.getPrice();
        }

        double average = total / menu.size();

        System.out.println(
                "Giá trung bình các món: " + average
        );
    }

    // INPUT STRING
    public static String inputString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    // INPUT INT
    public static int inputInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    // INPUT DOUBLE
    public static double inputDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số!");
            }
        }
    }
}