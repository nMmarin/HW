package server;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.*;
import java.util.*;

public class FullHttpServer {

    static final long MAX_SIZE = 1024L * 1024L * 1024L; // 1 ГБ
    static final Path VIDEO_DIR = Paths.get("videos");

    public static void main(String[] args) throws Exception {
        Files.createDirectories(VIDEO_DIR);

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", new IndexHandler());
        server.createContext("/upload", new UploadHandler());
        server.createContext("/video", new VideoHandler());

        server.start();
        System.out.println("🚀 Сервер запущен: http://localhost:8080/");
    }

    // ================= INDEX =================
    static class IndexHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String html = Files.readString(Paths.get("src/main/webapp/index.jsp"));
            ex.sendResponseHeaders(200, html.getBytes().length);
            ex.getResponseBody().write(html.getBytes());
            ex.close();
        }
    }

    // ================= UPLOAD =================
    static class UploadHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            if (!ex.getRequestMethod().equalsIgnoreCase("POST")) {
                ex.sendResponseHeaders(400, -1);
                return;
            }

            Headers headers = ex.getRequestHeaders();
            long size = headers.getFirst("Content-length") == null
                    ? 0
                    : Long.parseLong(headers.getFirst("Content-length"));

            if (size > MAX_SIZE) {
                ex.sendResponseHeaders(413, -1);
                return;
            }

            InputStream is = ex.getRequestBody();
            Path file = VIDEO_DIR.resolve("video_" + System.currentTimeMillis() + ".mp4");
            Files.copy(is, file, StandardCopyOption.REPLACE_EXISTING);

            ex.getResponseHeaders().add("Location", "/");
            ex.sendResponseHeaders(302, -1);
        }
    }

    // ================= VIDEO =================
    static class VideoHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String path = ex.getRequestURI().getPath().replace("/video/", "");
            Path file = VIDEO_DIR.resolve(path);

            if (!Files.exists(file)) {
                ex.sendResponseHeaders(404, -1);
                return;
            }

            ex.getResponseHeaders().add("Content-Type", "video/mp4");
            ex.sendResponseHeaders(200, Files.size(file));
            Files.copy(file, ex.getResponseBody());
            ex.close();
        }
    }
}
