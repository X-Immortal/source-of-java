package com.ui;

import com.data.*;
import com.util.VerificationCodeUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;

public class RegisterJFrame extends JFrame {
    private static final RegisterJFrame instance = new RegisterJFrame();

    // 相对路径: 以当前项目为起点
    private static final String IMAGE_DIR_PATH = "09PuzzleGame/image/register/";
    private static final String ICON_PATH = "09PuzzleGame/image/damie.jpg";

    private final Container contentPane = this.getContentPane();
    private final JTextField usernameText = new JTextField();
    private final JPasswordField passwordText1 = new JPasswordField();
    private final JPasswordField passwordText2 = new JPasswordField();
    private final JTextField verificationCodeText = new JTextField();
    private final JLabel verificationCode = new JLabel(VerificationCodeUtil.getCode(3, 1));
    private final JDialog dialog = new JDialog();

    private RegisterJFrame() {
        initJFrame();

        initContent();

        initDialog();
    }

    public static void main(String[] args) {
        RegisterJFrame.open();
    }

    public static void open() {
        instance.resetAllText();
        instance.resetVerificationCode();
        instance.setLocationRelativeTo(LoginJFrame.instance);
        instance.setVisible(true);
    }

    public static void close() {
        instance.setVisible(false);
    }

    private void initJFrame() {
        this.setSize(488, 430);
        this.setTitle("拼图 注册");
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(ICON_PATH));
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
                checkRegister();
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

    private void resetAllText() {
        usernameText.setText("");
        passwordText1.setText("");
        passwordText2.setText("");
        verificationCodeText.setText("");
    }

