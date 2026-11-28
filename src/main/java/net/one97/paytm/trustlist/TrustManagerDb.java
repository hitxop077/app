package net.one97.paytm.trustlist;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TrustManagerDb extends SQLiteOpenHelper {
    public TrustManagerDb(Context context) {
        super(context, "trustmanager.db", (SQLiteDatabase.CursorFactory) null, 2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS trustmanagerSmsTable ( _id INTEGER PRIMARY KEY AUTOINCREMENT, txnId TEXT , amount TEXT , time TEXT , smsList TEXT  , manualOtp TEXT  , mask_mobile_no TEXT  , retryCount INTEGER DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS deductionSmsTable ( _id INTEGER PRIMARY KEY AUTOINCREMENT, time TEXT , smsList TEXT  , sender TEXT  )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'trustmanagerSmsTable'");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'deductionSmsTable'");
        onCreate(sQLiteDatabase);
    }
}
