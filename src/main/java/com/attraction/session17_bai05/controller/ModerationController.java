package com.attraction.session17_bai05.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/moderator")
public class ModerationController {

    @DeleteMapping("/comments/{commentId}")
    @Secured("ROLE_GAME_MODERATOR")
    public String deleteComment(@PathVariable String commentId) {
        return "Deleted comment " + commentId;
    }
}

