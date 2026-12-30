package io.github.soso20261213.wanjivoice;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private Button ledgerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.parseColor("#F5F7F4"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(20);
        root.setPadding(pad, dp(28), pad, dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("🎤 丸記麥克風");
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setTextColor(Color.parseColor("#1A542C"));
        root.addView(title);

        TextView sub = new TextView(this);
        sub.setText("按一下直接用語音記事或查詢，講完自動帶回你原本的 App，資料 100% 不分家。");
        sub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        sub.setTextColor(Color.parseColor("#4A5A4E"));
        sub.setPadding(0, dp(6), 0, dp(18));
        root.addView(sub);

        root.addView(makeActionBtn("🎤 立即語音記事", "#1B6E38", "voice"));
        root.addView(spacer(12));
        root.addView(makeActionBtn("🔎 立即語音查詢", "#D97706", "search"));
        root.addView(spacer(12));

        ledgerBtn = makeActionBtn("💰 立即語音記帳（錢用不丸）", "#0F766E", "ledger");
        root.addView(ledgerBtn);
        root.addView(spacer(22));

        TextView sec = new TextView(this);
        sec.setText("要連到哪一個 App？");
        sec.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        sec.setTypeface(Typeface.DEFAULT_BOLD);
        sec.setTextColor(Color.parseColor("#1F2937"));
        sec.setPadding(0, 0, 0, dp(8));
        root.addView(sec);

        RadioGroup rg = new RadioGroup(this);
        rg.setOrientation(RadioGroup.VERTICAL);
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(Color.WHITE);
        cardBg.setCornerRadius(dp(14));
        cardBg.setStroke(dp(1), Color.parseColor("#DCE3DC"));
        rg.setBackground(cardBg);
        rg.setPadding(dp(14), dp(10), dp(14), dp(10));

        RadioButton rbWanji = makeRadio("丸記（排班與記事）", 1);
        RadioButton rbMoney = makeRadio("錢用不丸（記帳與記事）", 2);
        RadioButton rbBook = makeRadio("丸天書（擇日與記事）", 3);
        rg.addView(rbWanji);
        rg.addView(rbMoney);
        rg.addView(rbBook);

        String cur = Prefs.getTargetApp(this);
        if (Prefs.APP_MONEY.equals(cur)) rbMoney.setChecked(true);
        else if (Prefs.APP_BOOK.equals(cur)) rbBook.setChecked(true);
        else rbWanji.setChecked(true);
        updateLedgerVisibility(cur);

        rg.setOnCheckedChangeListener((group, checkedId) -> {
            String next = Prefs.APP_WANJI;
            if (checkedId == 2) next = Prefs.APP_MONEY;
            else if (checkedId == 3) next = Prefs.APP_BOOK;
            Prefs.setTargetApp(this, next);
            updateLedgerVisibility(next);
            Toast.makeText(this, "已切換為連到「" + Prefs.getTargetLabel(next) + "」", Toast.LENGTH_SHORT).show();
        });
        root.addView(rg);
        root.addView(spacer(14));

        CheckBox cbAuto = new CheckBox(this);
        cbAuto.setText("語音記事講完直接自動存檔（不用再按儲存）");
        cbAuto.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        cbAuto.setTextColor(Color.parseColor("#1F2937"));
        cbAuto.setChecked(Prefs.isAutoSave(this));
        GradientDrawable cbBg = new GradientDrawable();
        cbBg.setColor(Color.WHITE);
        cbBg.setCornerRadius(dp(14));
        cbBg.setStroke(dp(1), Color.parseColor("#DCE3DC"));
        cbAuto.setBackground(cbBg);
        cbAuto.setPadding(dp(12), dp(14), dp(14), dp(14));
        cbAuto.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Prefs.setAutoSave(this, isChecked);
            Toast.makeText(this, isChecked ? "已開啟：講完自動存檔" : "已關閉：講完先看過再按儲存", Toast.LENGTH_SHORT).show();
        });
        root.addView(cbAuto);

        TextView tip = new TextView(this);
        tip.setText("\n💡 小提示：\n• 安裝後手機裡已直接多出「🎤 語音記事」和「🔎 語音查詢」兩顆獨立圖示，放到桌面就能一按即講！\n• 也可以在桌面空白處長按 →「小工具」找到「丸記麥克風小工具」，擺放並排大按鈕。");
        tip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        tip.setTextColor(Color.parseColor("#4B5563"));
        tip.setLineSpacing(dp(4), 1f);
        root.addView(tip);

        setContentView(scroll);
    }

    private void updateLedgerVisibility(String app) {
        if (ledgerBtn != null) {
            ledgerBtn.setVisibility(Prefs.APP_MONEY.equals(app) ? View.VISIBLE : View.GONE);
        }
    }

    private RadioButton makeRadio(String text, int id) {
        RadioButton rb = new RadioButton(this);
        rb.setId(id);
        rb.setText(text);
        rb.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17);
        rb.setTextColor(Color.parseColor("#1F2937"));
        rb.setPadding(dp(6), dp(10), dp(6), dp(10));
        return rb;
    }

    private Button makeActionBtn(String label, String hexColor, String mode) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setAllCaps(false);
        b.setGravity(Gravity.CENTER);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor(hexColor));
        bg.setCornerRadius(dp(14));
        b.setBackground(bg);
        b.setPadding(dp(16), dp(16), dp(16), dp(16));
        b.setOnClickListener(v -> {
            Intent i = new Intent(this, VoiceDispatchActivity.class);
            i.putExtra(VoiceDispatchActivity.EXTRA_MODE, mode);
            startActivity(i);
        });
        return b;
    }

    private View spacer(int heightDp) {
        View v = new View(this);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(heightDp)));
        return v;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
