package com.File;

import java.io.File;

public class SearchMovie {
    public static void main(String[] args) {
        searchMovie(new File("D:\\"), ".mp4");
    }

    public static void searchMovie(File root, String extension) {
        File[] files = root.listFiles();
        if(files == null){
            return;
        }
        for (File file : files) {
            if(file.isDirectory()) {
                searchMovie(file, extension);
            } else if(file.getName().endsWith(extension)) {
                System.out.println(file.getAbsolutePath());
            }
        }
    }

    public static void searchMovie(String extension) {
        for (File disk : File.listRoots()) {
//            if(disk.getAbsolutePath().equals("C:\\")) continue;
            searchMovie(disk, extension);
        }
    }
}
