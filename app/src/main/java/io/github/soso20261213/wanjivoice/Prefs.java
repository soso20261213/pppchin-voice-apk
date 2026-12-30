package io.github.soso20261213.wanjivoice;

import android.net.Uri;

public final class Prefs {
    private static final String BASE_URL = "https://soso20261213.github.io/pppchin11/";

    public static String buildUrl(String mode, String spokenText) {
        Uri.Builder b = Uri.parse(BASE_URL).buildUpon();
        if ("search".equals(mode)) {
            b.appendQueryParameter("quick", "search");
            if (spokenText != null && !spokenText.trim().isEmpty()) {
                b.appendQueryParameter("q", spokenText.trim());
            }
        } else {
            b.appendQueryParameter("quick", "voice");
            if (spokenText != null && !spokenText.trim().isEmpty()) {
                b.appendQueryParameter("text", spokenText.trim());
                b.appendQueryParameter("autosave", "1");
            }
        }
        return b.build().toString();
    }
}
