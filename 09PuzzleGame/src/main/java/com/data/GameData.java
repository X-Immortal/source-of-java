package com.data;

import com.ui.GameJFrame.Game;

import java.io.*;
import java.util.HashMap;

public class GameData {
    private GameData() {}

    private static final String GAME_DATA_PATH = "09PuzzleGame\\data\\gameData";
    private static HashMap<User, Game> gameData;

    static {
        File gameDataFile = new File(GAME_DATA_PATH);
        if (!gameDataFile.exists()) {
            new File(gameDataFile.getParent()).mkdirs();
            try {
                gameDataFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            gameData = new HashMap<>();
            setGameData(null, null);
        } else {
            readGameData();
        }
    }

    public static Game getGameData(User user) {
        if (!gameData.containsKey(user)) {
            throw new EmptyGameDataException();
        }
        return gameData.get(user);
    }

    public static void setGameData(User user, Game game) {
        if (game == null) {
            gameData.remove(user);
        } else {
            gameData.put(user, game);
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(GAME_DATA_PATH))) {
            oos.writeObject(gameData);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void readGameData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(GAME_DATA_PATH))) {
            gameData = (HashMap<User, Game>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
