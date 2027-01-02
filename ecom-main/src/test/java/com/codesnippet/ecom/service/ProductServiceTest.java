package com.codesnippet.ecom.service;

import com.codesnippet.ecom.Entity.Product;
import com.codesnippet.ecom.Repository.ProductRepository;
import com.codesnippet.ecom.Service.ProductService;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.*;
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

    @BeforeAll
    static void before()

    {
        System.out.println("Before all testing");
    }
    @BeforeEach
    void beforeeach()

    {
        System.out.println("Before each testing");
    }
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
        assertEquals(1,addproduct.getId());
        Assertions.assertNotNull(product);
    }
    @Test
    void addproductshouldaddsuccessfully1()
    {
        System.out.println("This is my first unit  test");
        Product product=new Product();
        Mockito.when(productRepository.save(product)).thenReturn(product);
        product.setId(1);
        product.setName("Laptop");
        product.setStock(4);
        product.setDescription("This is a laptop");
        product.setPrice(500);
        Product addproduct= productService.addProduct(product);
        Assertions.assertEquals(product.getId(),addproduct.getId());
        assertEquals(1,addproduct.getId());
        Assertions.assertNotNull(product);
    }
    @Test
    void addproductshouldaddsuccessfully2()
    {
        System.out.println("This is my first unit  test");
        Product product=new Product();
        Mockito.when(productRepository.save(product)).thenReturn(product);
        product.setId(1);
        product.setName("Desktop");
        product.setStock(4);
        product.setDescription("This is a laptop");
        product.setPrice(50000);
        Product addproduct= productService.addProduct(product);
        Assertions.assertEquals(product.getId(),addproduct.getId());
        assertEquals(1,addproduct.getId());
        Assertions.assertNotNull(product);
    }

    @AfterAll
    static void after()

    {
        System.out.println("After all testing");
    }
    @AfterEach
    void aftereach()

    {
        System.out.println("After each testing");
    }

}