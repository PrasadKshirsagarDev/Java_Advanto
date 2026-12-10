package mapInterface;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ProductManagement {

	public static void main(String[] args) {
		 
		Product p1 = new Product(1, "Shampoo", 100);
		Product p2 = new Product(2, "Conditioner", 150);
		Product p3 = new Product(3, "Soap", 50);
		Product p4 = new Product(4, "ToothPaste", 80);
		Product p5 = new Product(5, "Ditergent", 40);
		
		
		Map<Integer, Product> container = new HashMap<Integer, Product>();

		container.put(1,p1); 
		container.put(2, p2);
		container.put(3, p3);
		container.put(4, p4);
		container.put(5, p5);
		
		System.out.println("--------------Display all Products------------");
		//Display all Products 
		Set<Entry<Integer, Product>> entry =container.entrySet();
		
		for(Entry<Integer, Product> e : entry)
		{
			System.out.println("Product Key: "+e.getKey());
			System.out.println("Product value: "+e.getValue());
		}
		
		System.out.println();
		System.out.println("---------Check Specific Product is Present or not?---------");
		// Check Specific Product is present or not?
		
		if(container.containsKey(4))
		{
			System.out.println("Product found..." +container.get(3));
		}
		else
		{
			System.out.println("Product not Found");
		}
		
		System.out.println();
		System.out.println("--------------Removinng the Product using Key--------------");
		// Remove Product
		
		container.remove(3);
		System.out.println("Product Remove successfull...");
		
		System.out.println();
		System.out.println("---------Display all Products names Only----------");
		//Display all Products Name only
		
			Iterator<Product> itr=container.values().iterator();
			while(itr.hasNext())
			{
				Product p = itr.next();
				
				System.out.println("Prodict name: "+p.productName);
			}
			
	}

}
