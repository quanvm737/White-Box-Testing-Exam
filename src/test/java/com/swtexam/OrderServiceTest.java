package com.swtexam;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ĐỀ KIỂM TRA THỰC HÀNH – Kiểm thử hộp trắng (White-Box Testing)
 * Môn: SWT302  |  Thời gian: 90 phút  |  Điểm: 10
 *
 * ──────────────────────────────────────────────────────────────────
 *  HƯỚNG DẪN
 *  • Đọc kỹ code OrderService.java trước khi bắt đầu.
 *  • Mỗi Task có TODO rõ ràng – chỉ được điền vào chỗ TODO, KHÔNG
 *    sửa code ngoài TODO.
 *  • Chạy mvn test để kiểm tra bài làm.
 *  • Để xem JaCoCo report: mvn test jacoco:report
 *    → mở target/site/jacoco/index.html
 *  • Để đo Mutation Score: mvn test org.pitest:pitest-maven:mutationCoverage
 *    → mở target/pit-reports/index.html
 *  • Để kiểm tra Task 4 (coverage threshold): mvn verify
 *    → BUILD SUCCESS nếu branch coverage >= 87.5%
 * ──────────────────────────────────────────────────────────────────
 */
@TestMethodOrder(MethodOrderer.DisplayName.class)
class OrderServiceTest {

    // ================================================================
    // TASK 1 – Statement Coverage  (2 điểm)
    // ================================================================
    /**
     * TASK 1 – Statement Coverage (2đ)
     *
     * Mục tiêu: Thiết kế test case sao cho mỗi câu lệnh (statement)
     * trong calculateTotal() được thực thi ít nhất 1 lần.
     *
     * Cyclomatic Complexity V(G) = 9  →  cần tối thiểu 9 đường đi độc lập.
     *
     * ĐIỀN VÀO: Viết đủ assert cho mỗi @Test (giá trị expected tính tay).
     * Không được thêm @Test mới trong Task này.
     */
    @Nested
    @DisplayName("Task 1 – Statement Coverage")
    class Task1_StatementCoverage {

        @Test
        @DisplayName("SC-01: subtotal <= 0 → trả -1")
        void sc01_invalidSubtotal() {
            // TODO: Gọi calculateTotal với subtotal = 0, không phải member, voucher = null
            // TODO: Dùng assertEquals để kiểm tra kết quả = -1.0
            // VÍ DỤ: assertEquals(-1.0, OrderService.calculateTotal(0, false, null));
            assertEquals(-1.0, OrderService.calculateTotal(0, false, null));
        }

        @Test
        @DisplayName("SC-02: không member, không voucher, dưới ngưỡng freeship")
        void sc02_noMemberNoVoucher() {
            // TODO: subtotal = 200_000, isMember = false, voucher = null
            // Kỳ vọng: 200_000 + 30_000 = 230_000
            // TODO: assertEquals(???, OrderService.calculateTotal(200_000, false, null));
            assertEquals(230_000.0, OrderService.calculateTotal(200_000, false, null));
        }

        @Test
        @DisplayName("SC-03: member, subtotal >= 1_000_000 (discount 20%)")
        void sc03_memberHighOrder() {
            // TODO: subtotal = 1_200_000, isMember = true, voucher = null
            // Chiết khấu: 1_200_000 * 0.20 = 240_000
            // afterDiscount = 960_000 >= 500_000 → ship = 0
            // Kỳ vọng: 960_000 + 0 = 960_000
            // TODO: assertEquals(???, OrderService.calculateTotal(1_200_000, true, null));
            assertEquals(960_000.0, OrderService.calculateTotal(1_200_000, true, null));
        }

        @Test
        @DisplayName("SC-04: member, 500_000 <= subtotal < 1_000_000 (discount 10%)")
        void sc04_memberMidOrder() {
            // TODO: subtotal = 600_000, isMember = true, voucher = null
            // Chiết khấu: 600_000 * 0.10 = 60_000
            // afterDiscount = 540_000 >= 500_000 → ship = 0
            // Kỳ vọng: 540_000 + 0 = 540_000
            // TODO: assertEquals(???, OrderService.calculateTotal(600_000, true, null));
            assertEquals(540_000.0, OrderService.calculateTotal(600_000, true, null));
        }

