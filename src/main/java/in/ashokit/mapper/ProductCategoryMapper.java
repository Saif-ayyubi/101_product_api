package in.ashokit.mapper;

import in.ashokit.dto.ProductCategoryDto;
import in.ashokit.entity.ProductCategory;
import org.modelmapper.ModelMapper;

public class ProductCategoryMapper {//map entity obj. to dto and vice versa

    public static final ModelMapper mapper = new ModelMapper();

    public static ProductCategoryDto convertToDto(ProductCategory productCategory){
        return mapper.map(productCategory, ProductCategoryDto.class);
    }

    public static ProductCategory convertToEntity(ProductCategoryDto categoryDto){
        return mapper.map(categoryDto,ProductCategory.class);
    }
}
