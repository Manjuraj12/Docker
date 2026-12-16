package utilities;



import java.io.IOException;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

    public class DuplicateFiles {

        public static void main(String[] args) throws Exception {

            String directory = "C:/backup";

            Map<String, List<Path>> map = new HashMap<>();

            try (var paths = Files.walk(Paths.get(directory))) {

                paths.filter(Files::isRegularFile)
                        .forEach(path -> {
                            try {
                                String hash = getHash(path);

                                map.computeIfAbsent(hash,
                                        k -> new ArrayList<>()).add(path);

                            } catch (Exception e) {
                                System.out.println("Error: " + path);
                            }
                        });
            }

            for (List<Path> files : map.values()) {
                if (files.size() > 1) {
                    System.out.println("Duplicate files:");
                    files.forEach(System.out::println);
                }
            }
        }

        static String getHash(Path path) throws Exception {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            try (var input = Files.newInputStream(path)) {

                byte[] buffer = new byte[8192];
                int bytesRead;

                while ((bytesRead = input.read(buffer)) != -1) {
                    digest.update(buffer, 0, bytesRead);
                }
            }

            return HexFormat.of().formatHex(digest.digest());
        }
    }

