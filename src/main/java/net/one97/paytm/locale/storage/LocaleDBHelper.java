package net.one97.paytm.locale.storage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
class LocaleDBHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "AppLocale.db";
    public static final int DATABASE_VERSION = 5;

    public LocaleDBHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 5);
    }

    private void addUniqueConstraints(int i10, SQLiteDatabase sQLiteDatabase) {
        try {
            if (LocaleDBContract.isIndexingEnabled()) {
                sQLiteDatabase.execSQL(LocaleDBContract.SQL_DROP_LOCALE_TABLE_INDEX(i10));
            }
            sQLiteDatabase.execSQL("ALTER TABLE " + LocaleDBContract.getTableName(i10) + " RENAME TO " + LocaleDBContract.getTempTableName(i10));
            createTablesAndIndexOptional(i10, sQLiteDatabase, false);
            sQLiteDatabase.execSQL("INSERT INTO " + LocaleDBContract.getTableName(i10) + "(id, " + LocaleDBContract.BaseTable.KEY + ", message, " + LocaleDBContract.BaseTable.SERVICE_ID + ") SELECT id, " + LocaleDBContract.BaseTable.KEY + ", message, '" + LocaleDBContract.DEFAULT_SERVICE_ID + "' FROM " + LocaleDBContract.getTempTableName(i10));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("DROP TABLE ");
            sb2.append(LocaleDBContract.getTempTableName(i10));
            sQLiteDatabase.execSQL(sb2.toString());
            if (LocaleDBContract.isIndexingEnabled()) {
                sQLiteDatabase.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(i10));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void addUniqueConstraintsInAllTable(SQLiteDatabase sQLiteDatabase) {
        addUniqueConstraints(0, sQLiteDatabase);
        addUniqueConstraints(1, sQLiteDatabase);
        addUniqueConstraints(2, sQLiteDatabase);
        addUniqueConstraints(3, sQLiteDatabase);
        addUniqueConstraints(4, sQLiteDatabase);
        addUniqueConstraints(5, sQLiteDatabase);
        addUniqueConstraints(6, sQLiteDatabase);
        addUniqueConstraints(7, sQLiteDatabase);
        addUniqueConstraints(8, sQLiteDatabase);
        addUniqueConstraints(9, sQLiteDatabase);
        addUniqueConstraints(10, sQLiteDatabase);
        addUniqueConstraints(12, sQLiteDatabase);
    }

    private void createDBRefreshTable(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(LocaleDBContract.SQL_CREATE_DB_REFRESH_TABLE());
    }

    private void createTablesAndIndex(int i10, SQLiteDatabase sQLiteDatabase) {
        createTablesAndIndexOptional(i10, sQLiteDatabase, true);
    }

    private void createTablesAndIndexOptional(int i10, SQLiteDatabase sQLiteDatabase, boolean z10) {
        sQLiteDatabase.execSQL(LocaleDBContract.SQL_CREATE_TABLE(i10));
        if (LocaleDBContract.isIndexingEnabled() && z10) {
            sQLiteDatabase.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(i10));
        }
    }

    private void updateLocaleDB(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        addUniqueConstraintsInAllTable(sQLiteDatabase);
        createDBRefreshTable(sQLiteDatabase);
        sQLiteDatabase.setTransactionSuccessful();
        sQLiteDatabase.endTransaction();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        createTablesAndIndex(0, sQLiteDatabase);
        createTablesAndIndex(1, sQLiteDatabase);
        createTablesAndIndex(2, sQLiteDatabase);
        createTablesAndIndex(3, sQLiteDatabase);
        createTablesAndIndex(4, sQLiteDatabase);
        createTablesAndIndex(5, sQLiteDatabase);
        createTablesAndIndex(6, sQLiteDatabase);
        createTablesAndIndex(7, sQLiteDatabase);
        createTablesAndIndex(8, sQLiteDatabase);
        createTablesAndIndex(9, sQLiteDatabase);
        createTablesAndIndex(10, sQLiteDatabase);
        createTablesAndIndex(12, sQLiteDatabase);
        createDBRefreshTable(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i11 <= i10) {
            onCreate(sQLiteDatabase);
            return;
        }
        if (i10 < 3) {
            createTablesAndIndex(12, sQLiteDatabase);
        }
        updateLocaleDB(sQLiteDatabase);
    }
}
