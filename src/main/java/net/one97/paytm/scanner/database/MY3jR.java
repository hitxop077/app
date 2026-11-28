package net.one97.paytm.scanner.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR {
    public static volatile MY3jR eLbhX59K;
    public SQLiteDatabase aXYSYCVY;
    public SQLiteOpenHelper eszJ2B0a;

    public MY3jR(Context context) {
        this.eszJ2B0a = AAnYcst.eszJ2B0a(context, "paytm.db", null, 8);
    }

    public static synchronized MY3jR eLbhX59K(Context context) {
        try {
            if (eLbhX59K == null) {
                synchronized (AAnYcst.class) {
                    try {
                        if (eLbhX59K == null) {
                            eLbhX59K = new MY3jR(context);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return eLbhX59K;
    }

    public SQLiteDatabase aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public int eszJ2B0a() {
        try {
            if (!zDWsfFRp()) {
                ivfTYNl();
            }
            return this.aXYSYCVY.delete("event_logs", null, null);
        } catch (Exception unused) {
            return -1;
        }
    }

    public SQLiteDatabase ivfTYNl() {
        SQLiteDatabase writableDatabase = this.eszJ2B0a.getWritableDatabase();
        this.aXYSYCVY = writableDatabase;
        return writableDatabase;
    }

    public boolean zDWsfFRp() {
        SQLiteDatabase sQLiteDatabase = this.aXYSYCVY;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.isOpen();
        }
        return false;
    }
}
