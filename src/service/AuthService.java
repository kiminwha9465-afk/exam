package service;

import model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AuthService {
    private List<User> users = new ArrayList<>();
    private User loginUser = null;
    private Scanner scn = new Scanner(System.in);

    public boolean isLoggedIn() {
        return loginUser != null;
    }

    public User getLoginUser() {
        return loginUser;
    }

    private User findByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) return u;
        }
        return null;
    }

    public boolean signup() {
        System.out.print("이름 : ");
        String name = scn.nextLine();

        System.out.println("비밀번호 : ");
        String password = scn.nextLine();

        if (findByUsername(name) != null) return false;
        users.add(new User(name, password));
        return true;
    }

    public void login() {
        System.out.print("이름 : ");
        String name = scn.nextLine();

        System.out.println("비밀번호 : ");
        String password = scn.nextLine();

        for (User u : users) {
            if (u.getUsername().equals(name) && u.getPassword().equals(password)) {
                System.out.println("로그인이 완료되었습니다. \n");
                loginUser = u;
                break;
            } else {
                System.out.println("아이디 혹은 비밀번호가 일치하지 않습니다.\n");
            }
        }
    }

    public void logout() {
        loginUser = null;
        System.out.println("\n로그아웃 되었습니다.\n");
    }
}