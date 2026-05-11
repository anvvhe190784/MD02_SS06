package org.example;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fullName = "", email = "", phone = "", password = "";
        int choice;

        do {
            System.out.println("\n******************* QUẢN LÝ NGƯỜI DÙNG *******************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập họ tên: ");
                    fullName = sc.nextLine();
                    System.out.print("Nhập email: ");
                    email = sc.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    phone = sc.nextLine();
                    System.out.print("Nhập mật khẩu: ");
                    password = sc.nextLine();
                    break;
                case 2:
                    String[] words = fullName.trim().toLowerCase().split("\\s+");
                    StringBuilder sb = new StringBuilder();
                    for (String word : words) {
                        if (!word.isEmpty()) {
                            sb.append(Character.toUpperCase(word.charAt(0)))
                                    .append(word.substring(1))
                                    .append(" ");
                        }
                    }
                    fullName = sb.toString().trim();
                    System.out.println("Họ tên sau chuẩn hóa: " + fullName);
                    break;
                case 3:
                    String emailRegex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
                    if (Pattern.matches(emailRegex, email)) {
                        System.out.println("Email hợp lệ");
                    } else {
                        System.out.println("Email không hợp lệ");
                    }
                    break;
                case 4:
                    String phoneRegex = "^(03|05|07|08|09|01[2689])([0-9]{8})$";
                    if (Pattern.matches(phoneRegex, phone)) {
                        System.out.println("Số điện thoại hợp lệ");
                    } else {
                        System.out.println("Số điện thoại không hợp lệ");
                    }
                    break;
                case 5:
                    String passRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%!^&+=])(?=\\S+$).{8,}$";
                    if (Pattern.matches(passRegex, password)) {
                        System.out.println("Mật khẩu hợp lệ");
                    } else {
                        System.out.println("Mật khẩu không hợp lệ");
                    }
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 6);
        sc.close();
    }
}