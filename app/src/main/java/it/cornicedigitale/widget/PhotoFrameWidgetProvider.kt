package it.cornicedigitale.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.net.Uri
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PhotoFrameWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { updateWidget(context, manager, it) }
    }

    companion object {
        fun updateWidget(context: Context, manager: AppWidgetManager, id: Int) {
            val views = RemoteViews(context.packageName, R.layout.widget_photo_frame)
            val uri = context.getSharedPreferences("widget_photos", Context.MODE_PRIVATE)
                .getString("photo_$id", null) ?: context.getSharedPreferences("widget_photos", Context.MODE_PRIVATE).getString("photo_default", null)
            if (uri != null) views.setImageViewUri(R.id.frame_photo, Uri.parse(uri))
            val date = SimpleDateFormat("EEEE d MMMM yyyy", Locale.ITALIAN).format(Date())
            views.setTextViewText(R.id.frame_date, date.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.ITALIAN) else it.toString() })
            manager.updateAppWidget(id, views)
        }
    }
}
