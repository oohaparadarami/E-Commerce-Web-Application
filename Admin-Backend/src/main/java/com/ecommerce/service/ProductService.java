package com.ecommerce.service;
import java.lang.RuntimeException;
import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;

@Service 
public class ProductService {
    private final ProductRepository productrepository;
    //Creating Dependency injection of DB Repository
    public ProductService(ProductRepository productrepository)
    {
        this.productrepository = productrepository;
    }

    //Adding product to DB
    public Product addProduct(Product product)
    {
        return productrepository.save(product);
    }

    //Getting All products from DB
    public List<Product> getAllProducts()
    {
        return productrepository.findAll();
    }

    //Getting a product with id
    public Optional<Product> getProductById(Long id)
    {
        return productrepository.findById(id);
    }

    //Updating the product record by taking the new record
    public Product updateProduct(Long id,Product updateProduct){
        Product existingProduct=productrepository.findById(id).orElseThrow(()->new RuntimeException( "Product not Found!"));
        existingProduct.setName(updateProduct.getName());
        existingProduct.setDescription(updateProduct.getDescription());
        existingProduct.setCategory(updateProduct.getCategory());
        existingProduct.setPrice(updateProduct.getPrice());
        existingProduct.setStock(updateProduct.getStock());
        existingProduct.setimagepath(updateProduct.getimagepath());
        return productrepository.save(existingProduct);
    }

    //Deleting the product using id
    public void DeleteById(Long id)
    {
        productrepository.deleteById(id);
    }

    //Stock management functionality
    //get stock
    public Integer getstockbyid(Long id)
    {
        Product product=productrepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        if(product.getStock()==null||product.getStock()<=0)
        {
            throw new IllegalStateException("Invalid stock value");
        }
        return product.getStock();
    }
    //Add newstock to existing stock
    public Product addstockbyid(Long id,Integer quantity)
    {
        if(quantity==null||quantity<=0)
        {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        Product product=productrepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        product.setStock(product.getStock()+quantity);
        return productrepository.save(product);
    }
    //updating existing stock by id
    public Product updatestockbyid(Long id,Integer quantity)
    {
        if(quantity==null||quantity<0)
        {
            throw new IllegalArgumentException("stack cannot be negative");
        }
        Product product=productrepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        product.setStock(quantity);
        return productrepository.save(product);
    }
    //checking stock availability
    public Boolean checkstockbyid(Long id,Integer quantity)
    {
         if(quantity==null||quantity<=0)
        {
            throw new IllegalArgumentException("Requested quantity must be greater than zero");
        }
        Product product=productrepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));   
        return product.getStock()>=quantity;
    }
}

