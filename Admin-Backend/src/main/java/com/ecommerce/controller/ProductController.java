package com.ecommerce.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.Product;
import com.ecommerce.service.ImageStorageService;
import com.ecommerce.service.ProductService;
@RestController 
@RequestMapping("/api/products") 
public class ProductController {
    private final ProductService productservice;
    private final ImageStorageService imageStorageService;

    public ProductController(ProductService productservice,ImageStorageService imageStorageService) {
        this.productservice = productservice;
        this.imageStorageService=imageStorageService;
    }

    //adding request to store data in DB
    @PostMapping("/add")
    public Product saving( @RequestBody Product product){
        return productservice.addProduct(product);
    }

    //storing image in db
    @PostMapping("/uploadimage")
    public String uploadImage(@RequestParam("file") MultipartFile file) throws IOException{
        String imagepath=imageStorageService.storeImage(file);
        return "image received: "+imagepath;
    }
    //Get All products
    @GetMapping 
    public List<Product> displayAllProducts(){
        return productservice.getAllProducts();
    }
    //get product by id
    @GetMapping("/{id}")
    public Product displayproductbyId(@PathVariable Long id){

        return productservice.getProductById(id).orElseThrow(()->new RuntimeException("Product not found"));
    }
    //update product by id
    @PutMapping("/{id}")
    public Product updateById(@PathVariable Long id,@RequestBody Product updateproProduct){
        return productservice.updateProduct(id, updateproProduct);
    }
    //Delete product by id
    @DeleteMapping ("/{id}")
    public void deleteById(@PathVariable Long id){
       productservice.DeleteById(id);
    }
    //get stock by id
    @GetMapping("/{id}/stock")
    public Integer getproductstock(@PathVariable Long id)
    {
        return productservice.getstockbyid(id);
    } 
    //add new stock to exisying stock
    @PutMapping("/{id}/stock/add/{newquantity}")
    public Product addnewstockbyid(@PathVariable Long id, @PathVariable Integer newquantity)
    {
        return productservice.addstockbyid(id,newquantity);
    }
    //update existing stock
    @PutMapping("/{id}/stock/update/{updatedquantity}")
    public Product updatestockbyid(@PathVariable Long id,@PathVariable Integer updatedquantity)
    {
        return productservice.updatestockbyid(id,updatedquantity);
    }
    //check stock availability
    @GetMapping("/{id}/stock/check/{quantity}")
    public Boolean checkavailability(@PathVariable Long id,@PathVariable Integer quantity)
    {
        return productservice.checkstockbyid(id, quantity);
    }
    
}
