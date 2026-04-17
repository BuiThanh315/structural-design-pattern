package exercise.proxyPattern;

import java.io.IOException;

public class FileDownloaderProxy implements Downloader{
    @Override
    public void download(String urlString, String target) throws IOException{
        String fireFoxUserAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:120.0) Gecko/20100101 Firefox/120.0";
        FileDownloader realDownloader = new FileDownloader(fireFoxUserAgent);

        realDownloader.download(urlString, target);
    }
}
