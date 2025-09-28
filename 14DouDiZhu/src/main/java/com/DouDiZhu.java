package com;

import java.util.*;
import java.util.stream.Collectors;

import com.UI.*;

public class DouDiZhu {
    public static final int NUMBER_OF_LORD_CARDS = 3;
    public static final int NUMBER_OF_PLAYERS = 3;
    private static final HashMap<PokerCard, Integer> sequenceOfCards = new HashMap<>(PokerCard.NUMBER_OF_CARDS);

    static {
        // init sequence of cards
        int value = 0;
        String[] numbers = {"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A", "2"};
        for (String number : numbers) {
            for (String color : PokerCard.colors) {
                sequenceOfCards.put(PokerCard.getPokerCard(color, number), value++);
            }
        }
        for (String specialNumber : PokerCard.specialCards) {
            sequenceOfCards.put(PokerCard.getPokerCard(specialNumber), value++);
        }
    }

    private final ArrayList<PokerCard> cards = new ArrayList<>(PokerCard.NUMBER_OF_CARDS);
    private final ArrayList<LinkedList<PokerCard>> cardsForPlayers = new ArrayList<>(NUMBER_OF_PLAYERS);
    private final ArrayList<PokerCard> cardsForLord = new ArrayList<>(NUMBER_OF_LORD_CARDS);
    private final ArrayList<LinkedList<PokerCard>> playedCards = new ArrayList<>(NUMBER_OF_PLAYERS);

    {
        // init cards
        PokerCard.forEach(cards::add);
        // init cardsForPlayers and playedCards
        Collections.addAll(cardsForPlayers, new LinkedList<>(), new LinkedList<>(), new LinkedList<>());
        Collections.addAll(playedCards, new LinkedList<>(), new LinkedList<>(), new LinkedList<>());
    }

    public DouDiZhu(){
        shuffle();
        dealCards();
        sortCards();
    }

    public static void start(){
        GameJFrame.start();
    }

    public ArrayList<PokerCard> getCards() {
        return new ArrayList<>(cards);
    }

    public ArrayList<LinkedList<PokerCard>> getCardsForPlayers() {
        return cardsForPlayers.stream()
                .map(LinkedList::new)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PokerCard> getCardsForLord() {
        return new ArrayList<>(cardsForLord);
    }

    public ArrayList<LinkedList<PokerCard>> getPlayedCards() {
        return playedCards.stream()
                .map(LinkedList::new)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // 洗牌
    private void shuffle(){
        Collections.shuffle(cards);
    }

    // 发牌
    private void dealCards(){
        // 取三张底牌
        for (int i = 0; i < NUMBER_OF_LORD_CARDS; i++) {
            cardsForLord.add(cards.get(i));
        }
        // 轮流发牌
        for (int i = NUMBER_OF_LORD_CARDS; i < PokerCard.NUMBER_OF_CARDS; i += NUMBER_OF_PLAYERS) {
            for (int j = 0; j < NUMBER_OF_PLAYERS; j++) {
                cardsForPlayers.get(j).add(cards.get(i + j));
            }
        }
    }

    private void sortCards(List<PokerCard> cards){
        cards.sort(Comparator.comparingInt(sequenceOfCards::get));
    }

    private void sortCards(){
        sortCards(cardsForLord);
        cardsForPlayers.forEach(this::sortCards);
    }
}
