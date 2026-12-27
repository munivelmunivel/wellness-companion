package com.example.wellness_companion.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.wellness_companion.R

class WellnessDashboardWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_ADD_WATER = "com.example.wellness_companion.ACTION_ADD_WATER"
        const val ACTION_TOGGLE_WALK = "com.example.wellness_companion.ACTION_TOGGLE_WALK"
        const val PREFS_NAME = "HomeWidgetPreferences"
        const val KEY_WATER_ML = "today_water_ml"
        const val KEY_WALK_ACTIVE = "walk_timer_active"
    }

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        when (intent.action) {
            ACTION_ADD_WATER -> {
                val current = prefs.getInt(KEY_WATER_ML, 0)
                prefs.edit().putInt(KEY_WATER_ML, current + 250).apply()
            }
            ACTION_TOGGLE_WALK -> {
                val active = prefs.getBoolean(KEY_WALK_ACTIVE, false)
                prefs.edit().putBoolean(KEY_WALK_ACTIVE, !active).apply()
            }
        }
        val manager = AppWidgetManager.getInstance(context)
        val ids = manager.getAppWidgetIds(ComponentName(context, WellnessDashboardWidgetProvider::class.java))
        onUpdate(context, manager, ids)
    }

    private fun updateWidget(context: Context, manager: AppWidgetManager, appWidgetId: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val waterMl = prefs.getInt(KEY_WATER_ML, 0)
        val walkActive = prefs.getBoolean(KEY_WALK_ACTIVE, false)

        val blessings = listOf(
            "🙏 Om Saravana Bhava",
            "🦚 Velundu Vinaiyillai",
            "✨ Vetri Vel Muruganukku Arohara",
            "🌿 Stay Blessed, Hydrated & Calm"
        )
        val blessing = blessings[(waterMl / 250) % blessings.size]

        val views = RemoteViews(context.packageName, R.layout.widget_wellness_4x2)
        views.setTextViewText(R.id.widget_4x2_blessing, blessing)
        views.setTextViewText(R.id.widget_4x2_water_status, "Water: ${waterMl} ml")
        views.setTextViewText(R.id.widget_4x2_walk_btn, if (walkActive) "Stop Walk" else "Start Walk")

        val waterIntent = Intent(context, WellnessDashboardWidgetProvider::class.java).apply {
            action = ACTION_ADD_WATER
        }
        val waterPending = PendingIntent.getBroadcast(
            context, 1, waterIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_4x2_water_btn, waterPending)

        val walkIntent = Intent(context, WellnessDashboardWidgetProvider::class.java).apply {
            action = ACTION_TOGGLE_WALK
        }
        val walkPending = PendingIntent.getBroadcast(
            context, 2, walkIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_4x2_walk_btn, walkPending)

        manager.updateAppWidget(appWidgetId, views)
    }
}
