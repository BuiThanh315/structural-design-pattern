package exercise.proxyPattern;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class FileDownloader implements Downloader{
    private String userAgent;

    public FileDownloader(String userAgent){
        this.userAgent = userAgent;
    }

    @Override
    public void download(String urlString, String target) throws IOException {
        URL url = new URL(urlString);
        URLConnection connection = url.openConnection();

        connection.setRequestProperty("User-Agent", userAgent);

        try (InputStream inputStream = connection.getInputStream();
             FileOutputStream fileOutputStream = new FileOutputStream(target)){

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1){
                fileOutputStream.write(buffer, 0, bytesRead);
            }
            System.out.println("Tải file về " + target + " thành công");
        }
    }
}
