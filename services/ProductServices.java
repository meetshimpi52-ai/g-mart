package com.meet.ecom.services;



import com.meet.ecom.model.Product;
import com.meet.ecom.repository.ProductRepo;
//import com.telusko.ecomproj.model.Product;
//import com.telusko.ecomproj.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductServices {

    @Autowired
    private ProductRepo repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProduct(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImagetype(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());

        return repo.save(product);
    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {

        product.setImageName(imageFile.getOriginalFilename());
        product.setImagetype(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }


    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}








































//
//import java.io.IOException;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.meet.ecom.model.Product;
//import com.meet.ecom.repository.ProductRepo;
//
//@Service
//public class ProductServices {
//
//	@Autowired 
//	ProductRepo repo;
//	
//	// showing all product in data  base
//	public List<Product> getAllProducts() {
//		return repo.findAll();
//	}
//
//	// adding the product in database
////	public void addProduct(Product product) {
////		repo.save(product);
////		}
//	
//	
//	// adding the product in database
//	public void updateProduct(Product product) {
//		repo.save(product);
//	}
//
//	public Product getProductById(int productId) {
//		
//		return repo.findById(productId).orElse(null);
//	}
//
//	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
//		
//		product.setImageName(imageFile.getOriginalFilename());
//		product.setImagetype(imageFile.getContentType());
//		product.setImageData(imageFile.getBytes());
//		return repo.save(product);
//		// TODO Auto-generated method stub
//		
//	}
//
//	public List<Product> searchProduct(String keyword) {
//		return repo.searchProducts(keyword);
//	}
//	
//	
//	    
//	    public Product saveProduct(Product product) {
//	        return repo.save(product);
//	    }
//
//	
//	
//
//}
