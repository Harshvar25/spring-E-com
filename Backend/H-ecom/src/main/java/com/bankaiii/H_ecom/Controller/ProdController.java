package com.bankaiii.H_ecom.Controller;

import com.bankaiii.H_ecom.Entity.Prod;
import com.bankaiii.H_ecom.Service.ProdService;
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
public class ProdController {

    @Autowired
    private ProdService prodService;

    @GetMapping("/products")
    public ResponseEntity<List<Prod>> getAllProd(){
        return new ResponseEntity<>(prodService.getAllProds(), HttpStatus.ACCEPTED);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<?> getProdById(@PathVariable int id){
        Prod prod = prodService.getProdById(id);
        if(prod.getId() > 0){
            return new ResponseEntity<>(prod, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("product/{prodId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int prodId){
        Prod prod = prodService.getProdById(prodId);
        return new ResponseEntity<>(prod.getProdImage().getData(), HttpStatus.OK);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart com.bankaiii.H_ecom.Dto.ProdRequestDTO prodDto, @RequestPart MultipartFile imageFile){
        Prod savedProd = null ;
        try{
            // Pass the DTO to the service
            savedProd = prodService.addOrUpdateProduct(prodDto, imageFile);
            return new ResponseEntity<>(savedProd, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,@RequestPart com.bankaiii.H_ecom.Dto.ProdRequestDTO prodDto, @RequestPart MultipartFile imageFile){
        Prod updatedProduct = null;
        try{
            updatedProduct = prodService.addOrUpdateProduct(prodDto,imageFile);
            return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
        } catch ( IOException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Prod prod = prodService.getProdById(id);
        if(prod != null){
            prodService.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Prod>> searchProduct(@RequestParam String keyword){
        List<Prod> prods = prodService.searchProduct(keyword);
        return new ResponseEntity<>(prods,HttpStatus.OK);
    }

}
