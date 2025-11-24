package com.BlogModuleApi.BlogModuleApi.controller;



import com.BlogModuleApi.BlogModuleApi.entity.Blog;
import com.BlogModuleApi.BlogModuleApi.llm.BlogLLMService;
import com.BlogModuleApi.BlogModuleApi.service.BlogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002"})
public class BlogController {

    private final BlogService blogService;
    private final BlogLLMService blogLLMService;

    public BlogController(BlogService blogService, BlogLLMService blogLLMService) {
        this.blogService = blogService;
        this.blogLLMService = blogLLMService;
    }

    // List all blogs
    @GetMapping
    public List<Blog> getAllBlogs() {
        return blogService.getAllBlogs();
    }

    // Get single blog by id
    @GetMapping("/{id}")
    public Blog getBlog(@PathVariable Long id) {
        return blogService.getBlogById(id);
    }

    // Create new blog
    @PostMapping
    public Blog createBlog(@RequestBody Blog blog) {
        return blogService.createBlog(blog);
    }

    // Update blog
    @PutMapping("/{id}")
    public Blog updateBlog(@PathVariable Long id, @RequestBody Blog blog) {
        return blogService.updateBlog(id, blog);
    }

    // Delete blog
    @DeleteMapping("/{id}")
    public void deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
    }

    // Generate content using LLM
    @GetMapping("/ai-generate")
    public String generateContent(@RequestParam String topic) {
        return blogLLMService.generateContent(topic);
    }
}