    private void initContent() {
        addImage(IMAGE_DIR_PATH + "注册用户名.png", 80, 120);

        usernameText.setBounds(179, 115, 200, 30);
        usernameText.setFont(new Font("PingFang SC", Font.PLAIN | Font.BOLD, 20));
        contentPane.add(usernameText);

        addImage(IMAGE_DIR_PATH + "注册密码.png", 97, 170);

        passwordText1.setBounds(179, 165, 200, 30);
        passwordText1.setFont(new Font("Arial", Font.BOLD, 20));
        passwordText1.setEchoChar('●');
        contentPane.add(passwordText1);

        addImage(IMAGE_DIR_PATH + "再次输入密码.png", 66, 220);

        passwordText2.setBounds(179, 215, 200, 30);
        passwordText2.setFont(new Font("Arial", Font.BOLD, 20));
        passwordText2.setEchoChar('●');
        contentPane.add(passwordText2);

        ImageIcon showPasswordButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "显示密码.png");
        ImageIcon showPasswordButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "显示密码按下.png");

        JLabel showPasswordButton1 = addImage(showPasswordButtonIcon, 379, 165);
        showPasswordButton1.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                showPasswordButton1.setIcon(showPasswordButtonPressedIcon);
                showPasswordButton1.setBounds(379, 163, showPasswordButtonPressedIcon.getIconWidth(), showPasswordButtonPressedIcon.getIconHeight());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                showPasswordButton1.setIcon(showPasswordButtonIcon);
                showPasswordButton1.setBounds(379, 165, showPasswordButton1.getIcon().getIconWidth(), showPasswordButton1.getIcon().getIconHeight());
                if (passwordText1.getEchoChar() == '●') {
                    passwordText1.setEchoChar((char) 0);
                } else {
                    passwordText1.setEchoChar('●');
                }
            }
        });

        JLabel showPasswordButton2 = addImage(showPasswordButtonIcon, 379, 215);
        showPasswordButton2.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                showPasswordButton2.setIcon(showPasswordButtonPressedIcon);
                showPasswordButton2.setBounds(379, 213, showPasswordButtonPressedIcon.getIconWidth(), showPasswordButtonPressedIcon.getIconHeight());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                showPasswordButton2.setIcon(showPasswordButtonIcon);
                showPasswordButton2.setBounds(379, 215, showPasswordButton2.getIcon().getIconWidth(), showPasswordButton2.getIcon().getIconHeight());
                if (passwordText2.getEchoChar() == '●') {
                    passwordText2.setEchoChar((char) 0);
                } else {
                    passwordText2.setEchoChar('●');
                }
            }
        });

        addImage(IMAGE_DIR_PATH + "验证码.png", 110, 270);

        verificationCodeText.setBounds(179, 265, 100, 30);
        verificationCodeText.setFont(new Font("PingFang SC", Font.PLAIN | Font.BOLD, 20));
        contentPane.add(verificationCodeText);

        verificationCode.setBounds(300, 267, 60, 30);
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

        ImageIcon registerButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "注册按钮.png");
        ImageIcon registerButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "注册按下.png");
        JLabel registerButton = addImage(registerButtonIcon, 100, 310);
        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                registerButton.setIcon(registerButtonPressedIcon);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                registerButton.setIcon(registerButtonIcon);
                checkRegister();
            }
        });

        ImageIcon resetButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "重置按钮.png");
        ImageIcon resetButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "重置按下.png");
        JLabel resetButton = addImage(resetButtonIcon, 256, 310);
        resetButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                resetButton.setIcon(resetButtonPressedIcon);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                resetButton.setIcon(resetButtonIcon);
                resetAllText();
            }
        });

        ImageIcon returnButtonIcon = new ImageIcon(IMAGE_DIR_PATH + "返回按钮.png");
        ImageIcon returnButtonPressedIcon = new ImageIcon(IMAGE_DIR_PATH + "返回按下.png");
        JLabel returnButton = addImage(returnButtonIcon, 30, 30);
        returnButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                returnButton.setIcon(returnButtonPressedIcon);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                returnButton.setIcon(returnButtonIcon);
                LoginJFrame.instance.setLocationRelativeTo(instance);
                LoginJFrame.open();
                RegisterJFrame.close();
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

    private void resetVerificationCode() {
        verificationCode.setText(VerificationCodeUtil.getCode(3, 1));
        verificationCodeText.setText("");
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

    private void checkRegister() {
        dialog.getContentPane().removeAll();
        dialog.setLocationRelativeTo(this);

        Font font = new Font("微软雅黑", Font.BOLD, 25);

        String username = usernameText.getText();
        if (username.isEmpty()) {
            showDialog("用户名不能为空", font, 55, 40, 200, 30);
            return;
        }

        String password1 = new String(passwordText1.getPassword());
        if (password1.isEmpty()) {
            showDialog("密码不能为空", font, 65, 40, 200, 30);
            return;
        }

        String password2 = new String(passwordText2.getPassword());
        if (password2.isEmpty()) {
            showDialog("请再次输入密码", font, 55, 40, 200, 30);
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

        HashSet<String> usernames = UsersData.getUsernames();
        if (usernames.contains(username)) {
            showDialog("该用户已存在", font, 68, 40, 200, 30);
            resetVerificationCode();
            return;
        }

        User user;
        try {
            user = new User(username, password1);
        } catch (UsernameFormatException e) {
            showDialog("<html>用户名只能包含中文、英文字母、数字、<br>下划线，且不能以数字开头，长度为4-16</html>",
                    new Font("微软雅黑", Font.BOLD, 15),
                    9, 35, 280, 40);
            resetVerificationCode();
            return;
        } catch (PasswordFormatException e) {
            showDialog("<html>密码只能且必须包含大小写<br>字母和数字，长度为8-20</html>",
                    new Font("微软雅黑", Font.BOLD, 20),
                    20, 30, 250, 50);
            resetVerificationCode();
            return;
        }

        if (!password1.equals(password2)) {
            showDialog("两次输入的密码不一致", font, 18, 40, 280, 30);
            resetVerificationCode();
            return;
        }

        HashSet<User> users = UsersData.getUsers();
        users.add(user);
        UsersData.setUsers(users);
        showDialog("注册成功", font, 92, 40, 200, 30);
        LoginJFrame.instance.setLocationRelativeTo(instance);
        LoginJFrame.open();
        RegisterJFrame.close();
    }
}
