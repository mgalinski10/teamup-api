package com.teamup.backend.domain.model.comment;

import com.teamup.backend.domain.model.event.EventId;
import com.teamup.backend.domain.model.user.UserId;

public class Comment {
    private CommentId id;
    private CommentContent content;
    private UserId authorId;
    private EventId eventId;

    public Comment(CommentId id, CommentContent content, UserId authorId, EventId eventId) {
        this.id = id;
        this.content = content;
        this.authorId = authorId;
        this.eventId = eventId;
    }

    public void updateContent(CommentContent newContent, UserId editorId) {
        if (!authorId.equals(editorId)) {
            throw new IllegalArgumentException("Only author can edit a comment.");
        }

        this.content = newContent;
    }

    public CommentId getId() {
        return id;
    }

    public CommentContent getContent() {
        return content;
    }

    public UserId getAuthorId() {
        return authorId;
    }

    public EventId getEventId() {
        return eventId;
    }
}
