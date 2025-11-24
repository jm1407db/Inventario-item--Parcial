import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class TestInventoryItem {
    InventoryItem inventoryItem= new InventoryItem("Alimentos", 200, 2000);
    //Casos correctos
    @Test
    public void ConstructorInventoryItemCorrecto(){
        assertNotNull(inventoryItem);
        assertEquals("Alimentos", inventoryItem.getName());
        assertEquals(200, inventoryItem.getQuantity());
        assertEquals(2000, inventoryItem.getUnitPrice(),0.01);
        assertEquals(400000, inventoryItem.getTotalValue(),0.01);
    }
    @Test
    public void RestockCorrect(){
        inventoryItem.restock(100);
        assertEquals(300, inventoryItem.getQuantity());
        assertEquals(600000, inventoryItem.getTotalValue(),0.01);
    }
    @Test
    public void testGetQuantity() {
        inventoryItem.sell(100);
        assertEquals(100, inventoryItem.getQuantity());
        assertEquals(200000, inventoryItem.getTotalValue(),0.01);
    }
    @Test
    public void testGetTotalValue() {
        assertEquals(400000, inventoryItem.getTotalValue(),0.01);
    }
    @Test
    public void testGetName(){
        assertEquals("Alimentos", inventoryItem.getName());
    }
    @Test
    public void testGetUnitPrice(){
        assertEquals(2000, inventoryItem.getUnitPrice(),0.01);
    }
    //test incorrectos
    @Test
    public void ConstructorIncorrectQuantityInvalid(){
        Exception exception= assertThrows(IllegalArgumentException.class , ()->{
            InventoryItem inventoryItem= new InventoryItem("Alimentos", -200, 2000);
        });
    }
    @Test
    public void ConstructorIncorrectUnitPriceInvalid(){
        Exception exception= assertThrows(IllegalArgumentException.class , ()->{
            InventoryItem inventoryItem= new InventoryItem("Alimentos", 200, -2000);
        });
    }
    @Test
    public void RestockAmountNegative(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            inventoryItem.restock(-200);
        });
    }
    @Test 
    public void SellAmountNegative(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            inventoryItem.sell(-100);
        });
    }
    @Test 
    public void SellQuantityMinorToAmount(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            InventoryItem inventoryItem= new InventoryItem("Alimentos", 0, 2000);
            inventoryItem.sell(100);
        });
    }

}
