package com.bankaiii.H_ecom.Service;

import com.bankaiii.H_ecom.Entity.Brand;
import com.bankaiii.H_ecom.Entity.Category;
import com.bankaiii.H_ecom.Entity.Prod;
import com.bankaiii.H_ecom.Entity.ProdImage;
import com.bankaiii.H_ecom.Repo.BrandRepo;
import com.bankaiii.H_ecom.Repo.CategoryRepo;
import com.bankaiii.H_ecom.Repo.ProdRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProdService {

    @Autowired
    private ProdRepo prodRepo;

    @Autowired // Inject your Brand Repository
    private BrandRepo brandRepo;

    @Autowired // Inject your Category Repository
    private CategoryRepo categoryRepo;


    public List<Prod> getAllProds() {
        return prodRepo.findAll();
    }

    public Prod getProdById(int id) {
        return prodRepo.findById(id).orElse(new Prod(-1));
    }

    public Prod addOrUpdateProduct(com.bankaiii.H_ecom.Dto.ProdRequestDTO prodDto, MultipartFile imageFile) throws IOException {

        // 1. Fetch related entities using IDs from the DTO
        Brand brand = brandRepo.findById(prodDto.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found for ID: " + prodDto.getBrandId()));

        Category category = categoryRepo.findById(prodDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found for ID: " + prodDto.getCategoryId()));


        // 2. Map DTO data to the Prod entity
        Prod prod = new Prod();
        prod.setName(prodDto.getName());
        prod.setDescription(prodDto.getDescription());
        prod.setPrice(prodDto.getPrice());
        prod.setReleaseDate(prodDto.getReleaseDate());
        prod.setProdAvailable(prodDto.isProdAvailable());
        prod.setStockQuantity(prodDto.getStockQuantity());

        // Set the fetched JPA entities
        prod.setBrand(brand);
        prod.setCategory(category);


        // 3. Create and link ProdImage (Your existing logic)
        ProdImage prodImage = new ProdImage();
        prodImage.setName(imageFile.getOriginalFilename());
        prodImage.setType(imageFile.getContentType());
        prodImage.setData(imageFile.getBytes());

        prodImage.setProd(prod);
        prod.setProdImage(prodImage);

        // 4. Save the parent entity (Prod)
        return prodRepo.save(prod);
    }

    public void deleteProduct(int id) {
        prodRepo.deleteById(id);
        return;
    }

    public List<Prod> searchProduct(String keyword) {
        return prodRepo.searchProducts(keyword);
    }
}
