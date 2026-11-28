package com.aa.perfiossdk;

import android.content.Context;
import androidx.room.H8UuVVi;
import com.aa.db.AnumatiDatabase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class AnumatiDBClient {
    private static AnumatiDatabase anumatiDB;

    public static synchronized AnumatiDatabase getInstance(Context context) {
        try {
            if (anumatiDB == null) {
                anumatiDB = (AnumatiDatabase) H8UuVVi.eszJ2B0a(context.getApplicationContext(), AnumatiDatabase.class, "AnumatiDatabase.db").ivfTYNl().zDWsfFRp();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return anumatiDB;
    }
}
