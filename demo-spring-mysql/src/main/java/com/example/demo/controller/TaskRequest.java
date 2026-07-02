package com.example.demo.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Corps de requête pour créer/modifier une tâche.
 * On ne référence l'utilisateur et la catégorie que par leur id,
 * pour éviter d'avoir à envoyer l'objet complet.
 */
public class TaskRequest {

    @NotBlank(message = "Le titre est obligatoire")
    private String title;

    private boolean done;

    @NotNull(message = "userId est obligatoire")
    private Long userId;

    private Long categoryId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
