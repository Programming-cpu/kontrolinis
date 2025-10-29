package com.example.kontrolinis;


import com.example.kontrolinis.model.ArtEducationProgram;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileUtils {

    public static void writeToFile(ArtEducationProgram artEducationProgram, String fileName) {
        ObjectOutputStream out = null;
        try(var file = new FileOutputStream(fileName)) {
            out = new ObjectOutputStream(new BufferedOutputStream(file));
            out.writeObject(artEducationProgram);
        } catch (IOException e) {
            e.printStackTrace();
//            throw new RuntimeException(e);
        }
//       ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(newFileInputStream("o.txt")));
//        Object o2 = in.readObject();
//        in.close();
    }

    public static List<ArtEducationProgram> readFromFile() {
        List<ArtEducationProgram> list = new ArrayList<>();
        try {
            Scanner scanner = new Scanner(new File("data.txt"));

            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split(":");

            }

            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return list;
    }
}
