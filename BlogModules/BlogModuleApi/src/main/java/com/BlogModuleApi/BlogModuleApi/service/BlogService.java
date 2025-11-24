package com.BlogModuleApi.BlogModuleApi.service;

import com.BlogModuleApi.BlogModuleApi.entity.Blog;

import java.util.List;

public interface BlogService {
    List<Blog> getAllBlogs();

    Blog getBlogById(Long id);

    Blog createBlog(Blog blog);

    Blog updateBlog(Long id, Blog blog);

    void deleteBlog(Long id);
}
