import java.io.File;

public class CreateDirectories {
    public static void main(String[] args) {
        String[] directories = {
            "src/main/java/com/company/project/model",
            "src/main/java/com/company/project/dao",
            "src/main/java/com/company/project/service",
            "src/main/java/com/company/project/service/impl",
            "src/main/java/com/company/project/web",
            "src/main/resources/mapper"
        };

        for (String directory : directories) {
            File file = new File(directory);
            if (!file.exists()) {
                boolean created = file.mkdirs();
                if (created) {
                    System.out.println("Created directory: " + directory);
                } else {
                    System.out.println("Failed to create directory: " + directory);
                }
            } else {
                System.out.println("Directory already exists: " + directory);
            }
        }
    }
}