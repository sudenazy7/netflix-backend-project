package com.netflix.netflix.controller;

import com.netflix.netflix.repository.ContentRepository;
import com.netflix.netflix.entity.Content;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contents")
public class ContentController {

    private final ContentRepository contentRepository;

    public ContentController(ContentRepository contentRepository) {
        this.contentRepository = contentRepository;
    }

    /* 3. Top 5 most watched contents */
    @GetMapping("/top-watched")
    public List<Object[]> getTop5MostWatchedContents() {
        return contentRepository.findTop5MostWatchedContents();
    }

    /* 4. Watch history details */
    @GetMapping("/watch-history")
    public List<Object[]> getWatchHistoryDetails() {
        return contentRepository.findWatchHistoryDetails();
    }

    /* 5. Contents with avg rating > 4 */
    @GetMapping("/highly-rated")
    public List<Object[]> getHighlyRatedContents() {
        return contentRepository.findHighlyRatedContents();
    }

    /* 7. Count contents by type */
    @GetMapping("/count-by-type")
    public List<Object[]> countContentsByType() {
        return contentRepository.countContentsByType();
    }

    /* 9. Contents never watched */
    @GetMapping("/never-watched")
    public List<String> getNeverWatchedContents() {
        return contentRepository.findNeverWatchedContents();
    }

    /* (Opsiyonel) All contents */
    @GetMapping
    public List<Content> getAllContents() {
        return contentRepository.findAll();
    }
}
