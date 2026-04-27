package org.example.view;

import org.example.model.entity.Room;

import java.util.List;

public interface View {
    void       showMessage(String msg);
    void       showError(String msg);
    void       showRoom(List<Room> rooms);
    void       showRoom(Room room);
    String     askInput(String prompt);
    boolean    confirm(String question);
    void       showMenu(String[] options, String title);
    int        getMenuChoice();
}
