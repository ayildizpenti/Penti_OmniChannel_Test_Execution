package MP_Test_Scenarios;

import MAO.StockUtils;
import Trendyol.OrderUtils;
import org.testng.annotations.Test;

public class Single_Line_OrderCreation_Ekol {

    // MP Single Line TY Scenario
    //Item A - 2 qty - 1302

    // Sipariş oluşturmak için kullanılan Item bilgileri ve sipariş adetleri
    String ItemA_barcode="6300249093301";
    int orderqunatity = 2;
    String orderNo;

    //Item sıfırlamak için kullanılan bilgiler
    String ItemA = "PLSEAMSS11IY001";
    String Location = "1302";
    int quantity= 5;
    boolean resetOtherLocations= true;//Diğer locationları sıfırlamak için kullanılan bilgi

    @Test
    void createTYOrder() throws Exception {

        orderNo =
                OrderUtils.createOrder(
                        ItemA_barcode, orderqunatity
                );
        System.out.println(
                "Created Order : "
                        + orderNo);
    }



    @Test
    public void stockPreparation() throws Exception {

        StockUtils.updateStock(
                ItemA,
                Location,
                quantity,
                resetOtherLocations
        );
    }




}
