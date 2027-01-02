package com.codesnippet.ecom.service;

import com.codesnippet.ecom.Entity.Product;
import com.codesnippet.ecom.Repository.ProductRepository;
import com.codesnippet.ecom.Service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    ProductRepository productRepository;
    @InjectMocks
    ProductService productService;


    @Test
    void addproductshouldaddsuccessfully()
    {
        System.out.println("This is my first unit  test");
        Product product=new Product();
        Mockito.when(productRepository.save(product)).thenReturn(product);
        product.setId(1);
        product.setName("Laptop");
        product.setStock(4);
        product.setDescription("This is a laptop");
        product.setPrice(50000);
       Product addproduct= productService.addProduct(product);
        Assertions.assertEquals(product.getId(),addproduct.getId());
        Assertions.assertEquals(1,addproduct.getId());
        Assertions.assertNotNull(product);
    }

}