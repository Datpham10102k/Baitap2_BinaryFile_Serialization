import java.io.*;
import java.util.Scanner;

public class CopyBinaryFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập đường dẫn file nguồn
        System.out.print("Nhập file nguồn: ");
        String sourcePath = scanner.nextLine();

        // Nhập đường dẫn file đích
        System.out.print("Nhập file đích: ");
        String targetPath = scanner.nextLine();

        File sourceFile = new File(sourcePath);
        File targetFile = new File(targetPath);

        // Kiểm tra file nguồn
        if (!sourceFile.exists()) {
            System.out.println("❌ File nguồn không tồn tại!");
            return;
        }

        // Kiểm tra file đích
        if (targetFile.exists()) {
            System.out.println("⚠️ File đích đã tồn tại!");
            return;
        }

        try (
                // Tạo luồng đọc & ghi
                InputStream input = new FileInputStream(sourceFile);
                OutputStream output = new FileOutputStream(targetFile);
        ) {
            byte[] buffer = new byte[1024]; // đọc từng khối 1KB
            int bytesRead;
            int totalBytes = 0;

            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }

            System.out.println("✅ Sao chép thành công!");
            System.out.println("📦 Số byte đã sao chép: " + totalBytes);
        } catch (IOException e) {
            System.out.println("❌ Lỗi khi sao chép file: " + e.getMessage());
        }
    }
}