        @Test
        @DisplayName("SC-05: voucher SALE20, tổng discount chưa vượt cap 30%")
        void sc05_voucherSale20NoCap() {
            // TODO: subtotal = 300_000, isMember = false, voucher = "SALE20"
            // Chiết khấu: 0 + 300_000*0.20 = 60_000 (< 300_000*0.30 = 90_000 → không cap)
            // afterDiscount = 240_000 < 500_000 → ship = 30_000
            // Kỳ vọng: 240_000 + 30_000 = 270_000
            // TODO: assertEquals(???, OrderService.calculateTotal(300_000, false, "SALE20"));
            assertEquals(270_000.0, OrderService.calculateTotal(300_000, false, "SALE20"));
        }

        @Test
        @DisplayName("SC-06: voucher FREESHIP → ship = 0")
        void sc06_voucherFreeship() {
            // TODO: subtotal = 100_000, isMember = false, voucher = "FREESHIP"
            // Chiết khấu: 0
            // afterDiscount = 100_000 < 500_000 → ship bình thường = 30_000
            // Nhưng voucher FREESHIP → ship = 0
            // Kỳ vọng: 100_000 + 0 = 100_000
            // TODO: assertEquals(???, OrderService.calculateTotal(100_000, false, "FREESHIP"));
            assertEquals(100_000.0, OrderService.calculateTotal(100_000, false, "FREESHIP"));
        }
    }

    // ================================================================
    // TASK 2 – Branch Coverage  (3 điểm)
    // ================================================================
    /**
     * TASK 2 – Branch Coverage (3đ)
     *
     * Mục tiêu: Mỗi nhánh TRUE/FALSE của 8 điều kiện D1–D8 phải được
     * kiểm thử ít nhất 1 lần.
     *
     * Bảng nhánh cần phủ:
     *   D1 (subtotal<=0)  : TRUE, FALSE
     *   D2 (isMember)     : TRUE, FALSE
     *   D3 (>=1_000_000)  : TRUE, FALSE
     *   D4 (>=500_000)    : TRUE, FALSE
     *   D5 ("SALE20")     : TRUE, FALSE
     *   D6 (discount>30%) : TRUE, FALSE
     *   D7 (>=FREE_SHIP)  : TRUE, FALSE
     *   D8 ("FREESHIP")   : TRUE, FALSE
     *
     * ĐIỀN VÀO: Thêm giá trị đầu vào và assert cho mỗi @Test.
     */
    @Nested
    @DisplayName("Task 2 – Branch Coverage")
    class Task2_BranchCoverage {

        @Test
        @DisplayName("BC-01: D1=TRUE → return -1")
        void bc01_d1True() {
            // TODO: subtotal âm hoặc bằng 0 → D1 = TRUE
            // TODO: assertEquals(-1.0, OrderService.calculateTotal(???));
            assertEquals(-1.0, OrderService.calculateTotal(0, false, null));
        }

        @Test
        @DisplayName("BC-02: D1=FALSE, D2=FALSE, D5=FALSE, D7=FALSE, D8=FALSE")
        void bc02_allFalse() {
            // TODO: subtotal dương, không member, không voucher, dưới ngưỡng freeship
            // → tất cả nhánh FALSE: D1=F, D2=F, D5=F, D7=F, D8=F
            // TODO: assertEquals(???, OrderService.calculateTotal(???));
            assertEquals(230_000.0, OrderService.calculateTotal(200_000, false, null));
        }

        @Test
        @DisplayName("BC-03: D2=TRUE, D3=TRUE (member, subtotal>=1M)")
        void bc03_d2TrueD3True() {
            // TODO: assertEquals(???, OrderService.calculateTotal(1_000_000, true, null));
            assertEquals(800_000.0, OrderService.calculateTotal(1_000_000, true, null));
        }

