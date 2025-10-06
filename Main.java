import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;


public class Main {
    public static void main(String[] args) {

        StringBuilder logger = new StringBuilder();

        File Games = new File("C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games");

        FolderCreator.createFolder(Games, logger);

        File src = new File(Games, "src");

        FolderCreator.createFolder(src, logger);

        File res = new File(Games, "res");

        FolderCreator.createFolder(res, logger);

        File savegames = new File(Games, "savegames");

        FolderCreator.createFolder(savegames, logger);

        File temp = new File(Games, "temp");

        FolderCreator.createFolder(temp, logger);

        File main = new File(src, "main");

        FolderCreator.createFolder(main, logger);

        File test = new File(src, "test");

        FolderCreator.createFolder(test, logger);

        File mainJava = new File(main, "Main.java");

        FileCreator.createFile(mainJava, logger);

        File utilsJava = new File(main, "Utils.java");

        FileCreator.createFile(utilsJava, logger);

        File drawables = new File(res, "drawables");

        FolderCreator.createFolder(drawables, logger);

        File vectors = new File(res, "vectors");

        FolderCreator.createFolder(vectors, logger);

        File icons = new File(res, "icons");

        FolderCreator.createFolder(icons, logger);

        File tempTxt = new File(temp, "temp.txt");

        FileCreator.createFile(tempTxt, logger);

        try (FileWriter writer = new FileWriter(tempTxt, true)) {
            writer.write(logger.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

        GameProgress gameProgress1 = new GameProgress(80, 70, 10, 800);
        GameProgress gameProgress2 = new GameProgress(70, 80, 5, 600);
        GameProgress gameProgress3 = new GameProgress(60, 30, 3, 300);
        GameProgress.saveGame("C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\save1.dat", gameProgress1);
        GameProgress.saveGame("C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\save2.dat", gameProgress2);
        GameProgress.saveGame("C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\save3.dat", gameProgress3);
        List<String> linkFiles = List.of("C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\save1.dat", "C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\save2.dat", "C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\save3.dat");
        GameProgress.zipFiles("C:\\МИХАЙЛОВ СЕМЕН\\УЧЕБНЫЕ ПРОЕКТЫ НЕТОЛОГИЯ\\Games\\savegames\\zip.zip", linkFiles);

    }


    public static class FileCreator {
        static void createFile(File newFile, StringBuilder logger) {

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            try {
                if (newFile.createNewFile()) {
                    System.out.println("Файл создан!");
                    logger.append(String.format("%s Создан файл: %s\n", LocalDateTime.now().format(formatter), newFile.getAbsolutePath()));
                } else {
                    System.out.println("Файл уже создан!");
                    logger.append(String.format("%s Файл уже существует: %s\n", LocalDateTime.now().format(formatter), newFile.getAbsolutePath()));
                }
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
                logger.append(String.format("%s Ошибка создания папки: %s\n", LocalDateTime.now().format(formatter), ex.getMessage()));
            }
        }
    }

    public static class FolderCreator {

        static void createFolder(File newFolder, StringBuilder logger) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            if (newFolder.mkdir()) {
                System.out.println("Папка создана!");
                logger.append(String.format("%s Создана папка: %s\n", LocalDateTime.now().format(formatter), newFolder.getAbsolutePath()));
            } else {
                System.out.println("Папка уже создана или произошла ошибка!");
                logger.append(String.format("%s Папка уже существует: %s\n", LocalDateTime.now().format(formatter), newFolder.getAbsolutePath()));
            }
        }
    }
}