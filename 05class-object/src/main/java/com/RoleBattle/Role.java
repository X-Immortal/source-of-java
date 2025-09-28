package com.RoleBattle;

import java.util.Random;

public class Role {
    private String name;
    private int blood; // 随机
    private char gender;
    private String face; // 随机


    public Role(){}

    public Role(String name, int blood, char gender, String face) {
        this.name = name;
        this.blood = blood;
        this.gender = gender;
        this.face = face;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // 血量为 1 ~ 300 的随机值
    public void setBlood() {
        Random r = new Random();
        this.blood = r.nextInt(300) + 1;
    }

    public int getBlood() {
        return blood;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public char getGender() {
        return gender;
    }

    // 根据性别随机生成相貌
    public void setFace() {
        String[] boyFaces = {"风流俊雅", "气宇轩昂", "相貌英俊", "五官端正", "相貌平平", "一塌糊涂", "面目狰狞"};
        String[] girlFaces = {"美奂绝伦", "沉鱼落雁", "亭亭玉立", "身材姣好", "相貌平平", "相貌简陋", "惨不忍睹"};

        Random r = new Random();

        if(this.gender == '男'){
            this.face = boyFaces[r.nextInt(boyFaces.length)];
        }else if(this.gender == '女'){
            this.face = girlFaces[r.nextInt(girlFaces.length)];
        }else{
            System.out.println("性别错误！");
        }
    }

    public String getFace() {
        return face;
    }


    public void loseBlood(int hurt){
        this.blood -= hurt >= 10 && hurt <= this.blood ? hurt : this.blood;
    }

    public void printBlood(){
        if(this.blood == 0){
            System.out.println(this.name + "死了");
        }else{
            System.out.println(this.name + "还剩下" + this.blood + "点血");
        }
    }

    // 攻击方法
    // r1.攻击(r2)
    public void attack(Role role){
        String[] attacks_desc={
                "%s使出了一招【背心钉】，转到对方的身后，一掌向%s背心的灵台穴拍去。",
                "%s使出了一招【游空探爪】，飞起身形自半空中变掌为抓锁向%s。",
                "%s大喝一声，身形下伏，一招【劈雷坠地】，捶向%s双腿。",
                "%s运气于掌，一瞬间掌心变得血红，一式【掌心雷】，推向%s。",
                "%s阴手翻起阳手跟进，一招【没遮拦】，结结实实的捶向%s。",
                "%s上步抢身，招中套招，一招【劈挂连环】，连环攻向%s。"
        };
        String[] injuries_desc={
                "结果%s退了半步，毫发无损",
                "结果给%s造成一处瘀伤",
                "结果一击命中，%s痛得弯下腰",
                "结果%s痛苦地闷哼了一声，显然受了点内伤",
                "结果%s摇摇晃晃，一跤摔倒在地",
                "结果%s脸色一下变得惨白，连退了好几步",
                "结果『轰』的一声，%s口中鲜血狂喷而出",
                "结果%s一声惨叫，像滩软泥般塌了下去"
        };

        Random r = new Random();

        System.out.println("==============================");

        // 攻击的描述
        System.out.printf(attacks_desc[r.nextInt(attacks_desc.length)], this.name, role.name);
        System.out.println();

        // 随机造成 1 ~ 100 点伤害
        int hurt = r.nextInt(100) + 1;

        // 受攻击者掉血
        role.loseBlood(hurt);

        // 受伤的描述(根据伤害点数)
        // 0 ~ 9: 0
        // 10 ~ 19: 1
        // 20 ~ 29: 2
        // 30 ~ 39: 3
        // 40 ~ 59: 4
        // 60 ~ 79: 5
        // 80 ~ 89: 6
        // 90 ~ 100: 7
        if(hurt < 10){
            System.out.printf(injuries_desc[0], role.name);
        }else{
            if(hurt < 20){
                System.out.printf(injuries_desc[1], role.name);
            }else if(hurt < 30){
                System.out.printf(injuries_desc[2], role.name);
            }else if(hurt < 40){
                System.out.printf(injuries_desc[3], role.name);
            }else if(hurt < 60){
                System.out.printf(injuries_desc[4], role.name);
            }else if(hurt < 80){
                System.out.printf(injuries_desc[5], role.name);
            }else if(hurt < 90){
                System.out.printf(injuries_desc[6], role.name);
            }else {
                System.out.printf(injuries_desc[7], role.name);
            }
            System.out.println("，掉了" + hurt + "点血");
        }

        this.printBlood();
        role.printBlood();

        if(this.blood == 0 || role.blood == 0){
            return;
        }
        try{
            Thread.sleep(5000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public void showRoleInfo(){
        System.out.println("姓名为: " + this.name);
        System.out.println("血量为: " + this.blood);
        System.out.println("性别为: " + this.gender);
        System.out.println("长相为: " + this.face);
    }
}
