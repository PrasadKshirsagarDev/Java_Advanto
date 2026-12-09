package mapInterface;

import java.util.HashMap;
import java.util.Map;

public class ProductManagement {

	public static void main(String[] args) {
		 
		Product p1 = new Product(1, "Shampoo", 100);
		Product p2 = new Product(2, "Conditioner", 150);
		Product p3 = new Product(3, "Soap", 50);
		Product p4 = new Product(4, "ToothPaste", 80);
		Product p5 = new Product(5, "Ditergent", 40);
		
		
		Map<Integer, String> container = new HashMap<Integer, String>();

		container.put(p1.productId, p1.productName); 
	}

}
