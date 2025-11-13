package com.example.commentplugin;
import java.util.ArrayList;
import java.util.List;
public class CommentManager {
    private static CommentManager instance;
    private List<String> comments;
    private CommentManager() {
        comments = new ArrayList<>();
        comments.add("// TODO: Сделать...");
        comments.add("// FIXME: Исправить...");
        comments.add("// NOTE: Важно...");
    }

    public static CommentManager getInstance() {
        if (instance == null) {
            instance = new CommentManager();
        }
        return instance;
    }

    public List<String> getComments() {
        return comments;
    }

    public void addComment(String comment) {
        comments.add(comment);
    }

    public void editComment(int index, String newComment) {
        if (index >= 0 && index < comments.size()) {
            comments.set(index, newComment);
        }
    }
}