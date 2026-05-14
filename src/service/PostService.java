package service;

import model.Post;
import model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PostService {
    private Scanner scn = new Scanner(System.in);
    private List<Post> posts = new ArrayList<>();
    private int seq = 1;

    public void add(String author) {
        System.out.print("제목:");
        String title = scn.nextLine();

        System.out.print("내용:");
        String content = scn.nextLine();
        posts.add(new Post(seq++, title, content, author));

        System.out.println("\n게시글 작성이 완료되었습니다.\n");

    }

    public List<Post> findAll() {
        return posts;
    }

    public void findById() {
        System.out.println("\n게시글 상세 보기입니다.\n");
        System.out.print("글 번호:");
        int num = scn.nextInt();

        for (Post post : posts) {
            if (post.getId() == num) {
                System.out.println("번호: " + post.getId()
                        + "번 / 제목: " + post.getTitle()
                        + " / 내용: " + post.getContent()
                        + " / 작성자: " + post.getAuthor());
                break;
            }
        }
        System.out.println();
    }

    public void modify(String username) {
        System.out.print("수정할 글 번호:");
        int num = scn.nextInt();
        scn.nextLine();

        Post temp = null;

        for (Post post : posts) {
            if (post.getId() == num) {
                temp = post;
                break;
            }
        }

        if (temp != null) {
            if (temp.getAuthor().equals(username)) {
                System.out.print("제목:");
                String title = scn.nextLine();

                System.out.print("내용:");
                String content = scn.nextLine();

                temp.setTitle(title);
                temp.setContent(content);

                System.out.println("\n게시글 수정이 완료되었습니다.\n");
            }else {
                System.out.println("\n게시글 수정 권한이 없습니다.\n");
            }
        } else {
            System.out.println("\n게시글 존재하지 않습니다.\n");
        }
    }

    public void delete(User loginUser) {
        String loginUserName = loginUser.getUsername();

        System.out.println("삭제할 글 번호 : ");
        int delNo = scn.nextInt();

        boolean postCheck = false;

        for (Post post : posts) {
            if (post.getId() == delNo) {
                if (post.getAuthor().equals(loginUserName)) {
                    posts.remove(post);
                    System.out.println("\n" + delNo + "번 게시글을 삭제하였습니다.\n");
                    postCheck = true;
                    break;
                } else {
                    System.out.println("\n게시글 삭제 권한이 없습니다.\n");
                    return;
                }
            }
        }
        if (!postCheck) {
            System.out.println("\n해당 게시글은 존재하지 않습니다.\n");
        }
    }
}