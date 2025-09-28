package com.IO.ByteStream.FileEncryption;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileEncryptionDemo {
    public static void main(String[] args) {

    }

    public static void encryptFile(File src, File dest) throws IOException {
        FileInputStream fis = new FileInputStream(src);
        FileOutputStream fos = new FileOutputStream(dest);
        int len;
        byte[] bytes = new byte[1024];
        while ((len = fis.read(bytes)) != -1) {
            for (int i = 0; i < len; i++) {
                // 异或一次加密，再异或一次解密
                bytes[i] = (byte) (bytes[i] ^ 2);
            }
            fos.write(bytes, 0, len);
        }
        fos.close();
        fis.close();
    }
}
