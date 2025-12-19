package com.ui;

import com.data.EmptyGameDataException;
import com.data.GameData;
import com.data.UsersData;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class GameJFrame extends JFrame {
    private static final GameJFrame instance = new GameJFrame();

    // 相对路径: 以当前项目为起点
    private static final String IMAGE_DIR_PATH = "09PuzzleGame/image/";
    private static final int ARR_LEN = 4;

    private final Game game = new Game();
    private final Container contentPane = this.getContentPane();
    private final JDialog about = new JDialog();
    private final JDialog saveGameThenExit = new JDialog();
    private final JDialog saveGameThenLogout = new JDialog();
    private final JDialog continueGame = new JDialog();

    public static class Game implements Serializable {
        @Serial
        private static final long serialVersionUID = 5040173370344533666L;

        private GameJFrame.Image empty;
        private String imageType = "animal/animal3/";
        private int steps;
        private final JLabel win = new JLabel(new ImageIcon(IMAGE_DIR_PATH + "win.png"));
        private final JLabel stepCount = new JLabel("步数：" + 0);
        private final JLabel answer = new JLabel(new ImageIcon(IMAGE_DIR_PATH + imageType + "all.jpg"));
        private final GameJFrame.Image[][] imagesData = new Image[ARR_LEN][ARR_LEN];

        Game() {}

        Game(Game game) {
            this.empty = new Image(game.empty.sequenceNumber, game.empty.i, game.empty.j);
            this.empty.copyOf(game.empty);
            this.imageType = game.imageType;
            this.steps = game.steps;
            this.win.setVisible(game.win.isVisible());
            this.stepCount.setText(game.stepCount.getText());
            this.stepCount.setBounds(game.stepCount.getBounds());
            this.answer.setIcon(game.answer.getIcon());
            this.answer.setBounds(game.answer.getBounds());
            for (int i = 0; i < imagesData.length; i++) {
                for (int j = 0; j < imagesData[i].length; j++) {
                   this.imagesData[i][j] = new Image(game.imagesData[i][j].sequenceNumber, game.imagesData[i][j].i, game.imagesData[i][j].j);
                   this.imagesData[i][j].copyOf(game.imagesData[i][j]);
                }
            }
        }

        void deserialize(Game game) {
            GameJFrame.instance.exchangeImage(game.empty.i, game.empty.j);
            this.win.setVisible(game.win.isVisible());
            this.empty.copyOf(game.empty);
            this.imageType = game.imageType;
            this.steps = game.steps;
            this.stepCount.setText(game.stepCount.getText());
            this.answer.setIcon(game.answer.getIcon());
            for (int i = 0; i < imagesData.length; i++) {
                for (int j = 0; j < imagesData[i].length; j++) {
                    this.imagesData[i][j].copyOf(game.imagesData[i][j]);
                }
            }
            GameJFrame.instance.updateImagesData();
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Game game)) return false;
            return steps == game.steps && Objects.equals(empty, game.empty) && Objects.equals(imageType, game.imageType) && Objects.equals(win, game.win) && Objects.equals(stepCount, game.stepCount) && Objects.equals(answer, game.answer) && Objects.deepEquals(imagesData, game.imagesData);
        }

        @Override
        public int hashCode() {
            return Objects.hash(empty, imageType, steps, win, stepCount, answer, Arrays.deepHashCode(imagesData));
        }
    }

    private static class Image extends JLabel implements Serializable {
        @Serial
        private static final long serialVersionUID = -6865714432785793290L;
        int sequenceNumber;
        int i;
        int j;

        Image(int sequenceNumber, int i, int j) {
            this.sequenceNumber = sequenceNumber;
            this.i = i;
            this.j = j;
        }

        void init() {
            if (this.getIcon() == null) {
                return;
            }
            this.setSize(this.getIcon().getIconWidth(), this.getIcon().getIconHeight());
            // 0: 凸起; 1: 凹陷
            this.setBorder(new BevelBorder(BevelBorder.RAISED));
        }

        void setLocation() {
            if (this.getIcon() == null) {
                return;
            }
            this.setLocation(this.j * this.getIcon().getIconWidth() + 83,
                    this.i * this.getIcon().getIconHeight() + 134);
        }

        void setCorrectLocation() {
            if (this.sequenceNumber == 0) {
                this.i = ARR_LEN - 1;
                this.j = ARR_LEN - 1;
            } else {
                this.i = (this.sequenceNumber - 1) / ARR_LEN;
                this.j = (this.sequenceNumber - 1) % ARR_LEN;
                this.setLocation();
            }
        }

        boolean isOnCorrectPosition() {
            return this.sequenceNumber == 0 || this.sequenceNumber == (this.i * ARR_LEN + this.j + 1);
        }

        public void copyOf(Image image) {
            this.sequenceNumber = image.sequenceNumber;
            this.i = image.i;
            this.j = image.j;
            this.setIcon(image.getIcon());
            this.init();
            this.setLocation();
        }
    }

    public static void main(String[] args) {
        GameJFrame.open();
    }

    private GameJFrame() {

        initJFrame();

        initJMenuBar();

        initContent();

        initButton();

        initAbout();

        initSaveGame();

        initContinueGame();
    }

    public static void open() {
        instance.setLocationRelativeTo(LoginJFrame.instance);
        instance.setVisible(true);
        try {
            GameData.getGameData(UsersData.getCurrentUser());
        } catch (EmptyGameDataException e) {
            instance.resetImage();
            return;
        }
        instance.continueGame.setLocationRelativeTo(instance);
        instance.continueGame.setVisible(true);
    }

    private static void close() {
        instance.setVisible(false);
    }

    // 初始化游戏界面
    private void initJFrame() {
        this.setSize(603, 680);
        this.setTitle("拼图单机版 v2.0");
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(IMAGE_DIR_PATH + "damie.jpg"));
        this.setResizable(false);
        this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // 取消组件默认居中
        this.setLayout(null);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveGameThenExit.setLocationRelativeTo(instance);
                saveGameThenExit.setVisible(true);
            }
        });
    }

    private void initContent() {
        game.win.setBounds(203, 283, game.win.getIcon().getIconWidth(), game.win.getIcon().getIconHeight());
        game.win.setVisible(false);
        contentPane.add(game.win);

        game.answer.setBounds(83, 134, game.answer.getIcon().getIconWidth(), game.answer.getIcon().getIconHeight());
        game.answer.setVisible(false);
        contentPane.add(game.answer);

        game.stepCount.setBounds(50, 30, 100, 20);
        contentPane.add(game.stepCount);

        // 加载初始图片
        for (int k = 1, i = 0; i < ARR_LEN; i++) {
            for (int j = 0; j < ARR_LEN; j++) {
                if (k == ARR_LEN * ARR_LEN) {
                    game.empty = game.imagesData[i][j] = new Image(0, i, j);
                    continue;
                }

                game.imagesData[i][j] = new Image(k, i, j);
                k++;
                contentPane.add(game.imagesData[i][j]);
                game.imagesData[i][j].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseReleased(MouseEvent e) {
                        if (isWin()) {
                            return;
                        }
                        Image image = (Image) e.getComponent();
                        if (Math.abs(image.i - game.empty.i) + Math.abs(image.j - game.empty.j) == 1) {
                            exchangeImage(image);
                            image.setLocation();
                            game.stepCount.setText("步数：" + (++game.steps));
                            if (isWin()) {
                                game.win.setVisible(true);
                            }
                        }
                    }
                });
            }
        }

        initImageContent();

        resetImage();

        JLabel background = new JLabel(new ImageIcon(IMAGE_DIR_PATH + "background.png"));
        background.setBounds(40, 40, background.getIcon().getIconWidth(), background.getIcon().getIconHeight());
        contentPane.add(background);
    }

    private void initImageContent() {
        for (Image[] imagesArray : game.imagesData) {
            for (Image image : imagesArray) {
                if (image.sequenceNumber == 0) {
                    continue;
                }
                image.setIcon(new ImageIcon(IMAGE_DIR_PATH + game.imageType + image.sequenceNumber + ".jpg"));
                image.init();
            }
        }
    }

    // 初始化菜单
    private void initJMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();

        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");
        JMenu replaceImageJMenu = new JMenu("更换图片");

        JMenuItem replayItem = new JMenuItem("重新游戏");
        JMenuItem logoutItem = new JMenuItem("退出登录");
        JMenuItem closeItem = new JMenuItem("关闭游戏");

        JMenuItem accountItem = new JMenuItem("公众号");

        JMenuItem animalItem = new JMenuItem("动物");
        JMenuItem girlItem = new JMenuItem("美女");
        JMenuItem sportItem = new JMenuItem("运动");

        functionJMenu.add(replaceImageJMenu);
        functionJMenu.add(replayItem);
        functionJMenu.add(logoutItem);
        functionJMenu.add(closeItem);

        aboutJMenu.add(accountItem);

        replaceImageJMenu.add(animalItem);
        replaceImageJMenu.add(girlItem);
        replaceImageJMenu.add(sportItem);

        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        // 给整个界面设置菜单
        this.setJMenuBar(jMenuBar);

        // 绑定动作监听事件
        replayItem.addActionListener(e -> resetImage());
        logoutItem.addActionListener(e -> {
            saveGameThenLogout.setLocationRelativeTo(this);
            saveGameThenLogout.setVisible(true);
        });
        closeItem.addActionListener(e -> {
            saveGameThenExit.setLocationRelativeTo(this);
            saveGameThenExit.setVisible(true);
        });
        accountItem.addActionListener(e -> {
            about.setLocationRelativeTo(this);
            about.setVisible(true);
        });
        animalItem.addActionListener(e -> replaceImage("animal", 8));
        girlItem.addActionListener(e -> replaceImage("girl", 11));
        sportItem.addActionListener(e -> replaceImage("sport", 10));
    }

    private void initButton() {
        JButton answerButton = new JButton("查看原图");
        answerButton.setBounds(450, 20, 90, 20);
        this.getContentPane().add(answerButton);
        answerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (isWin()) {
                    return;
                }
                game.answer.setVisible(true);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (isWin()) {
                    return;
                }
                game.answer.setVisible(false);
            }
        });

        JButton gotoWin = new JButton("一键通关");
        gotoWin.setBounds(450, 50, 90, 20);
        this.getContentPane().add(gotoWin);
        gotoWin.addActionListener(e -> win());
    }

    private void initAbout() {
        about.setSize(650, 650);
        // 弹框不关闭则无法操作下面的界面
        about.setModal(true);
        JLabel jLabel = new JLabel(new ImageIcon(IMAGE_DIR_PATH + "about.jpg"));
        about.getContentPane().add(jLabel);
    }

    private void initSaveGame() {
        saveGameThenExit.setTitle("提示");
        saveGameThenExit.setSize(200, 130);
        saveGameThenExit.setModal(true);
        saveGameThenExit.setLayout(null);
        saveGameThenExit.setLocationRelativeTo(this);

        JLabel label = new JLabel("是否保存进度？");
        label.setFont(new Font("微软雅黑", Font.BOLD, 15));
        label.setBounds(45, 10, 110, 40);
        saveGameThenExit.getContentPane().add(label);

        JButton yes = new JButton("是");
        yes.setBounds(30, 60, 50, 20);
        yes.setFont(new Font("微软雅黑", Font.BOLD, 12));
        saveGameThenExit.getContentPane().add(yes);
        yes.addActionListener(e -> {
            GameData.setGameData(UsersData.getCurrentUser(), new Game(game));
            System.exit(EXIT_ON_CLOSE);
        });

        JButton no = new JButton("否");
        no.setBounds(105, 60, 50, 20);
        no.setFont(new Font("微软雅黑", Font.BOLD, 12));
        saveGameThenExit.getContentPane().add(no);
        no.addActionListener(e -> {
            GameData.setGameData(UsersData.getCurrentUser(), null);
            System.exit(EXIT_ON_CLOSE);
        });

        InputMap im = saveGameThenExit.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = saveGameThenExit.getRootPane().getActionMap();
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "exit");
        am.put("exit", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveGameThenExit.setVisible(false);
            }
        });

        saveGameThenLogout.setTitle("提示");
        saveGameThenLogout.setSize(200, 130);
        saveGameThenLogout.setModal(true);
        saveGameThenLogout.setLayout(null);
        saveGameThenLogout.setLocationRelativeTo(this);

        label = new JLabel("是否保存进度？");
        label.setFont(new Font("微软雅黑", Font.BOLD, 15));
        label.setBounds(45, 10, 110, 40);
        saveGameThenLogout.getContentPane().add(label);

        yes = new JButton("是");
        yes.setBounds(30, 60, 50, 20);
        yes.setFont(new Font("微软雅黑", Font.BOLD, 12));
        saveGameThenLogout.getContentPane().add(yes);
        yes.addActionListener(e -> {
            GameData.setGameData(UsersData.getCurrentUser(), new Game(game));
            UsersData.logout();
            saveGameThenLogout.setVisible(false);
            LoginJFrame.instance.setLocationRelativeTo(instance);
            LoginJFrame.open();
            GameJFrame.close();
        });

        no = new JButton("否");
        no.setBounds(105, 60, 50, 20);
        no.setFont(new Font("微软雅黑", Font.BOLD, 12));
        saveGameThenLogout.getContentPane().add(no);
        no.addActionListener(e -> {
            GameData.setGameData(UsersData.getCurrentUser(), null);
            UsersData.logout();
            saveGameThenLogout.setVisible(false);
            LoginJFrame.instance.setLocationRelativeTo(instance);
            LoginJFrame.open();
            GameJFrame.close();
        });

        im = saveGameThenLogout.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        am = saveGameThenLogout.getRootPane().getActionMap();
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "exit");
        am.put("exit", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveGameThenLogout.setVisible(false);
            }
        });
    }

    private void initContinueGame() {
        continueGame.setTitle("提示");
        continueGame.setSize(200, 130);
        continueGame.setModal(true);
        continueGame.setLayout(null);
        continueGame.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        JLabel label = new JLabel("<html>是否继续上次进度？<br>否则将丢失上次进度。</html>");
        label.setFont(new Font("微软雅黑", Font.BOLD, 15));
        label.setBounds(22, 10, 149, 40);
        continueGame.getContentPane().add(label);

        JButton yes = new JButton("是");
        yes.setBounds(30, 60, 50, 20);
        yes.setFont(new Font("微软雅黑", Font.BOLD, 12));
        continueGame.getContentPane().add(yes);
        yes.addActionListener(e -> {
            game.deserialize(GameData.getGameData(UsersData.getCurrentUser()));
            instance.repaint();
            continueGame.setVisible(false);
        });

        JButton no = new JButton("否");
        no.setBounds(105, 60, 50, 20);
        no.setFont(new Font("微软雅黑", Font.BOLD, 12));
        continueGame.getContentPane().add(no);
        no.addActionListener(e -> {
            GameData.setGameData(UsersData.getCurrentUser(), null);
            continueGame.setVisible(false);
        });
    }

    private void resetImage() {
        game.win.setVisible(false);

        game.steps = 0;
        game.stepCount.setText("步数：" + 0);

        Random r = new Random();
        // 随机打乱步数
        int times = r.nextInt(500) + 500;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int i = 0; i < times; ) {
            // 随机移动方向
            int index = r.nextInt(directions.length);
            int newI = game.empty.i + directions[index][0];
            int newJ = game.empty.j + directions[index][1];
            if (newI >= 0 && newI < ARR_LEN &&
                    newJ >= 0 && newJ < ARR_LEN) {
                exchangeImage(newI, newJ);
                i++;
            }
        }

        // 设置图片位置
        for (Image[] imagesArray : game.imagesData) {
            for (Image image : imagesArray) {
                image.setLocation();
            }
        }
    }

    private void exchangeImage(Image image) {
        exchangeImage(image.i, image.j);
    }

    private void exchangeImage(int i, int j) {
        Image temp = game.imagesData[i][j];
        game.imagesData[i][j] = game.empty;
        game.imagesData[game.empty.i][game.empty.j] = temp;
        temp.i = game.empty.i;
        temp.j = game.empty.j;
        game.empty.i = i;
        game.empty.j = j;
    }

    private void replaceImage(String newType, int num) {
        game.win.setVisible(false);
        String newImageType;
        Random r = new Random();
        do {
            newImageType = newType + "/" + newType + (r.nextInt(num) + 1) + "/";
        } while (newImageType.equals(game.imageType));
        game.imageType = newImageType;
        initImageContent();
        resetImage();
        game.answer.setIcon(new ImageIcon(IMAGE_DIR_PATH + game.imageType + "all.jpg"));
    }

    private void win() {
        for (Image[] imagesArray : game.imagesData) {
            for (Image image : imagesArray) {
                image.setCorrectLocation();
            }
        }
        updateImagesData();
        game.win.setVisible(true);
    }

    public void updateImagesData() {
        Image[][] temp = Arrays.stream(game.imagesData)
                .map(array -> Arrays.copyOf(array, ARR_LEN))
                .toArray(Image[][]::new);
        for (Image[] images : temp) {
            for (Image image : images) {
                game.imagesData[image.i][image.j] = image;
            }
        }
    }

    private boolean isWin() {
        for (Image[] imagesArray : game.imagesData) {
            for (Image image : imagesArray) {
                if (!image.isOnCorrectPosition()) {
                    return false;
                }
            }
        }
        return true;
    }
}