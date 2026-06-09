
package com.meet.ecom.controller;









import com.meet.ecom.model.Product;
import com.meet.ecom.services.ProductServices;
//import com.telusko.ecomproj.model.Product;
//import com.telusko.ecomproj.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductServices service;


    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {

        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id) {
        Product product = service.getProduct(id);
        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {
        try {
            Product product1 = service.addProduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);


        }
    }


    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId) {
        Product product = service.getProduct(productId);
        byte[] imageFile = product.getImageData();

        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImagetype())).body(imageFile);

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile) {

        Product product1 = null;
        try {
            product1 = service.updateProduct(id, product, imageFile);
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
        }
        if (product1 != null) {
            return new ResponseEntity<>("updated", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
        }


    }


    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product = service.getProduct(id);
        if (product != null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {

        List<Product> products = service.searchProducts(keyword);
        System.out.println("searching with " + keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

}




































////
////import com.meet.ecom.model.Product;
////import com.meet.ecom.repository.ProductRepo;
////import com.meet.ecom.services.ProductServices;
////
////import java.math.BigDecimal;
////import java.sql.Date;
////import java.util.List;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.*;
////import org.springframework.web.bind.annotation.*;
////import org.springframework.web.multipart.MultipartFile;
////
////@CrossOrigin(origins = "*") // allow all for development
////@RestController
////@RequestMapping("/api")
////public class ProductController {
////
////    @Autowired
////    private ProductServices service;
////  
////    
////    
////    public ResponseEntity<Product> getProductById(@PathVariable int productId) {
////
////        Product product = service.getProductById(productId);
////
////        if (product != null)
////            return ResponseEntity.ok(product);
////        else
////            return ResponseEntity.notFound().build();
////    }
////
////    // ✅ ADD PRODUCT (MULTIPART FORM DATA)
////    @PostMapping("/product")
////    public ResponseEntity<?> addProduct(
////            @RequestPart("product") Product product,
////            @RequestPart("imageFile") MultipartFile imageFile) {
////
////        try {
////            Product saved = service.addProduct(product, imageFile);
////            return new ResponseEntity<>(saved, HttpStatus.OK);
////        } catch (Exception e) {
////            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
////        }
////    }
////    
////    
//////    @PostMapping(value = "/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//////    public ResponseEntity<?> addProduct(
//////            @RequestParam String name,
//////            @RequestParam String description,
//////            @RequestParam String brand,
//////            @RequestParam String category,
//////            @RequestParam String price,
//////            @RequestParam int quantity,
//////            @RequestParam MultipartFile imageFile) {
//////
//////        try {
//////
//////            Product product = new Product();
//////
//////            product.setName(name);
//////            product.setDescription(description);
//////            product.setBrand(brand);
//////            product.setCategory(category);
//////            product.setPrice(new BigDecimal(price));
//////            product.setQuantity(quantity);
//////            product.setAvailable(quantity > 0);
//////            product.setReleaseDate(new Date(System.currentTimeMillis()));
//////
//////            // set image details
//////            product.setImageName(imageFile.getOriginalFilename());
//////            product.setImagetype(imageFile.getContentType());
//////            product.setImageData(imageFile.getBytes());
//////
//////            Product savedProduct = service.saveProduct(product);
//////
//////            return ResponseEntity.ok(savedProduct);
//////
//////        } catch (Exception e) {
//////            e.printStackTrace();
//////            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//////                    .body("Error: " + e.getMessage());
//////        }
//////    }
////
////    // ✅ GET PRODUCT IMAGE
////    @GetMapping("/product/{productId}/image")
////    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId) {
////
////        Product product = service.getProductById(productId);
////
////        if (product == null || product.getImageData() == null)
////            return ResponseEntity.notFound().build();
////
////        return ResponseEntity.ok()
////                .contentType(MediaType.valueOf(product.getImagetype()))
////                .body(product.getImageData());
////    }
////
////    // ✅ SEARCH PRODUCT
////    @GetMapping("/product/search")
////    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword) {
////        return ResponseEntity.ok(service.searchProduct(keyword));
////    }
////}
//
//
//
//
//
//
//
//
//
//
//package com.meet.ecom.controller;
//import com.meet.ecom.model.Product;
//import com.meet.ecom.services.ProductServices;
//
//import java.math.BigDecimal;
//import java.util.*;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RequestPart;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
////@CrossOrigin(origins = "http://localhost:5500")
//@CrossOrigin(origins = {
//	    "http://127.0.0.1:5500",
//	    "http://localhost:5500"
//	})
//@RestController
//@RequestMapping("/api")
//public class ProductController {
//	
//	@Autowired
//	ProductServices service;
//	
//
//	@GetMapping("/products")
//
//	public ResponseEntity< List<Product>> getAllProducts()
//	{
//		return new  ResponseEntity<>(service.getAllProducts(),HttpStatus.OK);
//	}
//	
//	
////	@PostMapping("/product")
//	
////	public void addProduct(@RequestBody Product product)
////	{
////		service.addProduct(product);
////	}
//	
//	@GetMapping("/product/{productId}")
//	public ResponseEntity<Product> getProductById(@PathVariable int productId)
//	{
//		Product product = service.getProductById(productId);
//		if(product!=null)
//		return new ResponseEntity(product,HttpStatus.OK);
//		else
//			return new ResponseEntity(HttpStatus.NOT_FOUND);
//			
//	}
//	
//	
////	@PostMapping("/product")
////	public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)
////	{
////		try {
////	        Product prod = service.addProduct(product, imageFile);
////	        System.out.println(prod);
////		return new ResponseEntity<>(prod,HttpStatus.OK);
////		}
////		catch(Exception e) 
////		{
////			return new ResponseEntity<>(e.getMessage() , HttpStatus.INTERNAL_SERVER_ERROR);
////		}
////		
////	}
//	
//	@PostMapping("/product")
//	public ResponseEntity<?> addProduct(
//	        @RequestParam String name,
//	        @RequestParam String brand,
//	        @RequestParam String category,
//	        @RequestParam BigDecimal price,
//	        @RequestParam int quantity,
//	        @RequestParam String description,
//	        @RequestParam MultipartFile imageFile)
//	{
//	    try {
//	        Product product = new Product();
//	        product.setName(name);
//	        product.setBrand(brand);
//	        product.setCategory(category);
//	        product.setPrice(price);
//	        product.setQuantity(quantity);
//	        product.setDescription(description);
//
//	        Product saved = service.addProduct(product, imageFile);
//
//	        return new ResponseEntity<>(saved, HttpStatus.OK);
//	    } 
//	    catch(Exception e) {
//	        return new ResponseEntity<>(e.getMessage(),
//	                HttpStatus.INTERNAL_SERVER_ERROR);
//	    }
//	}
//	
//	
//	@GetMapping("product/{productId}/image")
//	public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId)
//	{
//		Product product = service.getProductById(productId);
//		byte[] imageFile = product.getImageData();
//		
//		return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImagetype())).body(imageFile);
//	}
//	
//	@GetMapping("/product/search")
//	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword)
//	{
//		List<Product> products = service.searchProduct(keyword);
//		return new ResponseEntity<>(products, HttpStatus.OK);
//	}
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//}
