package doctintuc.com.websitedoctintuc.adapter.web.rest;

import doctintuc.com.websitedoctintuc.domain.dto.NewsDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Validated
@Tag(name = "News Resource")
public interface NewsResource {

    @Operation(summary = "Create news")
    @PostMapping("/admin/create-news")
    ResponseEntity<?> create(@RequestBody NewsDTO newsDTO, HttpServletRequest request);

    @Operation(summary = "Get news by id")
    @GetMapping("/no-auth/get-news/{id}")
    ResponseEntity<?> get(@PathVariable("id") Integer id);

    @Operation(summary = "Update news by id")
    @PostMapping("/admin/news/update/{newsId}")
    ResponseEntity<?> update(@PathVariable("newsId") int newsId, @RequestBody NewsDTO newsDTO, HttpServletRequest request);

    @Operation(summary = "Search all news")
    @GetMapping("/no-auth/search-all_news")
    ResponseEntity<?> searchAll(@RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
                                @RequestParam(name = "size", required = false, defaultValue = "10") Integer size);


    @Operation(summary = "Search all news by admin")
    @GetMapping("/admin/search-all_news")
    ResponseEntity<?> searchAllNewsByAdmin(@RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
                                           @RequestParam(name = "size", required = false, defaultValue = "10") Integer size);

    @Operation(summary = "Search all news")
    @GetMapping("/admin/search-all-not-paginate")
    ResponseEntity<?> searchAllNotPaginate();

    @Operation(summary = "Delete news by id")
    @GetMapping("/admin/delete/{id}")
    ResponseEntity<?> delete(@PathVariable("id") Integer id);


    @Operation(summary = "Get favorite news")
    @GetMapping("/no-auth/favorite-new")
    ResponseEntity<?> getFavoriteNews();

    @Operation(summary = "Get least news")
    @GetMapping("/no-auth/least-new")
    ResponseEntity<?> getLeastNews();

    @Operation(summary = "Paginate home page")
    @GetMapping("/no-auth/paginate-home")
    ResponseEntity<?> paginateHomePage(@RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
                                       @RequestParam(name = "size", required = false, defaultValue = "10") Integer size);

    @Operation(summary = "Update view count")
    @GetMapping("/no-auth/set-view/{id}")
    ResponseEntity<?> setView(@PathVariable("id") Integer id);

    @Operation(summary = "Filter news by category id")
    @GetMapping("/no-auth/filter-new/{categoryId}")
    ResponseEntity<?> filterNewByCategory(@PathVariable(value = "categoryId") Integer categoryId,
                                          @RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
                                          @RequestParam(name = "size", required = false, defaultValue = "10") Integer size,
                                          @RequestParam(name = "author", required = false) String author,
                                          @RequestParam(name = "title", required = false) String title,
                                          @RequestParam(name = "filter", required = false) String filter);


    @Operation(summary = "News search")
    @GetMapping("/no-auth/search-news")
    ResponseEntity<?> filterNewByCategory(@RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
                                          @RequestParam(name = "size", required = false, defaultValue = "10") Integer size,
                                          @RequestParam(name = "key") String key);

    @Operation(summary = "Count record news")
    @GetMapping("/admin/count-record_news")
    ResponseEntity<?> countRecordNews();

    @Operation(summary = "Save news watched")
    @GetMapping("/no-auth/save-news-watched/{newsId}")
    ResponseEntity<?> saveNewsWatched(@PathVariable int newsId, HttpServletRequest request);

    @Operation(summary = "Get all news watched")
    @GetMapping("/user/get-all-news-watched")
    ResponseEntity<?> getAllNewsWatched(HttpServletRequest request);
}