        @Test
        @DisplayName("BC-04: D2=TRUE, D3=FALSE, D4=TRUE (member, 500K<=subtotal<1M)")
        void bc04_d2TrueD4True() {
            // TODO: assertEquals(???, OrderService.calculateTotal(500_000, true, null));
            assertEquals(480_000.0, OrderService.calculateTotal(500_000, true, null));
        }

        @Test
        @DisplayName("BC-05: D2=TRUE, D3=FALSE, D4=FALSE (member, subtotal<500K)")
        void bc05_d2TrueD4False() {
            // TODO: subtotal = 300_000, isMember = true → discount = 5%
            // TODO: assertEquals(???, OrderService.calculateTotal(300_000, true, null));
            assertEquals(315_000.0, OrderService.calculateTotal(300_000, true, null));
        }

        @Test
        @DisplayName("BC-06: D5=TRUE, D6=FALSE (SALE20 nhưng chưa vượt cap)")
        void bc06_d5TrueD6False() {
            // TODO: subtotal = 200_000, không member, "SALE20"
            // discount = 200_000*0.20 = 40_000 < 200_000*0.30 = 60_000 → D6=FALSE
            // TODO: assertEquals(???, OrderService.calculateTotal(200_000, false, "SALE20"));
            assertEquals(190_000.0, OrderService.calculateTotal(200_000, false, "SALE20"));
        }

        @Test
        @DisplayName("BC-07: D5=TRUE, D6=TRUE (SALE20 + member → cap 30%)")
        void bc07_d5TrueD6True() {
            // TODO: subtotal = 2_000_000, isMember = true, "SALE20"
            // discount ban đầu = 0.20 + 0.20 = 40% → vượt cap 30% → D6=TRUE
            // discount = 2_000_000 * 0.30 = 600_000
            // afterDiscount = 1_400_000 >= 500_000 → ship = 0
            // Kỳ vọng: 1_400_000
            // TODO: assertEquals(???, OrderService.calculateTotal(2_000_000, true, "SALE20"));
            assertEquals(1_400_000.0, OrderService.calculateTotal(2_000_000, true, "SALE20"));
        }

        @Test
        @DisplayName("BC-08: D7=TRUE (afterDiscount>=500K → freeship)")
        void bc08_d7True() {
            // TODO: chọn subtotal sao cho afterDiscount >= 500_000 (không dùng voucher FREESHIP)
            // TODO: assertEquals(???, OrderService.calculateTotal(???));
            assertEquals(500_000.0, OrderService.calculateTotal(500_000, false, null));
        }

        @Test
        @DisplayName("BC-09: D8=TRUE (voucher FREESHIP)")
        void bc09_d8True() {
            // TODO: subtotal nhỏ (dưới 500K), không member, voucher = "FREESHIP"
            // → D7=FALSE nhưng D8=TRUE → ship = 0
            // TODO: assertEquals(???, OrderService.calculateTotal(???));
            assertEquals(100_000.0, OrderService.calculateTotal(100_000, false, "FREESHIP"));
        }
    }

    // ================================================================
    // TASK 3 – Mutation Testing  (2.5 điểm)
    // ================================================================
    /**
     * TASK 3 – Mutation Testing (2.5đ)
     *
     * Mỗi mutant dưới đây thay đổi 1 toán tử trong OrderService.java.
     * Viết test case "giết" mutant đó: test phải PASS với code gốc
     * và FAIL với code đã bị đột biến.
     *
     * Sau khi viết xong, chạy:
     *   mvn test org.pitest:pitest-maven:mutationCoverage
     * Xem báo cáo tại: target/pit-reports/index.html
     * Mutation Score mục tiêu: >= 75%
     */
    @Nested
    @DisplayName("Task 3 – Mutation Testing")
    class Task3_MutationTesting {

