package io.github.soso20261213.wanjivoice;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Toast;

import java.util.ArrayList;

public class VoiceDispatchActivity extends Activity {
    public static final String EXTRA_MODE = "mode";
    private static final int REQ_SPEECH = 1001;
    private String mode = "voice";

    protected String getFixedMode() {
        return null;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        handleIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        String fixed = getFixedMode();
        if (fixed != null) {
            mode = fixed;
        } else {
            String m = intent != null ? intent.getStringExtra(EXTRA_MODE) : null;
            mode = (m != null && !m.isEmpty()) ? m : "voice";
        }
        launchSpeech();
    }

    private void launchSpeech() {
        String appName = Prefs.getTargetLabel(Prefs.getTargetApp(this));
        String prompt;
        if ("search".equals(mode)) {
            prompt = "🔎 " + appName + " 語音查詢：請說關鍵字…";
        } else if ("ledger".equals(mode)) {
            prompt = "💰 錢用不丸 語音記帳：請說品項與金額…";
        } else {
            prompt = "🎤 " + appName + " 語音記事：請開始講話…";
        }

        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-TW");
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "zh-TW");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, prompt);
        intent.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1);

        try {
            startActivityForResult(intent, REQ_SPEECH);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "找不到手機語音辨識，改直接開啟網頁…", Toast.LENGTH_SHORT).show();
            openWeb(null);
            finish();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_SPEECH && resultCode == RESULT_OK && data != null) {
            ArrayList<String> list = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (list != null && !list.isEmpty()) {
                String spoken = list.get(0);
                if (spoken != null && !spoken.trim().isEmpty()) {
                    openWeb(spoken.trim());
                }
            }
        }
        finish();
    }

    private void openWeb(String spoken) {
        String url = Prefs.buildUrl(this, mode, spoken);
        Intent view = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        view.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(view);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "無法開啟瀏覽器，請確認手機已安裝 Chrome", Toast.LENGTH_LONG).show();
        }
    }
}
