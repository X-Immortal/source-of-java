package com.UI;

import com.DouDiZhu;
import com.PokerCard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class GameJFrame extends JFrame {
    private static final String IMAGE_PATH = "14DouDiZhu/image/";
    private static final String LORD_IMAGE_PATH = IMAGE_PATH + "lord.png";

    private final JLabel background = new JLabel(new ImageIcon(IMAGE_PATH + "background.jpg"));
    private final ArrayList<PokerCardJLabel> cards;
    private final ArrayList<ArrayList<PokerCardJLabel>> cardsForPlayers;
    private final ArrayList<PokerCardJLabel> cardsForLord;
    private final ArrayList<ArrayList<PokerCardJLabel>> playedCards = new ArrayList<>(DouDiZhu.NUMBER_OF_PLAYERS);
    private final DouDiZhu game = new DouDiZhu();

    {
        // init lists
        cards = game.getCards().stream()
                .map(PokerCardJLabel::new)
                .collect(Collectors.toCollection(ArrayList::new));
        cardsForPlayers = game.getCardsForPlayers().stream()
                .map(cardsForPlayer ->
                        cardsForPlayer.stream()
                                .map(PokerCardJLabel::new)
                                .collect(Collectors.toCollection(ArrayList::new))
                ).collect(Collectors.toCollection(ArrayList::new));

        cardsForLord = game.getCardsForLord().stream()
                .map(PokerCardJLabel::new)
                .collect(Collectors.toCollection(ArrayList::new));
        // init background
        background.setBounds(0, 0, background.getIcon().getIconWidth(), background.getIcon().getIconHeight());
    }

    private GameJFrame(){
        initJFrame();
//        showCards();
        showCardsForLord();
        showCardsForPlayers();
        showBackground();
        showWindow();
    }

    private class PokerCardJLabel extends JLabel implements MouseListener {
        private static final String IMAGE_PATH = GameJFrame.IMAGE_PATH + "poker/";

        private final PokerCard card;
        private boolean isSelected = false;

        private PokerCardJLabel(PokerCard card) {
            this.card = card;
            this.showBack();
        }

        private void showCard() {
            this.removeAll();
            this.setIcon(new ImageIcon(IMAGE_PATH + card.getColor() + card.getNumber() + ".png"));
            this.setSize(this.getIcon().getIconWidth(), this.getIcon().getIconHeight());
            this.addMouseListener(this);
        }

        private void showBack() {
            this.removeAll();
            this.setIcon(new ImageIcon(IMAGE_PATH + "rear.png"));
            this.setSize(this.getIcon().getIconWidth(), this.getIcon().getIconHeight());
            this.removeMouseListener(this);
        }

        @Override
        public void mouseClicked(MouseEvent e) {}
        @Override
        public void mousePressed(MouseEvent e) {}
        @Override
        public void mouseReleased(MouseEvent e) {
            int dy = isSelected ? 20 : -20;
            this.setLocation(this.getX(), this.getY() + dy);
            this.isSelected = !this.isSelected;
        }
        @Override
        public void mouseEntered(MouseEvent e) {}
        @Override
        public void mouseExited(MouseEvent e) {}
    }

    public static void start(){
        new GameJFrame();
    }

    private void initJFrame() {
        this.setTitle("斗地主单机版");
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(LORD_IMAGE_PATH));
        this.setSize(830, 620);
        // 设置默认居中
        this.setLocationRelativeTo(null);
        // 设置关闭模式为全部关闭
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        // 设置窗口不可拉伸
        this.setResizable(false);
        // 取消组件默认居中
        this.getContentPane().setLayout(null);
    }

    private void showWindow() {
        this.setVisible(true);
    }

    private void showBackground() {
        this.getContentPane().add(background);
    }

    private void showCards() {
        cards.forEach(card -> {
            card.setLocation(375, 200);
            this.getContentPane().add(card);
        });
    }

    private void showCardsForLord() {
        for (int i = 0; i < cardsForLord.size(); i++) {
            PokerCardJLabel card = cardsForLord.get(i);
            card.setLocation(300 + (75 * i), 10);
//            card.showCard();
            this.getContentPane().add(cardsForLord.get(i));
        }
    }

    private void showCardsForPlayers() {
        for (int i = cardsForPlayers.get(0).size() - 1; i >= 0; i--) {
            PokerCardJLabel card = cardsForPlayers.get(0).get(i);
            card.setLocation(50, 60 + i * 19);
//            card.showCard();
            this.getContentPane().add(card);
        }
        for (int i = cardsForPlayers.get(1).size() - 1; i >= 0; i--) {
            PokerCardJLabel card = cardsForPlayers.get(1).get(i);
            card.setLocation(170 + i * 25, 450);
            card.showCard();
            this.getContentPane().add(card);
        }
        for (int i = cardsForPlayers.get(2).size() - 1; i >= 0; i--) {
            PokerCardJLabel card = cardsForPlayers.get(2).get(i);
            card.setLocation(690, 60 + i * 19);
//            card.showCard();
            this.getContentPane().add(card);
        }
    }

}
