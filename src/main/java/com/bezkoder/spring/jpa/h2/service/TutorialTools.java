package com.bezkoder.spring.jpa.h2.service;

import com.bezkoder.spring.jpa.h2.model.Tutorial;
import com.bezkoder.spring.jpa.h2.repository.TutorialRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TutorialTools {

    private final TutorialRepository tutorialRepository;

    public TutorialTools(TutorialRepository tutorialRepository) {
        this.tutorialRepository = tutorialRepository;
    }

    @Tool(description = "Get all tutorials stored in the database")
    public List<Tutorial> getAllTutorials() {
        return tutorialRepository.findAll();
    }

    @Tool(description = "Find tutorials filtered by their published status (true or false)")
    public List<Tutorial> getTutorialsByPublishedStatus(
            @ToolParam(description = "True for published tutorials, false for unpublished") boolean published) {
        return tutorialRepository.findByPublished(published);
    }

    @Tool(description = "Search for tutorials whose title contains a specific keyword")
    public List<Tutorial> searchTutorialsByTitle(
            @ToolParam(description = "Keyword to search in tutorial titles") String keyword) {
        return tutorialRepository.findByTitleContainingIgnoreCase(keyword);
    }

    @Tool(description = "Create and save a new tutorial in the database")
    public Tutorial createTutorial(
            @ToolParam(description = "Title of the tutorial") String title,
            @ToolParam(description = "Description of the tutorial") String description,
            @ToolParam(description = "Whether the tutorial is published") boolean published) {
        return tutorialRepository.save(new Tutorial(title, description, published));
    }

    @Tool(description = "Delete a tutorial by its numeric ID")
    public String deleteTutorial(
            @ToolParam(description = "The ID of the tutorial to delete") long id) {
        if (!tutorialRepository.existsById(id)) {
            return "Tutorial not found with ID: " + id;
        }
        tutorialRepository.deleteById(id);
        return "Successfully deleted tutorial with ID: " + id;
    }
}
