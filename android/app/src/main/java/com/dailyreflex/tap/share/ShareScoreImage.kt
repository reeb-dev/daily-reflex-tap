package com.dailyreflex.tap.share

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object ShareScoreImage {

    fun share(
        context: Context,
        reactionMs: Int,
        bestMs: Int?,
        streakDays: Int,
        chooserTitle: String
    ) {
        val bitmap = renderCard(reactionMs, bestMs, streakDays)
        val cacheDir = File(context.cacheDir, "share").apply { mkdirs() }
        val file = File(cacheDir, "score_${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }

    private fun renderCard(reactionMs: Int, bestMs: Int?, streakDays: Int): Bitmap {
        val w = 1080
        val h = 1080
        val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(Color.parseColor("#1B5E20"))

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 56f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val msPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#FFD54F")
            textSize = 140f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#E8F5E9")
            textSize = 42f
        }

        canvas.drawText("Daily Reflex Tap", 80f, 120f, titlePaint)
        canvas.drawText("${reactionMs}ms", 80f, 320f, msPaint)
        bestMs?.let { canvas.drawText("Best: ${it}ms", 80f, 420f, subPaint) }
        if (streakDays > 0) {
            canvas.drawText("Streak: $streakDays days", 80f, 500f, subPaint)
        }
        canvas.drawText("Can you beat me?", 80f, h - 80f, subPaint)
        return bitmap
    }
}
