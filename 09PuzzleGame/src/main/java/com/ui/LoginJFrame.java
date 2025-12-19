package com.ui;

import com.data.PasswordFormatException;
import com.data.User;
import com.data.UsersData;
import com.util.VerificationCodeUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginJFrame extends JFrame {
    static final LoginJFrame instance = new LoginJFrame();

    // 相对路径: 以当前项目为起点
    private static final String IMAGE_DIR_PATH = "09PuzzleGame/image/login/";
    private static final String ICON_PATH = "09PuzzleGame/image/damie.jpg";

    private final Container contentPane = this.getContentPane();
    private final JTextField usernameText = new JTextField();
    private final JPasswordField passwordText = new JPasswordField();
    private final JTextField verificationCodeText = new JTextField();
    private final JLabel verificationCode = new JLabel(VerificationCodeUtil.getCode(3, 1));
    private final JDialog dialog = new JDialog();

    public static void main(String[] args) {
        LoginJFrame.open();
    }

    private LoginJFrame() {

        initJFrame();

        initContent();

        initDialog();
    }

    public static void open() {
        instance.usernameText.setText("");
        instance.passwordText.setText("");
        instance.resetVerificationCode();
        instance.setVisible(true);
    }

    public static void close() {
        instance.setVisible(false);
    }

    // 初始化登录界面
    private void initJFrame() {
        this.setSize(488, 430);
        this.setTitle("拼图 登录");
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(ICON_PATH));
        // 居中
        this.setLocationRelativeTo(null);
        // 默认关闭模式
        // EXIT_ON_CLOSE: 点击任一窗口关闭键就停止虚拟机运行
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(null);

        // 添加全局回车监听(不依赖焦点)
        InputMap im = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getRootPane().getActionMap();
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "enterAction");
        am.put("enterAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkLogin();
            }
        });
    }

    private JLabel addImage(String path, int x, int y) {
        return addImage(new ImageIcon(path), x, y);
    }

    private JLabel addImage(ImageIcon imageIcon, int x, int y) {
        JLabel jLabel = new JLabel(imageIcon);
        jLabel.setBounds(x, y, jLabel.getIcon().getIconWidth(), jLabel.getIcon().getIconHeight());
        contentPane.add(jLabel);
        return jLabel;
    }

    private void initContent() {
        addImage(IMAGE_DIR_PATH + "用户名.png", 100, 140);

        usernameText.setBounds(179, 134, 200, 30);
        usernameText.setFont(new Font("PingFang SC", Font.PLAIN | Font.BOLD, 20));
        contentPane.add(usernameText);

        addImage(IMAGE_DIR_PATH + "密码.png", 114, 200);

        passwordText.setBounds(179, 195, 200, 30);
        passwordText.setFont(new Font("Arial", Font.BOLD, 20));
        passwordText.setEchoChar('●');
        contentPane.add(passwordText);

        ImageIcon showPasswordButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "显示密码.png");
        ImageIcon showPasswordButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "显示密码按下.png");
        JLabel showPasswordButton = addImage(showPasswordButtonIcon, 379, 195);
        showPasswordButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                showPasswordButton.setIcon(showPasswordButtonPressedIcon);
                showPasswordButton.setBounds(379, 193, showPasswordButtonPressedIcon.getIconWidth(), showPasswordButtonPressedIcon.getIconHeight());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                showPasswordButton.setIcon(showPasswordButtonIcon);
                showPasswordButton.setBounds(379, 195, showPasswordButton.getIcon().getIconWidth(), showPasswordButton.getIcon().getIconHeight());
                if (passwordText.getEchoChar() == '●') {
                    passwordText.setEchoChar((char) 0);
                } else {
                    passwordText.setEchoChar('●');
                }
            }
        });

        addImage(IMAGE_DIR_PATH + "验证码.png", 100, 261);

        verificationCodeText.setBounds(179, 256, 100, 30);
        verificationCodeText.setFont(new Font("PingFang SC", Font.PLAIN | Font.BOLD, 20));
        contentPane.add(verificationCodeText);

        verificationCode.setBounds(300, 258, 60, 30);
        verificationCode.setFont(new Font("Consolas", Font.BOLD, 25));
        verificationCode.setForeground(new Color(0x333333));
        // 增加抗锯齿
        verificationCode.putClientProperty(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        contentPane.add(verificationCode);
        verificationCode.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                verificationCode.setText(VerificationCodeUtil.getCode(3, 1));
            }
        });

        ImageIcon loginButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "登录按钮.png");
        ImageIcon loginButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "登录按下.png");
        JLabel loginButton = addImage(loginButtonIcon, 100, 310);
        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                loginButton.setIcon(loginButtonPressedIcon);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                loginButton.setIcon(loginButtonIcon);
                checkLogin();
            }
        });

        ImageIcon registerButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "注册按钮.png");
        ImageIcon registerButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "注册按下.png");
        JLabel registerButton = addImage(registerButtonIcon, 256, 310);
        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                registerButton.setIcon(registerButtonPressedIcon);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                registerButton.setIcon(registerButtonIcon);
                RegisterJFrame.open();
                LoginJFrame.close();
            }
        });

        addImage(IMAGE_DIR_PATH + "background.png", 3, 3);
    }

    private void initDialog() {
        dialog.setSize(300, 150);
        dialog.setTitle("提示");
        dialog.setModal(true);
        dialog.setLayout(null);
        dialog.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    dialog.setVisible(false);
                }
            }
        });
    }

    private boolean checkVerificationCode() {
        return verificationCode.getText().equalsIgnoreCase(verificationCodeText.getText());
    }

    private void showDialog(String message, Font font, int x, int y, int width, int height) {
        dialog.getContentPane().removeAll();
        dialog.setLocationRelativeTo(this);

        JLabel label = new JLabel();
        label.setText(message);
        label.setFont(font);
        label.setBounds(x, y, width, height);
        dialog.getContentPane().add(label);
        dialog.setVisible(true);
    }

    private void resetVerificationCode() {
        verificationCode.setText(VerificationCodeUtil.getCode(3, 1));
        verificationCodeText.setText("");
    }

    private void checkLogin() {
        Font font = new Font("微软雅黑", Font.BOLD, 25);

        String username = usernameText.getText();
        if (username.isEmpty()) {
            showDialog("用户名不能为空", font, 55, 40, 200, 30);
            return;
        }

        String password = new String(passwordText.getPassword());
        if (password.isEmpty()) {
            showDialog("密码不能为空", font, 65, 40, 200, 30);
            return;
        }

        String verificationCode = verificationCodeText.getText();
        if (verificationCode.isEmpty()) {
            showDialog("验证码不能为空", font, 55, 40, 200, 30);
            return;
        }

        if (!checkVerificationCode()) {
            showDialog("验证码错误", font, 80, 40, 200, 30);
            resetVerificationCode();
            return;
        }

        if (!UsersData.getUsernames().contains(username)) {
            showDialog("该用户不存在", font, 68, 40, 200, 30);
            this.passwordText.setText("");
            resetVerificationCode();
            return;
        }

        User user;
        try {
            user = new User(username, password);
        } catch (PasswordFormatException e) {
            showDialog("密码错误", font, 90, 40, 200, 30);
            resetVerificationCode();
            return;
        }
        if (!UsersData.getUsers().contains(user)) {
            showDialog("密码错误", font, 90, 40, 200, 30);
            resetVerificationCode();
            return;
        }

        UsersData.login(user);
        showDialog("登录成功", font, 92, 40, 200, 30);
        GameJFrame.open();
        LoginJFrame.close();
    }
}
