package doctintuc.com.websitedoctintuc.adapter.web.rest;

import doctintuc.com.websitedoctintuc.domain.dto.CategoryDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Validated
@Tag(name = "Category Resource")
public interface CategoryResource {

    @Operation(summary = "Get all category")
    @GetMapping("/admin/search-category")
    ResponseEntity<?> searchPageCategory(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                     @RequestParam(name = "size", defaultValue = "10") Integer size);

    @Operation(summary = "Create new category")
    @PostMapping("/admin/create-category")
    ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO , HttpServletRequest request);


    @Operation(summary = "Get category by id")
    @GetMapping("/admin/get-category/{id}")
    ResponseEntity<?> getCategory(@PathVariable("id") Integer id);

    @Operation(summary = "Edit category by id")
    @PostMapping("/admin/update-category/{id}")
    ResponseEntity<?> updateCategory(@PathVariable("id") Integer id,
                                     @RequestBody(required = false) CategoryDTO categoryDTO,
                                     HttpServletRequest request);

    @Operation(summary = "Delete category by id")
    @PostMapping("/admin/delete-category/{id}")
    ResponseEntity<?> deleteCategory(@PathVariable("id") Integer id);

    @Operation(summary = "Get all category")
    @GetMapping("/no-auth/search-category")
    ResponseEntity<?> getAllCategory();
}
