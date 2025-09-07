import java.util.*;

class Product{
	private int productId;
	private String name;
	private int price;
	
	public int getProductId(){
		return productId;
	}
	public String getName(){
		return name;
	}
	public int getPrice(){
		return price;
	}
	
	public void setProductId(int productId){
		this.productId = productId;
	}
	public void setName(String name){
		this.name = name;
	}
	public void setPrice(int price){
		this.price = price;
	}
}

interface Discountable{
	void applyDiscount(double percentage);
}

abstract class CartItem{
	protected Product product;
	protected int quantity;
	
	CartItem(Product product, int quantity){
		this.product = product;
		this.quantity = quantity;
	}
	
	public abstract double calculateTotalPrice();
}

class ProductCartItem extends CartItem implements Discountable{
	private double discountedPrice;
	
	ProductCartItem(Product product, int quantity){
		super(product, quantity);
		this.discountedPrice = discountedPrice;
	}
	
	@Override
	public double calculateTotalPrice(){
		return discountedPrice * quantity;
	}
	
	@Override
	public void applyDiscount(double percentage){
		discountedPrice = product.getPrice() - (product.getPrice() * percentage / 100);
		System.out.println("Applying " + (int)percentage + "% discount to " + product.getName());
	}
}

class Cart{
	private List<CartItem> items = new ArrayList<>();
	
	public void addItem(CartItem item){
		items.add(item);
	}
	
	public double calculateTotalPrice(){
		double total = 0;
		for(CartItem item: items){
			total += item.calculateTotalPrice();
		}
		return total;
	}
}

public class Main28{
	public static void main(String[] args){
		Product p1 = new Product();
		p1.setProductId(1);
		p1.setName("Laptop");
		p1.setPrice(50000);
		
		Product p2 = new Product();
		p2.setProductId(2);
		p2.setName("Mouse");
		p2.setPrice(500);
		
		Product p3 = new Product();
		p3.setProductId(3);
		p3.setName("Keyboard");
		p3.setPrice(1200);
		
		Cart cart = new Cart();
		ProductCartItem item1 = new ProductCartItem(p1,1);
		ProductCartItem item2 = new ProductCartItem(p2,1);
		ProductCartItem item3 = new ProductCartItem(p3,1);
		
		cart.addItem(item1);
		cart.addItem(item2);
		cart.addItem(item3);
		
		item1.applyDiscount(10);
		
		System.out.println("Total Cart Price = " + (int)cart.calculateTotalPrice());
	}
}