package product;

import java.util.Scanner;

public class ProductMain {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
	
		Product[] products = new Product[5]; 
		
//		for (int i = 0; i <= 3; i++)
//		{
//			String name = scanner.nextLine();
//			String manufacturer = scanner.nextLine();
//			int releasedYear = scanner.nextInt(); scanner.nextLine();
//			String shop = scanner.nextLine();
//			int price = scanner.nextInt(); scanner.nextLine();
//			
//			products[i] = new Product(name, manufacturer, releasedYear, shop, price);
//			products[i].print();
//		}
		
		for (int i = 0; i <= 3; i++)
		{
			products[i] = new Product();
			products[i].name = scanner.nextLine();
			products[i].manufacturer = scanner.nextLine();
			products[i].releasedYear = scanner.nextInt(); scanner.nextLine();
			products[i].shop = scanner.nextLine();
			products[i].price = scanner.nextInt(); scanner.nextLine();
			
//			products[i] = new Product(name, manufacturer, releasedYear, shop, price);
			products[i].print();
		}

		products[4] = new Product("무선 이어폰 X", 2024);
		products[4].price = 20000;
		
		// for-each문을 활용하여 출력하기
		
		for (Product product: products)
		{
			product.print();
			if (product.manufacturer.equals("미상"))  //문자열 비교는 equals
			{
				System.out.println("제조업체의 이름이 미상이네요!!!");
			}
		}
		
		scanner.close();
	}

}
