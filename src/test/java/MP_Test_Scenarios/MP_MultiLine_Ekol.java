package MP_Test_Scenarios;

import MAO.StockUtils;
import Trendyol.OrderUtils;
import io.qameta.allure.Step;
import org.testng.annotations.Test;
import io.qameta.allure.Step;


public class MP_MultiLine_Ekol {

    // Sipariş oluşturmak için kullanılan bilgiler
    String ItemB_barcode = "6300249093356";
    String ItemA_barcode = "6300249093349";

    int orderqunatityItemA = 2;
    int orderqunatityItemB = 3;

    String orderNo;

    // Stok hazırlamak için kullanılan bilgiler
    String ItemB = "PLSEAMSS11IY006";
    String ItemA = "PLSEAMSS11IY002";

    String Location = "1302";
    int quantity = 5;

    boolean resetOtherLocations = Boolean.parseBoolean(
            System.getProperty("RESET_OTHER_LOCATIONS", "true")
    );


    // ANA TEST SENARYOSU
    @Test
    public void multiLineEkolTest() throws Exception {

        try {

            // STEP 1
            stockPreparation();

            // STEP 2
            createTYOrder();

            System.out.println("TEST BAŞARILI");
            System.out.println("Created Order : " + orderNo);
            System.out.println("Reset Other Locations: " + resetOtherLocations);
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

            StockUtils.updateStock(
                    ItemB,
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


    // STEP 2 - SİPARİŞ OLUŞTURMA
    @Step("Step 2 - Trendyol Sipariş Oluşturma")
    public void createTYOrder() throws Exception {

        try {

            System.out.println("Sipariş oluşturma başladı.");

            orderNo = OrderUtils.createOrder(
                    ItemA_barcode,
                    orderqunatityItemA,
                    ItemB_barcode,
                    orderqunatityItemB
            );

            System.out.println("Created Order : " + orderNo);

        } catch (Exception e) {

            System.err.println("Sipariş oluşturma başarısız!");
            System.err.println("Hata : " + e.getMessage());

            throw e;
        }
    }
}