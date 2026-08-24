import java.util.Scanner;
import entity.Product;
import exception.ProductNotFoundException;
import service.ProductServiceImpl;

public class ProductInventorySystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		ProductServiceImpl service=new ProductServiceImpl();
		
		int choice=0;
		do {
			System.out.println("\n1.show all product\n2.search product\n3.add product\n4.delete\n5.exit");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				for( Product pro: service.getAllProducts()) {
					System.out.println(pro);
				}
				break;
			case 2:
				System.out.println("\nType your product Id:");
				int proId=sc.nextInt();
				try {
					service.searchProduct(proId);
				} catch (ProductNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 3:
				System.out.println("Type product id:");
				int id=sc.nextInt();
				
				System.out.println("Type product name:");
				String name=sc.next();
				
				System.out.println("Type product Category:");
				String category=sc.next();
				
				System.out.println("Type product price:");
				Float price=sc.nextFloat();
				
				System.out.println("Type product Quantity:");
				int stock=sc.nextInt();
				
				service.addNewProduct(new Product(id, name, category, price, stock));
				break;
				
			case 4:
				System.out.println("type id to delete");
				int delete=sc.nextInt();
				service.deleteProduct(delete);
				break;
				
			case 5:
				System.out.println("type stock id");
				int stock1=sc.nextInt();
				System.out.println("Type update count");
				int updatecount=sc.nextInt();
				service.updateStock(stock1);
				break;				
			}
			
		}
		while(choice!=5);
	}

}
