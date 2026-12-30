package io.github.soso20261213.wanjivoice;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;

public final class Prefs {
    private static final String NAME = "wanji_voice_prefs";
    private static final String KEY_APP = "target_app";
    private static final String KEY_AUTOSAVE = "auto_save";

    public static final String APP_MONEY = "pppchin11";
    public static final String APP_WANJI = "pppchin22";
    public static final String APP_BOOK = "pppchin2";

    public static String getTargetApp(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE);
        String v = sp.getString(KEY_APP, APP_MONEY);
        if (APP_WANJI.equals(v) || APP_BOOK.equals(v)) return v;
        return APP_MONEY;
    }

    public static void setTargetApp(Context ctx, String app) {
        ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_APP, app)
                .apply();
    }

    public static boolean isAutoSave(Context ctx) {
        return ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE)
                .getBoolean(KEY_AUTOSAVE, true);
    }

    public static void setAutoSave(Context ctx, boolean enabled) {
        ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_AUTOSAVE, enabled)
                .apply();
    }

    public static String getTargetLabel(String app) {
        if (APP_WANJI.equals(app)) return "丸記";
        if (APP_BOOK.equals(app)) return "丸天書";
        return "錢用不丸";
    }

    public static String buildUrl(Context ctx, String mode, String spokenText) {
        String app = "ledger".equals(mode) ? APP_MONEY : getTargetApp(ctx);
        String base = "https://soso20261213.github.io/" + app + "/";
        Uri.Builder b = Uri.parse(base).buildUpon();
        if ("search".equals(mode)) {
            b.appendQueryParameter("quick", "search");
            if (spokenText != null && !spokenText.trim().isEmpty()) {
                b.appendQueryParameter("q", spokenText.trim());
            }
        } else if ("ledger".equals(mode)) {
            b.appendQueryParameter("quick", "ledger");
            if (spokenText != null && !spokenText.trim().isEmpty()) {
                b.appendQueryParameter("text", spokenText.trim());
                if (isAutoSave(ctx)) {
                    b.appendQueryParameter("autosave", "1");
                }
            }
        } else {
            b.appendQueryParameter("quick", "voice");
            if (spokenText != null && !spokenText.trim().isEmpty()) {
                b.appendQueryParameter("text", spokenText.trim());
                if (isAutoSave(ctx)) {
                    b.appendQueryParameter("autosave", "1");
                }
            }
        }
        return b.build().toString();
    }
}
