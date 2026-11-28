package bcbyb2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r {
    public static void aXYSYCVY(O4dWSEah o4dWSEah, SQLiteDatabase sQLiteDatabase) {
        if (o4dWSEah == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(com.google.android.gms.internal.measurement.KpPYc30.eszJ2B0a().dUI84(sQLiteDatabase.getPath()));
        if (!file.setReadable(false, false)) {
            o4dWSEah.d3penA().eszJ2B0a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            o4dWSEah.d3penA().eszJ2B0a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            o4dWSEah.d3penA().eszJ2B0a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        o4dWSEah.d3penA().eszJ2B0a("Failed to turn on database write permission for owner");
    }

    public static void eLbhX59K(O4dWSEah o4dWSEah, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        if (o4dWSEah == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        if (!zDWsfFRp(o4dWSEah, sQLiteDatabase, str)) {
            sQLiteDatabase.execSQL(str2);
        }
        try {
            Set setEszJ2B0a = eszJ2B0a(sQLiteDatabase, str);
            for (String str4 : str3.split(",")) {
                if (!setEszJ2B0a.remove(str4)) {
                    throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                }
            }
            if (strArr != null) {
                for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                    if (!setEszJ2B0a.remove(strArr[i10])) {
                        sQLiteDatabase.execSQL(strArr[i10 + 1]);
                    }
                }
            }
            if (setEszJ2B0a.isEmpty()) {
                return;
            }
            o4dWSEah.d3penA().eLbhX59K("Table has extra columns. table, columns", str, TextUtils.join(", ", setEszJ2B0a));
        } catch (SQLiteException e10) {
            o4dWSEah.gA0EO().aXYSYCVY("Failed to verify columns on table that was just created", str);
            throw e10;
        }
    }

    public static Set eszJ2B0a(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static boolean zDWsfFRp(O4dWSEah o4dWSEah, SQLiteDatabase sQLiteDatabase, String str) {
        if (o4dWSEah == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
                return zMoveToFirst;
            } catch (SQLiteException e10) {
                o4dWSEah.d3penA().eLbhX59K("Error querying for table", str, e10);
                if (cursorQuery == null) {
                    return false;
                }
                cursorQuery.close();
                return false;
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }
}
