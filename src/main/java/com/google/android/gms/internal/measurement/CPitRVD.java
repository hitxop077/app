package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CPitRVD extends SQLiteOpenHelper {
    public CPitRVD(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        this(context, str, null, 1, AjKBk.eszJ2B0a);
    }

    public CPitRVD(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, AjKBk ajKBk) {
        super(context, (str == null || KpPYc30.eszJ2B0a().zDWsfFRp(str, ajKBk, ROakya.SQLITE_OPEN_HELPER_TYPE).equals("")) ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
    }
}
