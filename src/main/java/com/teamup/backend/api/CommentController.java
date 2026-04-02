package com.teamup.backend.api;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.teamup.backend.api.request.CreateCommentRequest;
import com.teamup.backend.api.request.UpdateCommentRequest;
import com.teamup.backend.application.comment.CommentService;
import com.teamup.backend.application.comment.dto.CommentDto;

@RestController
@RequestMapping("/api/v1/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<CommentDto> createComment(
            @AuthenticationPrincipal UUID userId, @RequestBody CreateCommentRequest request) {
        CommentDto response = commentService.createComment(request.eventId(), userId, request.content());

        URI location = URI.create("/api/v1/comments/" + response.id());

        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CommentDto>> getCommentsByEvent(@RequestParam UUID eventId) {
        List<CommentDto> response = commentService.getAllComments(eventId);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{commentId}")
    public ResponseEntity<CommentDto> updateComment(
            @AuthenticationPrincipal UUID userId,
            @PathVariable UUID commentId,
            @RequestBody UpdateCommentRequest request) {
        CommentDto response = commentService.updateComment(commentId, userId, request.content());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(@AuthenticationPrincipal UUID userId, @PathVariable UUID commentId) {
        commentService.deleteComment(commentId, userId);

        return ResponseEntity.noContent().build();
    }
}
