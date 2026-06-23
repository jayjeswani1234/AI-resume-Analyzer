package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.dto.RecommendedJobResponse;
import com.codingshuttle.hackathon.scoutmind.entity.User;

import java.util.List;

public interface CandidateJobRecommendationService {
    List<RecommendedJobResponse> getRecommendations(User user, int topK, Double minScore, String locationFilter);

    String getExplanation(Long userId, Long jobId);
}
