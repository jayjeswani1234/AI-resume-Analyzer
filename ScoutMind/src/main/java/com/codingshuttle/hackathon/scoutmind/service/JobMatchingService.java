package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.dto.MatchedCandidateDTO;

import java.util.List;

public interface JobMatchingService {
    List<MatchedCandidateDTO> getMatchedCandidates(Long jobId, int topK, String recruiterEmail);
}
