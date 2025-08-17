import service.ProductService;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        ProductService service = new ProductService();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== inventory Management ===");
            System.out.println("1. Mahsulot qo‘shish");
            System.out.println("2. Barcha mahsulotlar");
            System.out.println("3. Mahsulot miqdorini o‘zgartirish");
            System.out.println("4. Mahsulotni o‘chirish");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");
            choice = sc.nextInt();

            switch (choice){
                case 1 -> {
                    System.out.println("ID: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Nomi: "); String name = sc.nextLine();
                    System.out.println("Narxi: "); double price = sc.nextDouble();
                    System.out.println("Miqdori: "); int qty = sc.nextInt();
                    service.createProduct(id, name, price ,qty);
                    System.out.println("✅ Mahsulot qo'shildi");
                }
                case 2 -> service.listProduct().forEach(System.out::println);
                case 3 -> {
                    System.out.println("Mahsulot ID:"); int id = sc.nextInt();
                    System.out.println("Yangi miqdor: "); int qty = sc.nextInt();
                    if (service.updateProductQuantity(id,qty))
                        System.out.println("✅ Yangilandi");
                    else
                        System.out.println("❌ Topilmadi");
                }
                case 4 -> {
                    System.out.println("Mahsulot ID:"); int id = sc.nextInt();
                    if(service.deleteProduct(id))
                        System.out.println("🗑️ O‘chirildi");
                    else
                        System.out.println("❌ Topilmadi");
                }
                case 0 -> System.out.println("Chiqildi");
                default -> System.out.println("Noto'g'ri tanlov");
            }

        } while (choice !=0);
    }


}