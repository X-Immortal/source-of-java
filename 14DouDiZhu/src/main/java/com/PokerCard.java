package com;

import java.util.*;
import java.util.function.Consumer;

public class PokerCard {
    public static final int NUMBER_OF_CARDS = 54;
    private static final HashMap<String, PokerCard> cards = new HashMap<>(NUMBER_OF_CARDS);
    public static final List<String> colors = List.of("Diamonds", "Clubs", "Hearts", "Spades"); // ♦, ♣, ♥, ♠
    public static final List<String> numbers = List.of("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K");
    public static final List<String> specialCards = List.of("LittleJoker", "BigJoker");

    static {
        // put all objects into the hash map
        for (String color : PokerCard.colors) {
            for (String number : PokerCard.numbers) {
                cards.put(color + number, new PokerCard(color, number));
            }
        }
        for (String specialNumber : specialCards) {
            cards.put(specialNumber, new PokerCard(specialNumber));
        }
    }

    private final String color;
    private final String number;

    public static PokerCard getPokerCard(String color, String number) {
        if(color == null || number == null){
            throw new IllegalArgumentException("Null argument");
        }
        if(isSpecialCard(color) || isSpecialCard(number)){
            return getPokerCard(number);
        }
        if(!cards.containsKey(color + number)){
            throw new IllegalArgumentException("Illegal color or number");
        }
        return cards.get(color + number);
    }

    public static PokerCard getPokerCard(String number){
        if(!isSpecialCard(number)){
            throw new IllegalArgumentException("Illegal card");
        }
        return cards.get(number);
    }

    public String getColor(){
        return color;
    }

    public String getNumber(){
        return number;
    }

    private static final class Iterator
            implements java.util.Iterator<PokerCard> {

        private final java.util.Iterator<String> itr = cards.keySet().iterator();

        private Iterator(){}

        @Override
        public boolean hasNext() {
            return itr.hasNext();
        }

        @Override
        public PokerCard next() {
            return cards.get(itr.next());
        }
    }

    public static void forEach(Consumer<? super PokerCard> action){
        java.util.Iterator<PokerCard> itr = iterator();
        while (itr.hasNext()) {
            action.accept(itr.next());
        }
    }

    private static Iterator iterator() {
        return new Iterator();
    }

    private PokerCard(String color, String number) {
        this.color = color;
        this.number = number;
    }

    private PokerCard(String number) {
        this("", number);
    }

    private static boolean isSpecialCard(String number) {
        return specialCards.contains(number);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PokerCard)) return false;
        PokerCard pokerCard = (PokerCard) o;
        return Objects.equals(color, pokerCard.color) && Objects.equals(number, pokerCard.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, number);
    }

    @Override
    public String toString() {
        if(isSpecialCard(number)){
            return number;
        }
        return color + number;
    }
}
