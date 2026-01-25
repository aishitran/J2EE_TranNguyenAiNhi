import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);

        String menu = """
                ===== CHUONG TRINH QUAN LY SACH =====
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach
                3. Thay đoi sach
                4. Xuat thong tin sach
                5. Tim sach co chua chu "Lập trình"
                6. Lay sach toi da theo gia
                7. Tim kiem theo tac gia
                0. Thoat
                Chon chuc nang:
                """;

        int chon;
        do {
            System.out.print(menu);
            chon = x.nextInt();
            x.nextLine();

            switch (chon) {

                case 1 -> {
                    Book b = new Book();
                    b.input();
                    listBook.add(b);
                }

                case 2 -> {
                    System.out.print("Nhap ma sach can xoa: ");
                    int id = x.nextInt();
                    listBook.removeIf(b -> b.getId() == id);
                    System.out.println("Da xoa sach thanh cong");
                }

                case 3 -> {
                    System.out.print("Nhap ma sach can chinh sua: ");
                    int id = x.nextInt();
                    x.nextLine();

                    Book find = listBook.stream()
                            .filter(b -> b.getId() == id)
                            .findFirst()
                            .orElse(null);

                    if (find != null) {
                        find.input();
                    } else {
                        System.out.println("Du lieu loi. Khong tim thay sach !!");
                    }
                }

                case 4 -> {
                    System.out.println("=== DANH SACH ===");
                    listBook.forEach(Book::output);
                }

                case 5 -> {
                    List<Book> list5 = listBook.stream()
                            .filter(b -> b.getTitle()
                                    .toLowerCase()
                                    .contains("lap trinh"))
                            .toList();

                    list5.forEach(Book::output);
                }

                case 6 -> { //Filter n Limit
                    System.out.print("Nhap K: ");
                    int k = x.nextInt();
                    System.out.print("Nhap gia P: ");
                    double p = x.nextDouble();
                    x.nextLine(); // clear buffer

                    listBook.stream()
                            .filter(b -> b.getPrice() <= p)
                            .limit(k)
                            .forEach(Book::output);
                }

                case 7 -> {
                    System.out.print("Nhap danh sach tac gia: ");
                    String input = x.nextLine().toLowerCase();

                    Set<String> authorSet = Arrays.stream(input.split(","))
                                                .map(String::trim)
                                                .collect(Collectors.toSet());

                    listBook.stream()
                            .filter(b -> authorSet.contains(b.getAuthor().toLowerCase()))
                            .forEach(Book::output);
                }

                case 0 -> System.out.println("Thoat chuong tinh!");

                default -> System.out.println("Chuc nang khong hop le! Vui long thu lai....");
            }

        } while (chon != 0);
    }
}
