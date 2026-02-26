package com.example.rentvideo.controller;

import com.example.rentvideo.model.Video;
import com.example.rentvideo.service.VideoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public List<Video> getAll() {
        return videoService.getAllVideos();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Video add(@RequestBody Video video) {
        return videoService.addVideo(video);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Video update(@PathVariable Long id,
                        @RequestBody Video video) {
        return videoService.updateVideo(id, video);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        videoService.deleteVideo(id);
    }
}