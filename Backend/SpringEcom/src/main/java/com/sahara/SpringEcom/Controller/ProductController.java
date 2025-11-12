package com.sahara.SpringEcom.Controller;

import com.sahara.SpringEcom.Entity.Product;
import com.sahara.SpringEcom.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;


    //    we can use ResponseEntity to return http status alongside the data in the following way
    //    this /products is for returning list of Product
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
      return new ResponseEntity<>(productService.getProducts(), HttpStatus.ACCEPTED);
    }
    // this /product/{id} is for getting a specific product using it's ID
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id){
        Product product = productService.getProdById(id);

        if(product.getId() > 0)
            return new ResponseEntity<>(product,HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    // this /product/{prodId}/image is to retrieve image of a specific product
    @GetMapping("product/{prodId}/image")
    public ResponseEntity<byte[]> getImagebyProdId(@PathVariable int prodId){
        Product product = productService.getProdById(prodId);
        return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
    }

//    adding images and product details as two different parameter but later will merge them both
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product savedProd = null ;
        try{
            savedProd = productService.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(savedProd, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product updatedProduct = null;
        try{
            updatedProduct = productService.addOrUpdateProduct(product,imageFile);
            return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
        } catch ( IOException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product = productService.getProdById(id);
        if(product != null){
            productService.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> prods = productService.searchProduct(keyword);
        return new ResponseEntity<>(prods,HttpStatus.OK);
    }

}
