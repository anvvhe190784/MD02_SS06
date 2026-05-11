package org.example;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] licensePlates = new String[100];
        int count = 0;
        String plateRegex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";
        int choice;

        do {
            System.out.println("\n******************* QUẢN LÝ BIỂN SỐ XE *******************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng xe muốn thêm: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập biển số thứ " + (count + 1) + " (VD: 30F-123.45): ");
                        String plate = sc.nextLine().trim();
                        if (Pattern.matches(plateRegex, plate)) {
                            licensePlates[count] = plate;
                            count++;
                        } else {
                            System.out.println("Định dạng không hợp lệ!");
                            i--;
                        }
                    }
                    break;
                case 2:
                    System.out.println("Danh sách biển số xe:");
                    for (int i = 0; i < count; i++) {
                        System.out.println(licensePlates[i]);
                    }
                    break;
                case 3:
                    System.out.print("Nhập biển số cần tìm: ");
                    String search = sc.nextLine().trim();
                    boolean foundExact = false;
                    for (int i = 0; i < count; i++) {
                        if (licensePlates[i].equals(search)) {
                            System.out.println("Tìm thấy tại vị trí: " + (i + 1));
                            foundExact = true;
                            break;
                        }
                    }
                    if (!foundExact) System.out.println("Không tìm thấy!");
                    break;
                case 4:
                    System.out.print("Nhập mã tỉnh (2 số đầu): ");
                    String province = sc.nextLine().trim();
                    boolean foundProvince = false;
                    for (int i = 0; i < count; i++) {
                        if (licensePlates[i].startsWith(province)) {
                            System.out.println(licensePlates[i]);
                            foundProvince = true;
                        }
                    }
                    if (!foundProvince) System.out.println("Không có biển số thuộc tỉnh này.");
                    break;
                case 5:
                    for (int i = 0; i < count - 1; i++) {
                        for (int j = i + 1; j < count; j++) {
                            if (licensePlates[i].compareTo(licensePlates[j]) > 0) {
                                String temp = licensePlates[i];
                                licensePlates[i] = licensePlates[j];
                                licensePlates[j] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp tăng dần.");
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