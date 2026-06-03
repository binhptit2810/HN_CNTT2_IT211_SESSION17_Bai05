package com.attraction.session17_bai05.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/games")
public class GameController {

    @PostMapping("/{gameId}/play")
    @PreAuthorize("hasAnyRole('PLAYER','ADMIN') and #gameId != null and !#gameId.isBlank()")
    public String playGame(@PathVariable String gameId) {
        return "Playing game: " + gameId;
    }

    @PostMapping("/{gameId}/purchase")
    @PreAuthorize("hasAnyRole('PLAYER','ADMIN') and #request != null and #request.quantity() > 0")
    public String purchaseItem(@PathVariable String gameId, @RequestBody PurchaseRequest request) {
        return "Purchased " + request.quantity() + " of item " + request.itemId() + " in game " + gameId;
    }

    @PostMapping("/{gameId}/comments")
    @PreAuthorize("hasAnyRole('PLAYER','ADMIN') and #request != null and #request.content() != null and #request.content().length() <= 500")
    public String addComment(@PathVariable String gameId, @RequestBody CommentRequest request) {
        return "Comment added to game " + gameId;
    }

    public record PurchaseRequest(String itemId, int quantity) {
    }

    public record CommentRequest(String content) {
    }
}

