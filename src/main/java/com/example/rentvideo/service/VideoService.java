package com.example.rentvideo.service;

import com.example.rentvideo.model.Video;
import com.example.rentvideo.repository.VideoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VideoService {

    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public Video addVideo(Video video) {
        return videoRepository.save(video);
    }

    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    public Video updateVideo(Long id, Video video) {
        Video existing = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        existing.setTitle(video.getTitle());
        existing.setDirector(video.getDirector());
        existing.setGenre(video.getGenre());
        existing.setAvailable(video.getAvailable());

        return videoRepository.save(existing);
    }

    public void deleteVideo(Long id) {
        videoRepository.deleteById(id);
    }
}