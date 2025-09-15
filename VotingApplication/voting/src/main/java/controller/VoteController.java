package com.example.voting.controller;

import com.example.voting.model.Candidate;
import com.example.voting.service.CandidateService;
import com.example.voting.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class VoteController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private UserService userService;

    @GetMapping("/vote")
    public String showVotingPage(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/";
        }

        if (userService.hasUserVoted(userId)) {
            return "redirect:/result";
        }

        List<Candidate> candidates = candidateService.getAllCandidates();
        model.addAttribute("candidates", candidates);
        return "vote";
    }

    @PostMapping("/vote")
    public String submitVote(@RequestParam Long candidateId, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null || userService.hasUserVoted(userId)) {
            return "redirect:/";
        }

        candidateService.voteForCandidate(candidateId);
        userService.markUserAsVoted(userId);
        return "redirect:/result";
    }

    @GetMapping("/result")
    public String showResults(Model model) {
        List<Candidate> candidates = candidateService.getAllCandidates();
        model.addAttribute("candidates", candidates);
        return "result";
    }
}

