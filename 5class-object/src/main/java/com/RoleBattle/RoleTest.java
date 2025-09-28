package com.RoleBattle;

import java.util.Scanner;

public class RoleTest {
    public static void main(String[] args) {
        Role role1 = new Role(), role2 = new Role();
        Scanner sc = new Scanner(System.in);

        // 玩家输入角色名字
        System.out.println("请输入第一个角色的名字:");
        role1.setName(sc.nextLine());
        System.out.println("请输入第一个角色的性别(男/女):");
        role1.setGender(sc.nextLine().charAt(0));
        System.out.println("请输入第二个角色的名字:");
        role2.setName(sc.nextLine());
        System.out.println("请输入第二个角色的性别(男/女):");
        role2.setGender(sc.nextLine().charAt(0));

        // 生成随机属性
        role1.setBlood();
        role1.setFace();
        role2.setBlood();
        role2.setFace();

        // 打印双方信息
        System.out.println("==============================");
        System.out.println("角色一:");
        role1.showRoleInfo();
        System.out.println("==============================");
        System.out.println("角色二:");
        role2.showRoleInfo();

        try{
            Thread.sleep(6000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("==============================");
        System.out.println("开始格斗！");

        while(true){
            role1.attack(role2);
            if(role2.getBlood() == 0){
                break;
            }
            role2.attack(role1);
            if(role1.getBlood() == 0){
                break;
            }
        }

        System.out.println("==============================");
        System.out.print("格斗结束，");
        if(role1.getBlood() == 0){
            System.out.print(role2.getName() + "赢了！");
        }else{
            System.out.print(role1.getName() + "赢了！");
        }
    }
}
