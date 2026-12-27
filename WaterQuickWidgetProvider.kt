package com.example.wellness_companion.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.wellness_companion.R

class WaterQuickWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_ADD_WATER = "com.example.wellness_companion.ACTION_ADD_WATER"
        const val PREFS_NAME = "HomeWidgetPreferences"
        const val KEY_WATER_ML = "today_water_ml"
    }

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_ADD_WATER) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val current = prefs.getInt(KEY_WATER_ML, 0)
            prefs.edit().putInt(KEY_WATER_ML, current + 250).apply()

            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, WaterQuickWidgetProvider::class.java))
            onUpdate(context, manager, ids)
        }
    }

    private fun updateWidget(context: Context, manager: AppWidgetManager, appWidgetId: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val waterMl = prefs.getInt(KEY_WATER_ML, 0)

        val views = RemoteViews(context.packageName, R.layout.widget_water_1x1)
        views.setTextViewText(R.id.widget_water_text, "${waterMl}ml")

        val intent = Intent(context, WaterQuickWidgetProvider::class.java).apply {
            action = ACTION_ADD_WATER
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_water_root, pendingIntent)
        manager.updateAppWidget(appWidgetId, views)
    }
}
