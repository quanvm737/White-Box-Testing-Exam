package com.swtexam;

/**
 * OrderService – tính tổng tiền đơn hàng (sau giảm giá + phí ship).
 *
 * Quy tắc nghiệp vụ:
 *   1. subtotal <= 0  → trả về -1 (đơn hàng không hợp lệ)
 *   2. Thành viên (isMember = true) được chiết khấu theo bậc:
 *        subtotal >= 1_000_000 → giảm 20%
 *        subtotal >= 500_000   → giảm 10%
 *        còn lại               → giảm  5%
 *   3. Voucher "SALE20" cộng thêm 20% chiết khấu; nhưng tổng chiết khấu
 *      không vượt quá 30% subtotal.
 *   4. Phí ship mặc định: 30_000 đ.
 *      Miễn phí ship nếu afterDiscount >= 500_000.
 *      Voucher "FREESHIP" cũng miễn phí ship (ưu tiên sau rule 4).
 *   5. Trả về: afterDiscount + shipping.
 */
public class OrderService {

    static final double SHIP_FEE            = 30_000;
    static final double FREE_SHIP_THRESHOLD = 500_000;

    /**
     * Tính tổng tiền thanh toán.
     *
     * @param subtotal    Tổng tiền hàng (trước giảm giá), đơn vị VNĐ
     * @param isMember    true nếu khách là thành viên
     * @param voucherCode Mã voucher ("SALE20", "FREESHIP", hoặc null/rỗng)
     * @return Tổng tiền thanh toán, hoặc -1 nếu subtotal không hợp lệ
     */
    public static double calculateTotal(double subtotal,
                                        boolean isMember,
                                        String voucherCode) {
        if (subtotal <= 0) {                                    // D1
            return -1;
        }

        double discount = 0;

        if (isMember) {                                         // D2
            if (subtotal >= 1_000_000) {                        // D3
                discount = subtotal * 0.20;
            } else if (subtotal >= 500_000) {                   // D4
                discount = subtotal * 0.10;
            } else {
                discount = subtotal * 0.05;
            }
        }

        if ("SALE20".equals(voucherCode)) {                     // D5
            discount += subtotal * 0.20;
            if (discount > subtotal * 0.30) {                   // D6
                discount = subtotal * 0.30;
            }
        }

        double afterDiscount = subtotal - discount;
        double shipping = SHIP_FEE;

        if (afterDiscount >= FREE_SHIP_THRESHOLD) {             // D7
            shipping = 0;
        }
        if ("FREESHIP".equals(voucherCode)) {                   // D8
            shipping = 0;
        }

        return afterDiscount + shipping;
    }
}