        /**
         * MUTANT M1 – Operator: ROR (Relational Operator Replacement)
         * Dòng bị đột biến: if (subtotal <= 0)
         * Sau đột biến:     if (subtotal < 0)
         *
         * Phân tích: Khi subtotal = 0, code gốc trả -1; mutant trả 30_000.
         * → Dùng subtotal = 0 để phân biệt.
         */
        @Test
        @DisplayName("MT-01: kill M1 – phân biệt subtotal=0 giữa <= và <")
        void mt01_killM1_boundaryZero() {
            // TODO: Gọi calculateTotal(0, false, null)
            // Code gốc (subtotal<=0): trả -1.0
            // Mutant M1  (subtotal<0):  trả 30_000 (ship fee, vì subtotal=0>0 với mutant)
            // Giết mutant bằng cách assert kết quả = -1.0
            // TODO: assertEquals(-1.0, OrderService.calculateTotal(0, false, null));
            assertEquals(-1.0, OrderService.calculateTotal(0, false, null));
        }

        /**
         * MUTANT M2 – Operator: ROR
         * Dòng bị đột biến: if (subtotal >= 1_000_000)
         * Sau đột biến:     if (subtotal > 1_000_000)
         *
         * Phân tích: Khi subtotal = 1_000_000, isMember = true:
         *   Code gốc: discount = 20%  → afterDiscount = 800_000 → total = 800_000
         *   Mutant:   discount = 10%  → afterDiscount = 900_000 → total = 900_000
         */
        @Test
        @DisplayName("MT-02: kill M2 – subtotal = 1_000_000 phân biệt >= và >")
        void mt02_killM2_boundary1M() {
            // TODO: Gọi calculateTotal(1_000_000, true, null)
            // Code gốc: discount 20% → 800_000 + 0 = 800_000
            // Mutant M2: discount 10% → 900_000 + 0 = 900_000
            // TODO: assertEquals(???, OrderService.calculateTotal(1_000_000, true, null));
            assertEquals(800_000, OrderService.calculateTotal(1_000_000, true, null));
        }

        /**
         * MUTANT M3 – Operator: Constant Replacement
         * Dòng bị đột biến: discount = subtotal * 0.20;  (nhánh D3=TRUE)
         * Sau đột biến:     discount = subtotal * 0.10;
         *
         * Phân tích: Dùng subtotal lớn (>= 1M), isMember=true, kiểm tra discount.
         */
        @Test
        @DisplayName("MT-03: kill M3 – 0.20 vs 0.10 khi isMember và subtotal >= 1M")
        void mt03_killM3_discountConstant() {
            // TODO: subtotal = 1_200_000, isMember = true, voucher = null
            // Code gốc: discount = 1_200_000 * 0.20 = 240_000 → after = 960_000
            // Mutant M3: discount = 1_200_000 * 0.10 = 120_000 → after = 1_080_000
            // TODO: assertEquals(???, OrderService.calculateTotal(1_200_000, true, null));
            assertEquals(960_000.0, OrderService.calculateTotal(1_200_000, true, null));
        }

        /**
         * MUTANT M4 – Operator: ROR
         * Dòng bị đột biến: if (afterDiscount >= FREE_SHIP_THRESHOLD)
         * Sau đột biến:     if (afterDiscount > FREE_SHIP_THRESHOLD)
         *
         * Phân tích: Khi afterDiscount chính xác bằng 500_000:
         *   Code gốc: ship = 0   → total = 500_000
         *   Mutant:   ship = 30_000 → total = 530_000
         *
         * Hint: subtotal = 500_000, không member, không voucher
         *   → afterDiscount = 500_000 (không có discount)
         */
        @Test
        @DisplayName("MT-04: kill M4 – afterDiscount = 500_000 phân biệt >= và >")
        void mt04_killM4_freeShipBoundary() {
            // TODO: Gọi calculateTotal(500_000, false, null)
            // Code gốc: afterDiscount=500_000 >= 500_000 → ship=0 → 500_000
            // Mutant M4: afterDiscount=500_000 > 500_000 → FALSE → ship=30_000 → 530_000
            // TODO: assertEquals(???, OrderService.calculateTotal(500_000, false, null));
            assertEquals(500_000.0, OrderService.calculateTotal(500_000, false, null));
        }
    }

