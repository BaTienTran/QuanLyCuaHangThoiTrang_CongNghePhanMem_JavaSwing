/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

/**
 *
 * @author DUY
 */
public class CheckPrice {
    public static Boolean check(String min, String max) {
        try {
            long longMin = Long.parseLong(min);
            long longMax = Long.parseLong(max);

            // Kiểm tra nếu min lớn hơn max
            if (longMin > longMax) {
                return false;
            }
        } catch (NumberFormatException e) {
            // Trường hợp không thể chuyển đổi chuỗi thành số, trả về false
            e.printStackTrace();
            return false;
        }

        // Trả về true nếu tất cả kiểm tra đều hợp lệ hoặc nếu không cần kiểm tra
        return true;
    }
    
    public static boolean checkNull(String value) {
        if (value == null || value.isEmpty()) {
            return false;  // Trả về false nếu value là null hoặc chuỗi rỗng
        }
        try {
            Long.parseLong(value);  // Kiểm tra xem value có thể chuyển thành số không
            return true;  // Trả về true nếu chuyển đổi thành công
        } catch (NumberFormatException e) {
            return false;  // Trả về false nếu không thể chuyển đổi thành số
        }
    }
    
    public static boolean isNumeric(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
