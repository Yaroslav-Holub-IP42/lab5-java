package io;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Підрахунок тегів на вебсторінці. */
public class TagCounter {
    private static final Pattern TAG = Pattern.compile("<([a-zA-Z][a-zA-Z0-9-]*)");

    /** Частота тегів; TreeMap зберігає їх у лексикографічному порядку. */
    public Map<String, Integer> count(String url) throws IOException {
        Map<String, Integer> tags = new TreeMap<>();
        Matcher matcher = TAG.matcher(removeNonHtml(download(url)));
        while (matcher.find()) {
            tags.merge(matcher.group(1).toLowerCase(), 1, Integer::sum);
        }
        return tags;
    }

    private String download(String url) throws IOException {
        URLConnection connection;
        try {
            connection = URI.create(url).toURL().openConnection();
        } catch (IllegalArgumentException e) {
            throw new IOException("некоректний URL");
        }
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");
        connection.setConnectTimeout(10_000);
        connection.setReadTimeout(10_000);
        try (InputStream in = connection.getInputStream()) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    // Коментарі та вміст script і style можуть містити "<", але це не теги
    private String removeNonHtml(String html) {
        return html.replaceAll("(?s)<!--.*?-->", "")
                .replaceAll("(?is)(<(script|style)\\b[^>]*>).*?</\\2>", "$1");
    }
}
