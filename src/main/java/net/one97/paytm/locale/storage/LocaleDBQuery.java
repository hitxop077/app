package net.one97.paytm.locale.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.LangEntity;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.UvR31Td;
import p533re.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LocaleDBQuery {
    private static String KEY_IS_UPDATE_LANG_PUSH_RECEIVED = "isTOUpdateLangPushReceived";
    private static String KEY_LAST_UPDATED_TIMESTAMP = "localeLastUpdatedTimeStamp";
    public static final String NO_VALUE = "%%{{<<NO_VALUE>>}}%%";
    private static volatile LocaleDBQuery instance;
    private SQLiteDatabase mDB;
    private LocaleDBHelper mDBHelper;

    private LocaleDBQuery() {
        LocaleDBHelper localeDBHelper = new LocaleDBHelper(CJRJarvisApplication.getAppContext());
        this.mDBHelper = localeDBHelper;
        this.mDB = localeDBHelper.getWritableDatabase();
    }

    private String arraysToStr(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(" , ");
            }
            sb2.append("'" + strArr[i10] + "'");
        }
        return sb2.toString();
    }

    private static void closeCursor(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        try {
            cursor.close();
        } catch (Exception unused) {
        }
    }

    public static LocaleDBQuery getDB() {
        if (instance == null) {
            synchronized (LocaleDBQuery.class) {
                try {
                    if (instance == null) {
                        instance = new LocaleDBQuery();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private Cursor getData(int i10, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return this.mDB.query(LocaleDBContract.getTableName(i10), new String[]{LocaleDBContract.BaseTable.KEY, "message"}, null, null, null, null, null);
        }
        String strArraysToStr = arraysToStr(strArr);
        return this.mDB.query(LocaleDBContract.getTableName(i10), new String[]{LocaleDBContract.BaseTable.KEY, "message"}, "key_name in ( " + strArraysToStr + " ) ", null, null, null, null);
    }

    public static long getLastUpdatedTimeStamp(int i10) {
        return CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).rtsRj(KEY_LAST_UPDATED_TIMESTAMP + "_" + i10, 0L, false);
    }

    public static int getRowCount(int i10) {
        Cursor cursorRawQuery = getDB().mDB.rawQuery("SELECT  message FROM " + LocaleDBContract.getTableName(i10), null);
        int count = cursorRawQuery.getCount();
        closeCursor(cursorRawQuery);
        return count;
    }

    public static boolean isToUpdateLangByPush() {
        return CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).qLLw0g(KEY_IS_UPDATE_LANG_PUSH_RECEIVED, false, false);
    }

    public static void saveLastUpdatedTimeStamp(int i10) {
        CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).nyeBEo(KEY_LAST_UPDATED_TIMESTAMP + "_" + i10, System.currentTimeMillis(), false);
    }

    public static void savePushReceivedToUpdateLang(boolean z10) {
        CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).eImdmIyv(KEY_IS_UPDATE_LANG_PUSH_RECEIVED, z10, false);
    }

    public List<LangEntity> getDataList(int i10, String... strArr) {
        ArrayList arrayList = new ArrayList();
        Cursor data = getData(i10, strArr);
        if (data == null || !data.moveToFirst()) {
            closeCursor(data);
            return arrayList;
        }
        for (int i11 = 0; i11 < data.getCount(); i11++) {
            data.moveToPosition(i11);
            arrayList.add(new LangEntity(data.getString(data.getColumnIndex(LocaleDBContract.BaseTable.KEY)), data.getString(data.getColumnIndex("message"))));
        }
        closeCursor(data);
        return arrayList;
    }

    public List<LangEntity> getDataListForServiceId(String str, String str2, String[] strArr) {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        int languageIdFromLocale = LocaleDBContract.getLanguageIdFromLocale(str);
        if (strArr == null || strArr.length == 0) {
            cursorQuery = this.mDB.query(LocaleDBContract.getTableName(languageIdFromLocale), new String[]{LocaleDBContract.BaseTable.KEY, "message"}, "service_id LIKE '" + str2 + "'", null, null, null, null);
        } else {
            String strArraysToStr = arraysToStr(strArr);
            cursorQuery = this.mDB.query(LocaleDBContract.getTableName(languageIdFromLocale), new String[]{LocaleDBContract.BaseTable.KEY, "message"}, "service_id LIKE '" + str2 + "' AND " + LocaleDBContract.BaseTable.KEY + " IN ( " + strArraysToStr + " ) ", null, null, null, null);
        }
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            closeCursor(cursorQuery);
            return arrayList;
        }
        cursorQuery.toString();
        cursorQuery.getCount();
        for (int i10 = 0; i10 < cursorQuery.getCount(); i10++) {
            cursorQuery.moveToPosition(i10);
            arrayList.add(new LangEntity(cursorQuery.getString(cursorQuery.getColumnIndex(LocaleDBContract.BaseTable.KEY)), cursorQuery.getString(cursorQuery.getColumnIndex("message"))));
        }
        closeCursor(cursorQuery);
        return arrayList;
    }

    public Map<String, String> getDataMap(int i10, String... strArr) {
        HashMap map = new HashMap();
        Cursor data = getData(i10, strArr);
        if (data != null && data.moveToFirst()) {
            for (int i11 = 0; i11 < data.getCount(); i11++) {
                data.moveToPosition(i11);
                map.put(data.getString(data.getColumnIndex(LocaleDBContract.BaseTable.KEY)), data.getString(data.getColumnIndex("message")));
            }
            closeCursor(data);
        }
        return map;
    }

    public Long getLastTimestampForLanguageAndServiceId(String str, String str2) {
        try {
            Cursor cursorQuery = this.mDB.query(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.TABLE_NAME, new String[]{LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LAST_UPDATE_TIMESTAMP}, "lang_id = '" + str + "' AND " + LocaleDBContract.BaseTable.SERVICE_ID + " = '" + str2 + "'", null, null, null, null, "1");
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                Long lValueOf = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LAST_UPDATE_TIMESTAMP)));
                closeCursor(cursorQuery);
                return lValueOf;
            }
            closeCursor(cursorQuery);
            return 0L;
        } catch (Throwable th2) {
            try {
                th2.getMessage();
                return 0L;
            } finally {
                closeCursor(null);
            }
        }
    }

    public boolean insertLanguageAndServiceIdTimestamp(String str, String str2) {
        SQLiteDatabase sQLiteDatabase;
        this.mDB.beginTransaction();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LANG_ID, str);
            contentValues.put(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LAST_UPDATE_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
            contentValues.put(LocaleDBContract.BaseTable.SERVICE_ID, str2);
            this.mDB.insert(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.TABLE_NAME, null, contentValues);
            this.mDB.setTransactionSuccessful();
            return true;
        } catch (Exception unused) {
            return false;
        } finally {
            this.mDB.endTransaction();
        }
    }

    public synchronized boolean saveData(String str, String str2, String str3) {
        try {
            int languageIdFromLocale = LocaleDBContract.getLanguageIdFromLocale(str);
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(LocaleDBContract.BaseTable.KEY, str2);
                contentValues.put(LocaleDBContract.LocaleToLangColumnName(str), str3);
                if (getDataList(languageIdFromLocale, str2).size() > 0) {
                    this.mDB.update(LocaleDBContract.getTableName(languageIdFromLocale), contentValues, LocaleDBContract.BaseTable.KEY, new String[]{str2});
                } else {
                    this.mDB.insert(LocaleDBContract.getTableName(languageIdFromLocale), null, contentValues);
                }
            } catch (Exception unused) {
                return false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 A[Catch: all -> 0x001b, Exception -> 0x001d, LOOP:0: B:12:0x0021->B:13:0x0023, LOOP_END, Merged into TryCatch #1 {all -> 0x001b, Exception -> 0x001d, blocks: (B:4:0x0014, B:15:0x002e, B:17:0x0034, B:20:0x003d, B:22:0x0043, B:24:0x005e, B:19:0x003a, B:11:0x001f, B:13:0x0023, B:28:0x0073), top: B:33:0x0014 }] */
    public void updateDataList(final HashMap<String, String> map, String str, String... strArr) {
        int i10;
        Cursor data = getData(LocaleDBContract.getLanguageIdFromLocale(str), strArr);
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        if (data != null) {
            try {
                if (data.getCount() == 0) {
                    for (String str2 : strArr) {
                        map.put(str2, null);
                    }
                }
            } catch (Exception e10) {
                UvR31Td.rJCQt16(LocaleDBQuery.class.getName(), "cursorWindowAllocation", e10);
                return;
            } finally {
                closeCursor(data);
                hashSet.forEach(new Consumer() { // from class: net.one97.paytm.locale.storage.MY3jR
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        map.put((String) obj, LocaleDBQuery.NO_VALUE);
                    }
                });
            }
        } else {
            while (i10 < r2) {
                map.put(str2, null);
            }
        }
        if (data == null || !data.moveToFirst() || !data.moveToFirst()) {
            closeCursor(data);
        }
        for (int i11 = 0; i11 < data.getCount(); i11++) {
            data.moveToPosition(i11);
            String string = data.getString(data.getColumnIndex(LocaleDBContract.BaseTable.KEY));
            String string2 = data.getString(data.getColumnIndex("message"));
            if (string2 != null) {
                map.put(string, string2);
                hashSet.remove(string);
            }
        }
    }

    public synchronized boolean saveData(int i10, ArrayList<LangEntity> arrayList, N1vNRFSd.LNd998w lNd998w) {
        if (arrayList != null) {
            try {
                if (arrayList.size() != 0) {
                    if (LocaleDBContract.isIndexingEnabled()) {
                        this.mDB.execSQL(LocaleDBContract.SQL_DROP_LOCALE_TABLE_INDEX(i10));
                    }
                    getRowCount(i10);
                    this.mDB.beginTransaction();
                    try {
                        try {
                            int size = arrayList.size();
                            ContentValues contentValues = new ContentValues();
                            for (int i11 = 0; i11 < size; i11++) {
                                LangEntity langEntity = arrayList.get(i11);
                                contentValues.put(LocaleDBContract.BaseTable.KEY, langEntity.getKey());
                                contentValues.put("message", langEntity.getValue());
                                this.mDB.insert(LocaleDBContract.getTableName(i10), null, contentValues);
                            }
                            this.mDB.setTransactionSuccessful();
                            this.mDB.endTransaction();
                            if (LocaleDBContract.isIndexingEnabled()) {
                                this.mDB.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(i10));
                            }
                            return true;
                        } catch (Exception e10) {
                            e10.getMessage();
                            this.mDB.endTransaction();
                            if (LocaleDBContract.isIndexingEnabled()) {
                                this.mDB.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(i10));
                            }
                            return false;
                        }
                    } catch (Throwable th2) {
                        this.mDB.endTransaction();
                        if (LocaleDBContract.isIndexingEnabled()) {
                            this.mDB.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(i10));
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return false;
    }

    public List<LangEntity> getDataList(String str, String... strArr) {
        int languageIdFromLocale = LocaleDBContract.getLanguageIdFromLocale(str);
        ArrayList arrayList = new ArrayList();
        Cursor data = getData(languageIdFromLocale, strArr);
        try {
            if (data != null) {
                try {
                    if (data.moveToFirst() && data.moveToFirst()) {
                        for (int i10 = 0; i10 < data.getCount(); i10++) {
                            data.moveToPosition(i10);
                            String string = data.getString(data.getColumnIndex(LocaleDBContract.BaseTable.KEY));
                            String string2 = data.getString(data.getColumnIndex("message"));
                            if (string2 != null) {
                                arrayList.add(new LangEntity(string, string2));
                            }
                        }
                        closeCursor(data);
                        return arrayList;
                    }
                } catch (Exception e10) {
                    UvR31Td.rJCQt16(LocaleDBQuery.class.getName(), "cursorWindowAllocation", e10);
                    closeCursor(data);
                    return arrayList;
                }
            }
            closeCursor(data);
            closeCursor(data);
            return arrayList;
        } catch (Throwable th2) {
            closeCursor(data);
            throw th2;
        }
    }

    public synchronized boolean saveData(String str, ArrayList<LangEntity> arrayList, String str2) {
        try {
            int languageIdFromLocale = LocaleDBContract.getLanguageIdFromLocale(str);
            if (arrayList != null && arrayList.size() != 0) {
                if (LocaleDBContract.isIndexingEnabled()) {
                    this.mDB.execSQL(LocaleDBContract.SQL_DROP_LOCALE_TABLE_INDEX(languageIdFromLocale));
                }
                this.mDB.beginTransaction();
                try {
                    try {
                        int size = arrayList.size();
                        ContentValues contentValues = new ContentValues();
                        for (int i10 = 0; i10 < size; i10++) {
                            LangEntity langEntity = arrayList.get(i10);
                            contentValues.put(LocaleDBContract.BaseTable.KEY, langEntity.getKey());
                            contentValues.put("message", langEntity.getValue());
                            contentValues.put(LocaleDBContract.BaseTable.SERVICE_ID, str2);
                            this.mDB.insert(LocaleDBContract.getTableName(languageIdFromLocale), null, contentValues);
                        }
                        this.mDB.setTransactionSuccessful();
                        this.mDB.endTransaction();
                        if (LocaleDBContract.isIndexingEnabled()) {
                            this.mDB.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(languageIdFromLocale));
                        }
                        return true;
                    } catch (Exception unused) {
                        this.mDB.endTransaction();
                        if (LocaleDBContract.isIndexingEnabled()) {
                            this.mDB.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(languageIdFromLocale));
                        }
                        return false;
                    }
                } catch (Throwable th2) {
                    this.mDB.endTransaction();
                    if (LocaleDBContract.isIndexingEnabled()) {
                        this.mDB.execSQL(LocaleDBContract.SQL_CREATE_LOCALE_TABLE_INDEX(languageIdFromLocale));
                    }
                    throw th2;
                }
            }
            return false;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
