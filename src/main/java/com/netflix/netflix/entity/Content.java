package com.netflix.netflix.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "contents")
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(name = "content_type")
    private String contentType;

    @Column(name = "release_year")
    private int releaseYear;

    private int duration;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // getter & setter
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContentType() {
        return contentType;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public int getDuration() {
        return duration;
    }

    public Category getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
