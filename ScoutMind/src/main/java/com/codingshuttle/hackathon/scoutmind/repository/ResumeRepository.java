package com.codingshuttle.hackathon.scoutmind.repository;

import com.codingshuttle.hackathon.scoutmind.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {
    Optional<Resume> findByUserId(Long userId);

    /** Get the most recent resume for a user */
    Optional<Resume> findFirstByUserIdOrderByIdDesc(Long userId);
}
