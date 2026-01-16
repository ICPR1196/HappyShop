package ci553.happyshop.client.customer;
import static org.junit.jupiter.api.Assertions.*;

import ci553.happyshop.catalogue.Product;
import org.junit.jupiter.api.Test;

import javax.swing.plaf.IconUIResource;


public class CustomerModelTest {
    void productCannotBeAddedBeyondStockLimit(){
        CustomerModel customerModel = new CustomerModel();
        //create product with limited stock(2)
        Product tv = new Product(
                "TV01",
                "Television",
                "tv.jpg",
                499.99,
                2 //the stock
        );
        //test selecting product in UI
        customerModel.selectProduct(tv);

        //add product twice
        customerModel.makeOrganizedTrolley();
        customerModel.makeOrganizedTrolley();
        //this should be fine, doesnt exceed limit

        //add third to see if it works
        customerModel.makeOrganizedTrolley();


        assertEquals(
                2,
                tv.getOrderedQuantity(),
                "Ordered quantity must not exceed available stock"

        );
    }

    void trolleyNotModifiedWhenStockExceeded(){

        //arrange
        CustomerModel customerModel = new CustomerModel();

        Product tv = new Product(
                "TV01",
                "Television",
                "tv.jpg",
                499.99,
                1
        );
        customerModel.selectProduct(tv);

        customerModel.makeOrganizedTrolley();//should work
        int trolleySizeAfterFirstAdd = customerModel.getTrolley().size();

        customerModel.makeOrganizedTrolley();//shouldnt work
        int trolleySizeAfterSecondAdd = customerModel.getTrolley().size();

        //assert
        assertEquals(
                trolleySizeAfterFirstAdd,
                trolleySizeAfterSecondAdd,
                "Trolley should not change when stock is out"
        );


    }


}
