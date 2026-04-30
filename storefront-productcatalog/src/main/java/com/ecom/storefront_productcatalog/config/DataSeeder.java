package com.ecom.storefront_productcatalog.config;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ecom.storefront_productcatalog.model.Category;
import com.ecom.storefront_productcatalog.model.Product;
import com.ecom.storefront_productcatalog.repository.CategoryRepository;
import com.ecom.storefront_productcatalog.repository.ProductRepository;

@Component
public class DataSeeder implements CommandLineRunner {
	
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	
	public DataSeeder(CategoryRepository categoryRepository, ProductRepository productRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}
	
	@Override
	public void run(String... args) throws Exception {
		// Clear all existing data
		productRepository.deleteAll();
		categoryRepository.deleteAll();
		
		
		
		//Create categories
		Category electronics = new Category();
		electronics.setName("Electronics");
		
		Category clothing = new Category();
		clothing.setName("Clothing");
		
		Category home = new Category();
		home.setName("Home&Kitchen");
		
		categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));
		
		//Create products
		Product phone = new Product();
		phone.setName("Smartphone");
		phone.setDescription("Latest model smartphone with advanced features.");
		phone.setImageUrl("https://encrypted-tbn1.gstatic.com/shopping?q=tbn:ANd9GcTmgEehuEXEh83lwkl1rKrdNsjRHuG0tmTknwoOvbS3g4DGAVgdrq86OiHo7Gd4qOrLgBwdjg9c5QFGtKq2KTpGhq6ahxRXKwHq1WuNGXwuyWtJUqDCTC1vxXxrYwUPEhN8ha8WeWE&usqp=CAc");
		phone.setPrice(699.99);
		phone.setCategory(electronics);
		
		Product laptop = new Product();
		laptop.setName("Laptop");
		laptop.setDescription("High-performance laptop for work and gaming.");
		laptop.setImageUrl("https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcRVWp3apr6Ytj877fE7qwSnzo6yNE_2TcPvvfKD08uWeGyxf40z10li5tVvL9M5QZB1YzH0n1NLYh54ihsVrBdGPPt6-MD3gxjQ0z5Q3NJb2KedFYzhMSBF");
		laptop.setPrice(999.99);
		laptop.setCategory(electronics);
		
		Product tv = new Product();
		tv.setName("Smart TV");
		tv.setDescription("4K Ultra HD Smart TV with streaming capabilities.");
		tv.setImageUrl("https://m.media-amazon.com/images/I/71SMNnQkWaL._SL1500_.jpg");
		tv.setPrice(499.99);
		tv.setCategory(electronics);
		
		
		Product jacket = new Product();
		jacket.setName("Winter Jacket");
		jacket.setDescription("Warm and stylish winter jacket for cold weather.");
		jacket.setImageUrl("https://m.media-amazon.com/images/I/81Y5sBJ54kL.jpg");
		jacket.setPrice(129.99);
		jacket.setCategory(clothing);
		
		Product shirt = new Product();
		shirt.setName("Casual Shirt");
		shirt.setDescription("Comfortable casual shirt for everyday wear.");
		shirt.setImageUrl("https://m.media-amazon.com/images/I/61s-ohqlfLL._AC_UL480_FMwebp_QL65_.jpg");
		shirt.setPrice(29.99);
		shirt.setCategory(clothing);
		
		Product shoes = new Product();
		shoes.setName("Running Shoes");
		shoes.setDescription("Lightweight running shoes for all terrains.");
		shoes.setImageUrl("https://encrypted-tbn1.gstatic.com/shopping?q=tbn:ANd9GcQxl44WTuRdfrWF8928MyvBoxyECtAGdzywe8N_m5PJ_-Wca0hdr5WMRRgNYQhgWpzkLDHwHXAD0YWsB0shPhxXlwJLI_Fz");
		shoes.setPrice(89.99);
		shoes.setCategory(clothing);
		
		Product jeans = new Product();
		jeans.setName("Denim Jeans");
		jeans.setDescription("Classic denim jeans with a modern fit.");
		jeans.setImageUrl("https://m.media-amazon.com/images/I/61dFcpPdJkL._AC_UL480_FMwebp_QL65_.jpg");
		jeans.setPrice(59.99);
		jeans.setCategory(clothing);
		
		Product blender = new Product();
		blender.setName("Blender");
		blender.setDescription("Powerful blender for smoothies and food preparation.");
		blender.setImageUrl("https://myborosil.com/cdn/shop/files/BHB80W05_1_6f3fe092-0fde-4ea3-88fc-bd990a91d9c1.jpg?v=1769499248&width=990");
		blender.setPrice(49.99);
		blender.setCategory(home); 
		
		Product vacuum = new Product();
		vacuum.setName("Vacuum Cleaner");
		vacuum.setDescription("Efficient vacuum cleaner for a clean home.");
		vacuum.setImageUrl("https://m.media-amazon.com/images/I/51D67mfc0TL._AC_UY327_FMwebp_QL65_.jpg");
		vacuum.setPrice(199.99);
		vacuum.setCategory(home);
		
		Product coffeeMaker = new Product();
		coffeeMaker.setName("Coffee Maker");
		coffeeMaker.setDescription("Automatic coffee maker for fresh coffee every morning.");
		coffeeMaker.setImageUrl("https://m.media-amazon.com/images/I/61dNcZx6yWL._AC_UY327_FMwebp_QL65_.jpg");
		coffeeMaker.setPrice(79.99);
		coffeeMaker.setCategory(home);
		
		productRepository.saveAll(Arrays.asList(phone, laptop, jacket, blender, tv, shirt, shoes, jeans, vacuum, coffeeMaker));
	}

}
