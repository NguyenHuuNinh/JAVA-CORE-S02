package vn.edu.rikkei.session02.ex07;

import java.util.Scanner;

public class DigitalStorePosApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        double subtotal = 0.0;
        double discountRate = 0.0;
        String discountName = "Chiết khấu (0%)";
        final double VAT_RATE = 0.08;

        do {
            System.out.println("\n=========================================================");
            System.out.println("     HỆ THỐNG POS RIKKEI DIGITAL STORE - CA LÀM VIỆC     ");
            System.out.println("=========================================================");
            System.out.println("1. Thêm mặt hàng  |  2. Áp dụng chiết khấu  |  3. Xem tạm tính");
            System.out.println("4. In hóa đơn chốt|  5. Kết thúc ca làm việc");
            System.out.print("Chọn chức năng (1-5): ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Xử lý trôi lệnh Enter sau khi nhập số

            switch (choice) {
                case 1:
                    System.out.print("Nhập đơn giá sản phẩm (VNĐ): ");
                    double price = scanner.nextDouble();
                    System.out.print("Nhập số lượng: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine(); // Xử lý trôi lệnh

                    // Sử dụng vòng lặp for để cộng dồn N sản phẩm (Theo đúng yêu cầu đề bài)
                    for (int i = 1; i <= quantity; i++) {
                        subtotal += price;
                    }
                    System.out.printf("=> Đã thêm vào giỏ. Tổng tạm tính: %,.2f VNĐ\n", subtotal);
                    break;

                case 2:
                    System.out.print("Nhập hạng thành viên (1-VIP: 10%, 2-Thân thiết: 5%, 3-Thường: 0%): ");
                    int rank = scanner.nextInt();
                    scanner.nextLine();

                    switch (rank) {
                        case 1:
                            discountRate = 0.10;
                            discountName = "Chiết khấu VIP (10%)";
                            System.out.println("=> Đã áp dụng mức chiết khấu VIP (10%).");
                            break;
                        case 2:
                            discountRate = 0.05;
                            discountName = "Chiết khấu TT (5%)";
                            System.out.println("=> Đã áp dụng mức chiết khấu Thân thiết (5%).");
                            break;
                        case 3:
                            discountRate = 0.0;
                            discountName = "Chiết khấu (0%)";
                            System.out.println("=> Không áp dụng chiết khấu (0%).");
                            break;
                        default:
                            System.out.println("=> Hạng không hợp lệ. Khôi phục chiết khấu mặc định 0%.");
                            discountRate = 0.0;
                            discountName = "Chiết khấu (0%)";
                            break;
                    }
                    break;

                case 3:
                    if (subtotal == 0) {
                        System.out.println("=> Giỏ hàng trống!");
                    } else {
                        double tempDiscount = subtotal * discountRate;
                        double tempVat = (subtotal - tempDiscount) * VAT_RATE;
                        double tempTotal = subtotal - tempDiscount + tempVat;

                        System.out.println("\n--- XEM TẠM TÍNH ---");
                        System.out.printf("Tiền hàng hóa            : %,15.2f VNĐ\n", subtotal);
                        System.out.printf("%-25s: -%,14.2f VNĐ\n", discountName, tempDiscount);
                        System.out.printf("Thuế VAT (8%%)            : +%,14.2f VNĐ\n", tempVat);
                        System.out.printf("Tổng thanh toán dự kiến  : %,15.2f VNĐ\n", tempTotal);
                    }
                    break;

                case 4:
                    if (subtotal == 0) {
                        System.out.println("=> LỖI: Giỏ hàng trống! Vui lòng thêm mặt hàng trước khi chốt đơn.");
                        break;
                    }

                    double finalDiscount = subtotal * discountRate;
                    double finalVat = (subtotal - finalDiscount) * VAT_RATE;
                    double totalAmount = subtotal - finalDiscount + finalVat;


                    String gift;
                    if (totalAmount > 5000000) {
                        gift = "Tai nghe không dây";
                    } else {
                        gift = "Voucher 50K";
                    }

                    System.out.println("\n+==============================================+");
                    System.out.println("|       HÓA ĐƠN THANH TOÁN RIKKEI DIGITAL      |");
                    System.out.println("+==============================================+");
                    System.out.printf("| %-26s %,15.2f VNĐ |\n", "Tiền hàng hóa (Subtotal):", subtotal);
                    System.out.printf("| %-26s -%,14.2f VNĐ |\n", discountName + ":", finalDiscount);
                    System.out.printf("| %-26s +%,14.2f VNĐ |\n", "Thuế VAT (8%):", finalVat);
                    System.out.println("|----------------------------------------------|");
                    System.out.printf("| %-26s %,15.2f VNĐ |\n", "TỔNG THANH TOÁN:", totalAmount);
                    System.out.printf("| %-26s %19s |\n", "Quà tặng tri ân:", gift);
                    System.out.println("+==============================================+");
                    
                    subtotal = 0.0;
                    discountRate = 0.0;
                    discountName = "Chiết khấu (0%)";
                    System.out.println("=> Đã xuất hóa đơn và làm mới giỏ hàng cho khách tiếp theo.");
                    break;

                case 5:
                    System.out.println("=> Đang đóng hệ thống POS... Kết thúc ca làm việc. Hẹn gặp lại!");
                    break;

                default:
                    System.out.println("=> Chức năng không tồn tại. Vui lòng chọn lại (1-5).");
            }
        } while (choice != 5); // Vòng lặp chỉ dừng khi thu ngân chọn 5

        scanner.close();
    }
}
