package com.example.routineapp.util

import android.content.Context
import android.graphics.pdf.PdfDocument
import android.os.Environment
import com.example.routineapp.data.RoutineItem
import java.io.File
import java.io.FileOutputStream
import java.time.LocalDate

object PdfExporter {
    fun exportToday(ctx: Context, items: List<RoutineItem>) {
        val doc = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = doc.startPage(pageInfo)
        val canvas = page.canvas
        val paint = android.graphics.Paint().apply {
            textSize = 14f
            isAntiAlias = true
        }
        var y = 40f
        canvas.drawText("RoutineApp — ${LocalDate.now()}", 40f, y, paint); y += 24f
        items.forEach {
            canvas.drawText("${it.time ?: "--:--"}  ${it.title}  ${if (it.done) "[✓]" else "[ ]"}", 40f, y, paint)
            y += 20f
        }
        doc.finishPage(page)
        val outDir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) ?: ctx.filesDir
        val file = File(outDir, "Routine_${LocalDate.now()}.pdf")
        FileOutputStream(file).use { doc.writeTo(it) }
        doc.close()
    }

    fun exportWeekly(ctx: Context, history: List<com.example.routineapp.data.DayHistory>) {
        val doc = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = doc.startPage(pageInfo)
        val canvas = page.canvas
        val paint = android.graphics.Paint().apply {
            textSize = 14f
            isAntiAlias = true
        }
        var y = 40f
        canvas.drawText("RoutineApp — Semana", 40f, y, paint); y += 24f
        history.takeLast(7).forEachIndexed { i, d ->
            canvas.drawText("Día ${i+1}: ${d.done}/${d.total} completadas", 40f, y, paint)
            y += 20f
        }
        doc.finishPage(page)
        val outDir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) ?: ctx.filesDir
        val file = File(outDir, "Routine_Week_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { doc.writeTo(it) }
        doc.close()
    }
}
