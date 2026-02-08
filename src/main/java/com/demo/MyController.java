package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class MyController {
    private MyService myService;

    @Autowired
    public MyController(MyService myService) {
        this.myService = myService;
    }

    public void startApp() {
        boolean running = true;
        while(running) {
            printMainMenu();
            int choice = InputHandler.getIntInput("Enter your choice: ");
            switch(choice) {
                case 1 -> viewUsers();
                case 2 -> addUser();
                case 3 -> deleteUser();
                case 0 -> {
                    System.out.println("Exiting app.");
                    running = false;
                }
            }
        }
    }

    private void printMainMenu() {
        System.out.println("1. view users");
        System.out.println("2. add a user");
        System.out.println("3. delete a user");
        System.out.println("0. exit");
    }

    private void viewUsers() {
        List<User> users = myService.getUsers();
        for (User user : users) {
            System.out.println(user);
        }
    }

    private void addUser() {
        User user = new User(
                InputHandler.getIntInput("new user id: "),
                InputHandler.getStringInput("new user username: "),
                InputHandler.getStringInput("new user email: ")
        );
        myService.addUser(user);
    }

    private void deleteUser() {
        int id = InputHandler.getIntInput("Enter user id to delete: ");

        boolean deleted = myService.deleteUserById(id);

        if (deleted) {
            System.out.println("User deleted successfully.");
        } else {
            System.out.println("User not found with id: " + id);
        }
    }

}
