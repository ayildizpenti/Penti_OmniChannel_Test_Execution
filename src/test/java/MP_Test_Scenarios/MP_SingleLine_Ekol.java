package MP_Test_Scenarios;

import MAO.StockUtils;
import Trendyol.OrderUtils;
import io.qameta.allure.Step;
import org.testng.annotations.Test;

public class MP_SingleLine_Ekol {

    // MP Single Line TY Scenario
    // Item A - 2 qty - 1302

    // Sipariş oluşturmak için kullanılan Item bilgileri ve sipariş adetleri
    String ItemA_barcode = "6300249093301";
    int orderqunatity = 2;
    String orderNo;

    // Item sıfırlamak için kullanılan bilgiler
    String ItemA = "PLSEAMSS11IY001";
    String Location = "1302";
    int quantity = 5;
    boolean resetOtherLocations = true; // Diğer locationları sıfırlamak için


    // ANA TEST SENARYOSU
    @Test
    public void singleLineEkolTest() throws Exception {

        try {

            // STEP 1
            stockPreparation();

            // STEP 2
            createTYOrder();

            System.out.println("TEST BAŞARILI");
            System.out.println("Created Order : " + orderNo);
            java.nio.file.Files.writeString(
                    java.nio.file.Path.of("order-numbers.txt"),
                    String.valueOf(orderNo) + System.lineSeparator(),
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.APPEND
            );

        } catch (Exception e) {

            System.err.println("TEST BAŞARISIZ!");
            System.err.println("Hata : " + e.getMessage());

            throw e;
        }
    }


    // STEP 1 - STOK HAZIRLAMA
    @Step("Step 1 - Stok Hazırlama")
    public void stockPreparation() throws Exception {

        try {

            System.out.println("Stok hazırlama başladı.");

            StockUtils.updateStock(
                    ItemA,
                    Location,
                    quantity,
                    resetOtherLocations
            );

            System.out.println("Stok hazırlama başarılı.");

        } catch (Exception e) {

            System.err.println("Stok hazırlama başarısız!");
            System.err.println("Hata : " + e.getMessage());

            throw e;
        }
    }


    // STEP 2 - TRENDYOL SİPARİŞ OLUŞTURMA
    @Step("Step 2 - Trendyol Sipariş Oluşturma")
    public void createTYOrder() throws Exception {

        try {

            System.out.println("Sipariş oluşturma başladı.");

            orderNo = OrderUtils.createOrder(
                    ItemA_barcode,
                    orderqunatity
            );

            System.out.println("Created Order : " + orderNo);

        } catch (Exception e) {

            System.err.println("Sipariş oluşturma başarısız!");
            System.err.println("Hata : " + e.getMessage());

            throw e;
        }
    }
}