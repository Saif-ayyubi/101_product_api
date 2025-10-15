package in.ashokit.rest;

import in.ashokit.dto.ProductCategoryDto;
import in.ashokit.dto.ProductDto;
import in.ashokit.exception.NoProductCategoriesFound;
import in.ashokit.exception.NoProductsFoundException;
import in.ashokit.response.ApiResponse;
import in.ashokit.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class ProductRestController {

    @Autowired
    private ProductService productService;

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> productCategories() {
        log.debug("method execution started");
        //to get more details how code is executed
        ApiResponse<List<ProductCategoryDto>> response = new ApiResponse<>();
        List<ProductCategoryDto> allCategories = productService.getAllCategories();

        if (allCategories.isEmpty()) {
            throw new NoProductCategoriesFound("Product Categories not Found");
//            log.warn("Products Categories not Available");
//            response.setStatus(200);
//            response.setMessage("No Products Available");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.OK);

        } else {
            response.setStatus(200);
            response.setMessage("Fetched all categories");
            response.setData(allCategories);
            log.debug("method execution completed");
            log.info("Fetched Product Categories successfully");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("products/{categoryId}")
    public ResponseEntity<ApiResponse<List<ProductDto>>> productsByCategory(@PathVariable Long categoryId){
        ApiResponse<List<ProductDto>> response = new ApiResponse<>();
        List<ProductDto> products = productService.getProductsByCategory(categoryId);

        if(products.isEmpty()){

            //we can send error response//

            /*log.warn("Products Not Available with given Category Id");
            response.setStatus(500);
            response.setMessage("Failed to Fetch products");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);*/

            // OR

            //can throw our own Exception
            throw new NoProductsFoundException("No Products Found with Given Category Id");
        }else{
            response.setStatus(200);
            response.setMessage("Fetched all products based on category id");
            response.setData(products);
            log.info("Fetched Product successfully Based on category id");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("productsByName/{name}")
    public ResponseEntity<ApiResponse<List<ProductDto>>> productsByCategory(@PathVariable String name){
        ApiResponse<List<ProductDto>> response = new ApiResponse<>();
        List<ProductDto> products = productService.getProductsByName(name);

        if(products.isEmpty()){
//            log.warn(("products Not Available with Given Name"));
//            response.setStatus(500);
//            response.setMessage("Failed to Fetch products");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);

            throw new NoProductsFoundException("No Products Found with Given Name");
        }else{
            response.setStatus(200);
            response.setMessage("Fetched all products based on name");
            response.setData(products);
            log.info("Fetched Products successfully Based on the Name");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<ProductDto>> product(@PathVariable Long productId){// we use 'ResponseEntity' so
        // that to see response structure very properly w/o 'ResponseEntity' PostMan can't detect what happened with
        // your request.

        ApiResponse<ProductDto> response = new ApiResponse<>();
        ProductDto productDto = productService.getProductById(productId);
        if(productDto != null){
            response.setStatus(200);
            response.setMessage("Fetched products with id");
            response.setData(productDto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }else{
//            log.warn("No Product Found with Given id");
//            response.setStatus(200);
//            response.setMessage("No products Available");
//            response.setData(null);
//            log.info("Fetched Products successfully by product id");
//            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);

            throw new NoProductsFoundException("No Products Found with Given Id");

        }
    }


    //Controller Based Handling
//    @ExceptionHandler(value = Exception.class) //it will execute only when exception occurs only in this class
//    public ResponseEntity<ApiResponse<String>> handleException(Exception e){
//        ApiResponse<String> response = new ApiResponse<>();
//        response.setStatus(500);
//        response.setMessage((e.getMessage()));
//        response.setData(null);
//
//        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
//    }


}
