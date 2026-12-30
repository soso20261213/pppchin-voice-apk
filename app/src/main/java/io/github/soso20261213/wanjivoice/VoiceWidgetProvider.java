package io.github.soso20261213.wanjivoice;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class VoiceWidgetProvider extends AppWidgetProvider {
    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int widgetId : appWidgetIds) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_voice);

            Intent ledgerIntent = new Intent(context, VoiceDispatchActivity.class);
            ledgerIntent.putExtra(VoiceDispatchActivity.EXTRA_MODE, "ledger");
            ledgerIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            PendingIntent ledgerPi = PendingIntent.getActivity(
                    context, 100, ledgerIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            views.setOnClickPendingIntent(R.id.btn_widget_ledger, ledgerPi);

            Intent noteIntent = new Intent(context, VoiceDispatchActivity.class);
            noteIntent.putExtra(VoiceDispatchActivity.EXTRA_MODE, "voice");
            noteIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            PendingIntent notePi = PendingIntent.getActivity(
                    context, 101, noteIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            views.setOnClickPendingIntent(R.id.btn_widget_note, notePi);

            Intent searchIntent = new Intent(context, VoiceDispatchActivity.class);
            searchIntent.putExtra(VoiceDispatchActivity.EXTRA_MODE, "search");
            searchIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            PendingIntent searchPi = PendingIntent.getActivity(
                    context, 102, searchIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            views.setOnClickPendingIntent(R.id.btn_widget_search, searchPi);

            appWidgetManager.updateAppWidget(widgetId, views);
        }
    }
}
