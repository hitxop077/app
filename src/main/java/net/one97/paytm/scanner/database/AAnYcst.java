package net.one97.paytm.scanner.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst extends SQLiteOpenHelper {
    public static volatile AAnYcst njNibPNp;

    public AAnYcst(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        super(context, str, cursorFactory, i10);
    }

    public static AAnYcst eszJ2B0a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        if (njNibPNp == null) {
            synchronized (AAnYcst.class) {
                try {
                    if (njNibPNp == null) {
                        njNibPNp = new AAnYcst(context, str, cursorFactory, i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return njNibPNp;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE event_logs(id INTEGER PRIMARY KEY,param_1 TEXT,param_2 TEXT,time TEXT,type TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE contact_logs(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE contact_logs_temp(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE quick_pay(id TEXT PRIMARY KEY,quick_pay_details TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE recent_qr_table(_id INTEGER PRIMARY KEY AUTOINCREMENT,qr_code_id TEXT,qr_details_json TEXT,qr_timestamp INTEGER)");
        sQLiteDatabase.execSQL("CREATE INDEX timeStampIndex ON recent_qr_table(qr_timestamp)");
        sQLiteDatabase.execSQL("CREATE TABLE cst_reasons(_id TEXT PRIMARY KEY,reason_level TEXT,cst_reasons_detail TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS contact_logs");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS contact_logs_temp");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS quick_pay");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS IPLMatchTable");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS IPLTeamTable");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS IPLResultTable");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_logs");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS recent_qr_table");
        sQLiteDatabase.execSQL("CREATE TABLE contact_logs(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE contact_logs_temp(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE quick_pay(id TEXT PRIMARY KEY,quick_pay_details TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE event_logs(id INTEGER PRIMARY KEY,param_1 TEXT,param_2 TEXT,time TEXT,type TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE recent_qr_table(_id INTEGER PRIMARY KEY AUTOINCREMENT,qr_code_id TEXT,qr_details_json TEXT,qr_timestamp INTEGER)");
        sQLiteDatabase.execSQL("CREATE INDEX timeStampIndex ON recent_qr_table(qr_timestamp)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 == 1) {
            sQLiteDatabase.execSQL("CREATE TABLE contact_logs(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
            sQLiteDatabase.execSQL("CREATE TABLE contact_logs_temp(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
        }
        if (i10 < 4) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS contact_logs");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS contact_logs_temp");
            sQLiteDatabase.execSQL("CREATE TABLE contact_logs(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
            sQLiteDatabase.execSQL("CREATE TABLE contact_logs_temp(id INTEGER PRIMARY KEY,contact_id TEXT,contact_number TEXT UNIQUE,formatted_contact_number TEXT,display_name TEXT,user TEXT,update_time TEXT,contact_version TEXT,is_deleted TEXT,is_paytm_contact TEXT,is_synced_with_server TEXT)");
        }
        if (i10 < 5) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS IPLMatchTable");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS IPLTeamTable");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS IPLResultTable");
        }
        if (i10 < 6) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS quick_pay");
            sQLiteDatabase.execSQL("CREATE TABLE quick_pay(id TEXT PRIMARY KEY,quick_pay_details TEXT)");
        }
        if (i10 < 7) {
            sQLiteDatabase.execSQL("CREATE TABLE recent_qr_table(_id INTEGER PRIMARY KEY AUTOINCREMENT,qr_code_id TEXT,qr_details_json TEXT,qr_timestamp INTEGER)");
            sQLiteDatabase.execSQL("CREATE INDEX timeStampIndex ON recent_qr_table(qr_timestamp)");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cst_reasons");
            sQLiteDatabase.execSQL("CREATE TABLE cst_reasons(_id TEXT PRIMARY KEY,reason_level TEXT,cst_reasons_detail TEXT)");
        }
    }
}
