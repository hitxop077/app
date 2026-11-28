package net.one97.paytm.trustlist;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TMDbManager {
    public static TMDbManager aXYSYCVY;
    public SQLiteOpenHelper eszJ2B0a = new TrustManagerDb(CJRJarvisApplication.getAppContext());

    private TMDbManager() {
    }

    public static TMDbManager eszJ2B0a() {
        if (aXYSYCVY == null) {
            aXYSYCVY = new TMDbManager();
        }
        return aXYSYCVY;
    }

    public SQLiteDatabase aXYSYCVY() {
        return this.eszJ2B0a.getWritableDatabase();
    }
}