    // ================================================================
    // TASK 4 – Cải thiện JaCoCo Branch Coverage  (2.5 điểm)
    // ================================================================
    /**
     * TASK 4 – Cải thiện JaCoCo Branch Coverage (2.5đ)
     *
     * Tình huống: Bộ test hiện tại (3 test case có sẵn bên dưới) đạt
     * branch coverage = 68.75% (11/16 nhánh).
     *
     * Các nhánh BỊ BỎ LỠ (missed branches):
     *   D1 TRUE  – subtotal không hợp lệ
     *   D4 FALSE – isMember=true nhưng subtotal < 500_000 (discount 5%)
     *   D5 TRUE  – dùng voucher "SALE20"
     *   D6 TRUE  – total discount > 30% subtotal (cap kích hoạt)
     *   D6 FALSE – total discount <= 30% (ít nhất 1 lần D5=T nhưng không cap)
     *
     * YÊU CẦU: Viết thêm 3 test case (task4_tc4, task4_tc5, task4_tc6)
     * để đưa branch coverage lên >= 87.5% (14/16 nhánh).
     *
     * Sau khi viết xong, chạy: mvn verify
     * → BUILD SUCCESS nếu đạt ngưỡng 87.5%.
     */
    @Nested
    @DisplayName("Task 4 – JaCoCo Branch Coverage Improvement")
    class Task4_JaCoCoAnalysis {

        // --- 3 test case CÓ SẴN (không sửa) ---

        @Test
        @DisplayName("TC-1 (có sẵn): không member, không voucher, subtotal=200K")
        void existing_tc1() {
            // D1=F, D2=F, D5=F, D7=F, D8=F → 5 nhánh FALSE
            assertEquals(230_000.0,
                OrderService.calculateTotal(200_000, false, null));
        }

        @Test
        @DisplayName("TC-2 (có sẵn): member, subtotal=1.2M, không voucher")
        void existing_tc2() {
            // D1=F, D2=T, D3=T, D5=F, D7=T, D8=F
            assertEquals(960_000.0,
                OrderService.calculateTotal(1_200_000, true, null));
        }

        @Test
        @DisplayName("TC-3 (có sẵn): không member, FREESHIP, subtotal=100K")
        void existing_tc3() {
            // D1=F, D2=F, D5=F, D7=F, D8=T
            assertEquals(100_000.0,
                OrderService.calculateTotal(100_000, false, "FREESHIP"));
        }

        // --- TODO: Viết 3 test case MỚI để phủ các nhánh bị bỏ lỡ ---

        @Test
        @DisplayName("TC-4 (TODO): phủ nhánh D1=TRUE")
        void task4_tc4() {
            // Gợi ý: subtotal <= 0 kích hoạt D1=TRUE → trả -1
            // TODO: assertEquals(???, OrderService.calculateTotal(???));
            assertEquals(-1.0, OrderService.calculateTotal(0, false, null));
        }

        @Test
        @DisplayName("TC-5 (TODO): phủ nhánh D4=FALSE (member, subtotal < 500K → discount 5%)")
        void task4_tc5() {
            // Gợi ý: subtotal = 200_000, isMember = true
            // discount = 200_000 * 0.05 = 10_000
            // afterDiscount = 190_000 < 500_000 → ship = 30_000
            // Kỳ vọng: 220_000
            // TODO: assertEquals(???, OrderService.calculateTotal(???));
            assertEquals(220_000.0, OrderService.calculateTotal(200_000, true, null));
        }

        @Test
        @DisplayName("TC-6 (TODO): phủ nhánh D5=TRUE + D6=TRUE (SALE20 + member → cap 30%)")
        void task4_tc6() {
            // Gợi ý: subtotal = 2_000_000, isMember = true, "SALE20"
            // discount = 20% + 20% = 40% > 30% cap → D6=TRUE → discount = 600_000
            // afterDiscount = 1_400_000 >= 500_000 → ship = 0
            // Kỳ vọng: 1_400_000
            // TODO: assertEquals(???, OrderService.calculateTotal(???));
            assertEquals(1_400_000.0, OrderService.calculateTotal(2_000_000, true, "SALE20"));
        }
    }
}
