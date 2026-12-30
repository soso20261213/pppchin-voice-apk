package io.github.soso20261213.wanjivoice;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class VoiceLedgerActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent i = new Intent(this, VoiceDispatchActivity.class);
        i.putExtra(VoiceDispatchActivity.EXTRA_MODE, "ledger");
        startActivity(i);
        finish();
    }
}
