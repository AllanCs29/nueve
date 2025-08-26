package com.example.routineapp.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.time.LocalDate

private const val PREF = "routine_store"
private const val KEY_ITEMS = "items"
private const val KEY_EX = "exercises"
private const val KEY_DAY = "day_marker"
private const val KEY_HISTORY = "history"

private val gson = Gson()

fun saveItems(ctx: Context, items: List<RoutineItem>) {
    val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    sp.edit().putString(KEY_ITEMS, gson.toJson(items)).apply()
}

fun loadItems(ctx: Context): List<RoutineItem> {
    val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    val json = sp.getString(KEY_ITEMS, null) ?: return emptyList()
    val type = object : TypeToken<List<RoutineItem>>(){}.type
    return gson.fromJson(json, type)
}

fun saveExercises(ctx: Context, ex: List<Exercise>) {
    val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    sp.edit().putString(KEY_EX, gson.toJson(ex)).apply()
}

fun loadExercises(ctx: Context): List<Exercise> {
    val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    val json = sp.getString(KEY_EX, null) ?: return emptyList()
    val type = object : TypeToken<List<Exercise>>(){}.type
    return gson.fromJson(json, type)
}

fun markToday(ctx: Context) {
    ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        .edit().putString(KEY_DAY, LocalDate.now().toString()).apply()
}

fun isNewDay(ctx: Context): Boolean {
    val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    val day = sp.getString(KEY_DAY, null)
    return day != LocalDate.now().toString()
}

fun appendHistory(ctx: Context, done: Int, total: Int) {
    val list = loadHistory(ctx).toMutableList()
    list.add(DayHistory(done, total))
    ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        .edit().putString(KEY_HISTORY, gson.toJson(list)).apply()
}

fun loadHistory(ctx: Context): List<DayHistory> {
    val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    val json = sp.getString(KEY_HISTORY, null) ?: return emptyList()
    val type = object : TypeToken<List<DayHistory>>(){}.type
    return gson.fromJson(json, type)
}
