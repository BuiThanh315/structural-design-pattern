package exercise.proxyPattern;

import java.io.IOException;

public interface Downloader {
    void download(String urlString, String target) throws IOException;
}
