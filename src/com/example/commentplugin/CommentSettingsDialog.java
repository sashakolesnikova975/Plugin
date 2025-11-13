package com.example.commentplugin;
import javax.swing.*;
import java.awt.*;
import java.util.List;
public class CommentSettingsDialog extends JDialog {

    private DefaultListModel<String> listModel;
    private JList<String> commentList;
    public CommentSettingsDialog(JFrame parent) {
        super(parent, "Настройки комментариев", true);
        setSize(400, 300);
        setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();
        List<String> comments = CommentManager.getInstance().getComments();
        for (String c : comments) listModel.addElement(c);

        commentList = new JList<>(listModel);
        add(new JScrollPane(commentList), BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel();
        JButton addButton = new JButton("Добавить");
        JButton editButton = new JButton("Редактировать");
        JButton removeButton = new JButton("Удалить");

        addButton.addActionListener(e -> {
            String newComment = JOptionPane.showInputDialog(this, "Введите новый комментарий:");
            if (newComment != null && !newComment.isEmpty()) {
                listModel.addElement(newComment);
                CommentManager.getInstance().addComment(newComment);
            }
        });

        editButton.addActionListener(e -> {
            int index = commentList.getSelectedIndex();
            if (index >= 0) {
                String updated = JOptionPane.showInputDialog(this, "Редактировать комментарий:", listModel.get(index));
                if (updated != null && !updated.isEmpty()) {
                    listModel.set(index, updated);
                    CommentManager.getInstance().editComment(index, updated);
                }
            }
        });

        removeButton.addActionListener(e -> {
            int index = commentList.getSelectedIndex();
            if (index >= 0) {
                listModel.remove(index);
                CommentManager.getInstance().getComments().remove(index);
            }
        });

        buttonsPanel.add(addButton);
        buttonsPanel.add(editButton);
        buttonsPanel.add(removeButton);
        add(buttonsPanel, BorderLayout.SOUTH);
    }
}