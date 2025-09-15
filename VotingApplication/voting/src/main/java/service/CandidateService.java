package com.example.voting.service;

import com.example.voting.model.Candidate;
import com.example.voting.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public void voteForCandidate(Long candidateId) {
        Optional<Candidate> candidate = candidateRepository.findById(candidateId);
        candidate.ifPresent(c -> {
            c.setVoteCount(c.getVoteCount() + 1);
            candidateRepository.save(c);
        });
    }
}

