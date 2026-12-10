package MP_Test_Scenarios;

import MAO.StockUtils;
import Trendyol.OrderUtils;
import org.testng.annotations.Test;

public class DC_02 {

    // MP Single Line TY Scenario
    //Item A - 2 qty - 1302

    String ItemA = "PLSEAMSS11IY002";
    String ItemA_barcode="6300249093349";
    String ItemB = "PLSEAMSS11IY006";
    String ItemB_barcode="6300249093356";
    String Location = "1302";
    int quantity= 5;
    int orderqunatityItemA = 2;
    int orderqunatityItemB = 3;
    boolean resetOtherLocations= true;
    String orderNo;

    @Test
    void createTYOrder() throws Exception {

        orderNo =
                OrderUtils.createOrder(
                        ItemA_barcode, orderqunatityItemA,
                        ItemB_barcode, orderqunatityItemB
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
        StockUtils.updateStock(
                ItemB,
                Location,
                quantity,
                resetOtherLocations
        );
    }




}
