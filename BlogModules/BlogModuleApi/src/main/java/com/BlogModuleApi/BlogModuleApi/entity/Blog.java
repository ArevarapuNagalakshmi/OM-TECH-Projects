package com.BlogModuleApi.BlogModuleApi.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

    @Entity
    @Table(name = "blogs")
    public class Blog {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String title;

        @Column(columnDefinition = "TEXT")
        private String content;

        // date fields
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Blog() {
        }

        public Blog(String title, String content) {
            this.title = title;
            this.content = content;
        }

        @PrePersist
        public void onCreate() {
            this.createdAt = LocalDateTime.now();
            this.updatedAt = this.createdAt;
        }

        @PreUpdate
        public void onUpdate() {
            this.updatedAt = LocalDateTime.now();
        }

        // ===== getters & setters =====

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
        }

        public LocalDateTime getUpdatedAt() {
            return updatedAt;
        }

        public void setUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
        }
}
