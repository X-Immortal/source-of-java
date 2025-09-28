package com.File;

import java.io.File;

public class DeleteDirectory {
    public static void main(String[] args) {
    }

    public static void deleteDirectory(File root) {
        if (root.listFiles() == null) {
            return;
        }
        for (File file : root.listFiles()) {
            if (file.isDirectory()) {
                deleteDirectory(file);
            }
            file.delete();
        }
        root.delete();
    }
}
