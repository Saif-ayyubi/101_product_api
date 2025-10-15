package in.ashokit.service;

import in.ashokit.dto.ProductCategoryDto;
import in.ashokit.dto.ProductDto;
import in.ashokit.entity.Product;
import in.ashokit.entity.ProductCategory;
import in.ashokit.mapper.ProductCategoryMapper;
import in.ashokit.mapper.ProductMapper;
import in.ashokit.repo.ProductCategoryRepo;
import in.ashokit.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductCategoryRepo categoryRepo;

    @Autowired
    private ProductRepo productRepo;

    @Override
    public List<ProductCategoryDto> getAllCategories() {

        /*
        List<ProductCategoryDto> dtoList = new ArrayList<>();
       List<ProductCategory> entities = categoryRepo.findAll();
        entities.forEach(pc -> {
           ProductCategoryDto productCategoryDto = ProductCategoryMapper.convertToDto(pc);
            dtoList.add(productCategoryDto);
        });
        return dtoList;
         */

        //OR

        System.out.println(categoryRepo.findAll());

       return categoryRepo.findAll()   //get list of entities
                .stream()    //get each entity
                .map(ProductCategoryMapper::convertToDto)   // converting each entity by mapper to mapper
                .collect(Collectors.toList());   //collect all dtos in one list here i.e. List<ProductCategoryDto>
    }

    @Override
    public List<ProductDto> getProductsByCategory(Long categoryId) {
        return productRepo.findByCategoryCategoryId(categoryId)
                            .stream()
                            .map(ProductMapper::convertToDto)
                            .toList();
    }


    @Override
    public List<ProductDto> getProductsByName(String productName) {

        return productRepo.findByProductNameContainingIgnoreCase(productName)
                .stream()
                .map(ProductMapper::convertToDto)
                .toList();
    }

    @Override
    public ProductDto getProductById(Long productId) {
        return productRepo.findById(productId)
                .map(ProductMapper::convertToDto)
                .orElse(null);
    }
}
