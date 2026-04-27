package org.example.view;

import org.example.model.entity.Room;

import javax.swing.*;
import java.util.List;

public class SwingView extends BaseView {
    @Override
    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(null, msg, "INFO", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void showError(String msg) {

    }

    @Override
    public void showRoom(List<Room> rooms) {

    }

    @Override
    public void showRoom(Room room) {

    }

    @Override
    public String askInput(String prompt) {
        return "";
    }

    @Override
    public boolean confirm(String question) {
        return false;
    }

    @Override
    public void showMenu(String[] options, String title) {

    }

    @Override
    public int getMenuChoice() {
        return 0;
    }
}
