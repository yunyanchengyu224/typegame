package com.yun.ui;

import java.util.Scanner;


public class Login {
    public void satrt(){
        System.out.println("游戏的登陆注册界面打开了");

        while(true) {
            System.out.println("|----------------------------|");
            System.out.println("欢迎来到文字格斗游戏");
            System.out.println("|----------------------------|");
            System.out.println("请选择操作：1.登录 2.注册 3.退出");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch (choose) {
                case "1" -> login();
                case "2" -> rigister();
                case "3" -> {
                    System.out.println("用户选择了退出");
                    System.exit(0);
                }
                default -> System.out.println("输入错误，请重新输入");
            }
        }
    }
    public void login(){
        System.out.println("用户选择了登陆操作");
    }
    public void rigister(){
        System.out.println("用户选择了注册操作");
    }
}
