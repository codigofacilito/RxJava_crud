package com.example;
import java.awt.FlowLayout;
import java.util.Random;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class AppFrame extends JFrame {
    private final ItemDAO dao = new FakeItemDAO();
    private DefaultListModel<Item> listModel;
    private JTextField nameField = new JTextField(10);

    public AppFrame() {
        setTitle("RxJava CRUD Example");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        listModel = new DefaultListModel<>();
        add(nameField);
        JButton addBtn = new JButton("Agregar");
        add(addBtn);
        add(new JScrollPane(new JList<>(listModel)));



        loadUsers();

       // CRUD: Create (RxJava)
       addBtn.addActionListener(e -> {
           String name = nameField.getText();
           Observable.fromCallable(() -> {
               Item u = new Item(new Random().nextInt(100), name);
               dao.save(u);
               return u;
           })
           .subscribeOn(Schedulers.io()) // Background thread
           .observeOn(Schedulers.single()) // Swing-safe thread
           .subscribe(user -> {
               listModel.addElement(user);
               nameField.setText("");
           });
       });
    }

private void loadUsers() {
        dao.getAll()
           .subscribeOn(Schedulers.io())
           .observeOn(Schedulers.single()) // In pure Java, use a scheduler that updates UI safely
           .subscribe(users -> {
               listModel.clear();
               users.forEach(u -> listModel.addElement(u));

           });
    }


}