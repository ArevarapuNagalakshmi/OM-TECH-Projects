package com.BlogModuleApi.BlogModuleApi.repository;

import com.BlogModuleApi.BlogModuleApi.entity.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface BlogRepository extends JpaRepository<Blog,Long> {
}
