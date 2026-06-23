package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.entity.Candidate;
import com.codingshuttle.hackathon.scoutmind.entity.Job;

public interface AiExplanationService {
    String generateExplanation(Job job, Candidate candidate);
}
