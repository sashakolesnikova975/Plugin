package com.example.commentplugin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Comment Inserter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea();
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Панель кнопок
        JPanel panel = new JPanel();
        JButton insertButton = new JButton("Вставить комментарий (Ctrl+I)");
        JButton settingsButton = new JButton("Настройки (Ctrl+S)");

        // Действие вставки комментария
        Action insertAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object[] options = CommentManager.getInstance().getComments().toArray();
                String chosen = (String) JOptionPane.showInputDialog(frame,
                        "Выберите комментарий для вставки:",
                        "Вставка комментария",
                        JOptionPane.PLAIN_MESSAGE,
                        null,
                        options,
                        options.length > 0 ? options[0] : null);
                if (chosen != null) {
                    textArea.insert(chosen + "\n", textArea.getCaretPosition());
                }
            }
        };

        // Действие открытия настроек
        Action settingsAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CommentSettingsDialog dialog = new CommentSettingsDialog(frame);
                dialog.setVisible(true);
            }
        };

        // Привязка действий к кнопкам
        insertButton.addActionListener(insertAction);
        settingsButton.addActionListener(settingsAction);

        panel.add(insertButton);
        panel.add(settingsButton);
        frame.add(panel, BorderLayout.SOUTH);

        // 🔥 Горячие клавиши (Ctrl+I и Ctrl+S)
        JRootPane rootPane = frame.getRootPane();
        InputMap inputMap = rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = rootPane.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_I, KeyEvent.CTRL_DOWN_MASK), "insertComment");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK), "openSettings");

        actionMap.put("insertComment", insertAction);
        actionMap.put("openSettings", settingsAction);

        frame.setVisible(true);
    }
}
