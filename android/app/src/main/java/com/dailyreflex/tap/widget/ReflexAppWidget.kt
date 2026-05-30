package com.dailyreflex.tap.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.dailyreflex.tap.MainActivity
import com.dailyreflex.tap.R
import com.dailyreflex.tap.data.ScoreRepository

class ReflexAppWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val repo = ScoreRepository(context)
        val best = repo.getBestReactionMs()
        val streak = repo.getStreakDays()
        val target = repo.getDailyChallengeTargetMs()

        for (id in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_reflex)
            views.setTextViewText(
                R.id.widget_best,
                best?.let { "${it}ms" } ?: context.getString(R.string.menu_no_record)
            )
            views.setTextViewText(R.id.widget_streak, context.getString(R.string.widget_streak, streak))
            views.setTextViewText(
                R.id.widget_challenge,
                context.getString(R.string.widget_daily_target, target)
            )
            val open = PendingIntent.getActivity(
                context,
                0,
                Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_root, open)
            appWidgetManager.updateAppWidget(id, views)
        }
    }
}
