package exercise.proxyPattern;

import java.io.File;

public class Client {
    public static void main(String[] args) {
        String fileUrl = "https://theselfishmeme.co.uk/wp-content/uploads/2025/10/anh-meme-khi-hai-huoc-14.webp";
        String target = "src\\exercise\\proxyPattern\\do_not_open.png";

        Downloader proxy = new FileDownloaderProxy();

        try {
            System.out.println("Bắt đầu tải file qua Proxy...");
            proxy.download(fileUrl, target);
        } catch (Exception e) {
            System.err.println("Lỗi khi tải file: " + e.getMessage());
        }
    }
}
