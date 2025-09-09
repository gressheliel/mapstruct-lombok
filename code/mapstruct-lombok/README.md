## Instalar Plugin de Mapper
- Settings -> Plugins -> MapStruct Suport -> Install
- Para obtener el predictivo de los mappers(source, target)
- Si no tiene get/set no funciona el predictivo
```
    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "creationDate", target = "creationDate")
```

## Generar SQL ṕara datos de prueba
- www.mockaroo.com

## Mapeos Personalizados
- El DTO de Category no tiene el status
- Cuando dan un DTO Category, debe consultar cual es el status, para mapearse al Entity
- Se modifica el método : Category toEntity(GetCategory getCategory);
- CategoryMapper Cambia de interface a abstract class
``` 
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "name", target = "name"),
    })
    GetCategory toGetDTO(Category category);

    @InheritInverseConfiguration
    Category toEntity(GetCategory getCategory);

    List<GetCategory> toGetCategoryList(List<Category> categoriesList);
    List<Category> toEntityList(List<GetCategory> getCategoryList);
}
```

``` 
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class CategoryMapper {

    @Autowired
    private CategoryRepository categoryRepository;

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "name", target = "name"),
    })
    abstract GetCategory toGetDTO(Category category);

    //@InheritInverseConfiguration
    Category toEntity(GetCategory getCategory){
        if (Objects.isNull(getCategory) ) {
            return null;
        }

        Category categoryInDB = categoryRepository.
                findById(getCategory.getId())
                .orElse(null);

        if(Objects.isNull(categoryInDB)){
            return null;
        }

        return categoryInDB;
    }

    abstract List<GetCategory> toGetCategoryList(List<Category> categoriesList);
    abstract List<Category> toEntityList(List<GetCategory> getCategoryList);
}
```

## MapStruct sin frameworks
- Se omite : componentModel = MappingConstants.ComponentModel.SPRING 
- @Mapper(componentModel = MappingConstants.ComponentModel.SPRING) -> @Mapper()
- Se crea el mapper de la siguiente forma Ej : en ProductMapper
```         
    public static final ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);
```
- Donde se utilice se inyecta el mapper, sin el @Autowired, o sin el  @RequiredArgsConstructor
```
    private final ProductMapper productMapper = ProductMapper.INSTANCE;
```
