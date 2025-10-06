import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class GameProgress implements Serializable {
    private static final long serialVersionUID = 1L;

    private int health;
    private int weapons;
    private int lvl;
    private double distance;

    public GameProgress(int health, int weapons, int lvl, double distance) {
        this.health = health;
        this.weapons = weapons;
        this.lvl = lvl;
        this.distance = distance;
    }

    @Override
    public String toString() {
        return "GameProgress{" +
                "health=" + health +
                ", weapons=" + weapons +
                ", lvl=" + lvl +
                ", distance=" + distance +
                '}';
    }

    public static void saveGame(String link, GameProgress meProgress) {
        try (FileOutputStream fos = new FileOutputStream(link);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(meProgress);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static void zipFiles(String linkZip, List<String> linkFiles) {
        try (FileOutputStream fos = new FileOutputStream(linkZip); ZipOutputStream zout = new ZipOutputStream(fos)) {

            for (String filePath : linkFiles) {
                File fileToZip = new File(filePath);
                try (FileInputStream fis = new FileInputStream(fileToZip)) {
                    ZipEntry zipEntry = new ZipEntry(fileToZip.getName());
                    zout.putNextEntry(zipEntry);
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zout.write(buffer, 0, length);
                    }
                    zout.closeEntry();
                } catch (IOException e) {
                    System.out.println("Ошибка при добавлении файла в архив: " + filePath + ", " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при создании архива: " + e.getMessage());
        }

        for (String filePath : linkFiles) {
            try {
                Files.deleteIfExists(Path.of(filePath));
            } catch (IOException e) {
                System.out.println("Не удалось удалить файл: " + filePath + ", " + e.getMessage());
            }
        }
    }
}


