package com.BlogModuleApi.BlogModuleApi.service;

import com.BlogModuleApi.BlogModuleApi.entity.Blog;
import com.BlogModuleApi.BlogModuleApi.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogServiceImpl implements BlogService{
    private final BlogRepository blogRepository;

    public BlogServiceImpl(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    @Override
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    @Override
    public Blog getBlogById(Long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id: " + id));
    }

    @Override
    public Blog createBlog(Blog blog) {
        return blogRepository.save(blog);
    }



    @Override
    public Blog updateBlog(Long id, Blog updatedBlog) {
        Blog existing = getBlogById(id);
        existing.setTitle(updatedBlog.getTitle());
        existing.setContent(updatedBlog.getContent());
        return blogRepository.save(existing);
    }

    @Override
    public void deleteBlog(Long id) {
        blogRepository.deleteById(id);
    }
}

