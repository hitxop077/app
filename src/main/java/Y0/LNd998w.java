package Y0;

import Z0.W7Cnq5;
import android.app.Activity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Environment;
import android.preference.PreferenceManager;
import com.google.zxing.VI3TfJlk;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.text.Typography;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final boolean aXYSYCVY;
    public final Activity eszJ2B0a;
    public static final String[] eLbhX59K = {"text", "display", "format", "timestamp", SFMiYa.KEY_DETAILS};
    public static final String[] zDWsfFRp = {"COUNT(1)"};
    public static final String[] ivfTYNl = {"id"};
    public static final String[] osx7Pl0E = {"id", SFMiYa.KEY_DETAILS};

    public LNd998w(Activity activity) {
        this.eszJ2B0a = activity;
        this.aXYSYCVY = PreferenceManager.getDefaultSharedPreferences(activity).getBoolean("preferences_history", true);
    }

    public static void osx7Pl0E(Cursor cursor, SQLiteDatabase sQLiteDatabase) {
        if (cursor != null) {
            cursor.close();
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public static Uri qLLw0g(String str) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        File file = new File(new File(Environment.getExternalStorageDirectory(), "BarcodeScanner"), "History");
        ?? r10 = 0;
        if (!file.exists() && !file.mkdirs()) {
            file.toString();
            return null;
        }
        File file2 = new File(file, "history-" + System.currentTimeMillis() + ".csv");
        try {
            try {
                outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2), Charset.forName("UTF-8"));
                try {
                    outputStreamWriter.write(str);
                    Uri uri = Uri.parse("file://" + file2.getAbsolutePath());
                    try {
                        outputStreamWriter.close();
                    } catch (IOException unused) {
                    }
                    return uri;
                } catch (IOException e10) {
                    e = e10;
                    file2.toString();
                    e.toString();
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (IOException e11) {
                e = e11;
                outputStreamWriter = null;
            } catch (Throwable th2) {
                th = th2;
                if (r10 != 0) {
                    try {
                        r10.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = file;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    public static String zPJpxWz(String str) {
        return str == null ? "" : str.replace("\"", "\"\"");
    }

    public CharSequence aXYSYCVY() throws Throwable {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery = null;
        try {
            writableDatabase = new MY3jR(this.eszJ2B0a).getWritableDatabase();
            try {
                cursorQuery = writableDatabase.query(SFMiYa.CASHBACK_SCREEN_HISTORY, eLbhX59K, null, null, null, null, "timestamp DESC");
                DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(2, 2);
                StringBuilder sb2 = new StringBuilder(1000);
                while (cursorQuery.moveToNext()) {
                    sb2.append(Typography.quote);
                    sb2.append(zPJpxWz(cursorQuery.getString(0)));
                    sb2.append("\",");
                    sb2.append(Typography.quote);
                    sb2.append(zPJpxWz(cursorQuery.getString(1)));
                    sb2.append("\",");
                    sb2.append(Typography.quote);
                    sb2.append(zPJpxWz(cursorQuery.getString(2)));
                    sb2.append("\",");
                    sb2.append(Typography.quote);
                    sb2.append(zPJpxWz(cursorQuery.getString(3)));
                    sb2.append("\",");
                    long j10 = cursorQuery.getLong(3);
                    sb2.append(Typography.quote);
                    sb2.append(zPJpxWz(dateTimeInstance.format(new Date(j10))));
                    sb2.append("\",");
                    sb2.append(Typography.quote);
                    sb2.append(zPJpxWz(cursorQuery.getString(4)));
                    sb2.append("\"\r\n");
                }
                osx7Pl0E(cursorQuery, writableDatabase);
                return sb2;
            } catch (Throwable th2) {
                th = th2;
                osx7Pl0E(cursorQuery, writableDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            writableDatabase = null;
        }
    }

    public void dUI84(int i10) throws Throwable {
        Throwable th2;
        SQLiteDatabase writableDatabase;
        Cursor cursor = null;
        try {
            writableDatabase = new MY3jR(this.eszJ2B0a).getWritableDatabase();
            try {
                Cursor cursorQuery = writableDatabase.query(SFMiYa.CASHBACK_SCREEN_HISTORY, ivfTYNl, null, null, null, null, "timestamp DESC");
                try {
                    cursorQuery.move(i10 + 1);
                    writableDatabase.delete(SFMiYa.CASHBACK_SCREEN_HISTORY, "id=" + cursorQuery.getString(0), null);
                    osx7Pl0E(cursorQuery, writableDatabase);
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    osx7Pl0E(cursor, writableDatabase);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            writableDatabase = null;
        }
    }

    public AAnYcst eLbhX59K(int i10) throws Throwable {
        Throwable th2;
        SQLiteDatabase readableDatabase;
        Cursor cursorQuery = null;
        try {
            readableDatabase = new MY3jR(this.eszJ2B0a).getReadableDatabase();
            try {
                cursorQuery = readableDatabase.query(SFMiYa.CASHBACK_SCREEN_HISTORY, eLbhX59K, null, null, null, null, "timestamp DESC");
                cursorQuery.move(i10 + 1);
                String string = cursorQuery.getString(0);
                String string2 = cursorQuery.getString(1);
                String string3 = cursorQuery.getString(2);
                AAnYcst aAnYcst = new AAnYcst(new VI3TfJlk(string, null, null, com.google.zxing.MY3jR.valueOf(string3), cursorQuery.getLong(3)), string2, cursorQuery.getString(4));
                osx7Pl0E(cursorQuery, readableDatabase);
                return aAnYcst;
            } catch (Throwable th3) {
                th2 = th3;
                osx7Pl0E(cursorQuery, readableDatabase);
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            readableDatabase = null;
        }
    }

    public void eszJ2B0a(VI3TfJlk vI3TfJlk, W7Cnq5 w7Cnq5) throws Throwable {
        SQLiteDatabase writableDatabase;
        if (!this.eszJ2B0a.getIntent().getBooleanExtra("SAVE_HISTORY", true) || w7Cnq5.aXYSYCVY() || !this.aXYSYCVY) {
            return;
        }
        if (!PreferenceManager.getDefaultSharedPreferences(this.eszJ2B0a).getBoolean("preferences_remember_duplicates", false)) {
            oZ7qYn(vI3TfJlk.osx7Pl0E());
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("text", vI3TfJlk.osx7Pl0E());
        contentValues.put("format", vI3TfJlk.aXYSYCVY().toString());
        contentValues.put("display", w7Cnq5.zDWsfFRp().toString());
        contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        try {
            writableDatabase = new MY3jR(this.eszJ2B0a).getWritableDatabase();
            try {
                writableDatabase.insert(SFMiYa.CASHBACK_SCREEN_HISTORY, "timestamp", contentValues);
                osx7Pl0E(null, writableDatabase);
            } catch (Throwable th2) {
                th = th2;
                osx7Pl0E(null, writableDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            writableDatabase = null;
        }
    }

    public void ivfTYNl() throws Throwable {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = new MY3jR(this.eszJ2B0a).getWritableDatabase();
            try {
                writableDatabase.delete(SFMiYa.CASHBACK_SCREEN_HISTORY, null, null);
                osx7Pl0E(null, writableDatabase);
            } catch (Throwable th2) {
                th = th2;
                osx7Pl0E(null, writableDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            writableDatabase = null;
        }
    }

    public final void oZ7qYn(String str) throws Throwable {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = new MY3jR(this.eszJ2B0a).getWritableDatabase();
            try {
                writableDatabase.delete(SFMiYa.CASHBACK_SCREEN_HISTORY, "text=?", new String[]{str});
                osx7Pl0E(null, writableDatabase);
            } catch (Throwable th2) {
                th = th2;
                osx7Pl0E(null, writableDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            writableDatabase = null;
        }
    }

    public void q1ORKN() throws Throwable {
        SQLiteDatabase writableDatabase;
        Cursor cursor = null;
        try {
            writableDatabase = new MY3jR(this.eszJ2B0a).getWritableDatabase();
            try {
                Cursor cursorQuery = writableDatabase.query(SFMiYa.CASHBACK_SCREEN_HISTORY, ivfTYNl, null, null, null, null, "timestamp DESC");
                try {
                    cursorQuery.move(2000);
                    while (cursorQuery.moveToNext()) {
                        writableDatabase.delete(SFMiYa.CASHBACK_SCREEN_HISTORY, "id=" + cursorQuery.getString(0), null);
                    }
                    osx7Pl0E(cursorQuery, writableDatabase);
                } catch (SQLiteException unused) {
                    cursor = cursorQuery;
                    osx7Pl0E(cursor, writableDatabase);
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    osx7Pl0E(cursor, writableDatabase);
                    throw th;
                }
            } catch (SQLiteException unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SQLiteException unused3) {
            writableDatabase = null;
        } catch (Throwable th4) {
            th = th4;
            writableDatabase = null;
        }
    }

    public boolean rjljd6i() throws Throwable {
        SQLiteDatabase readableDatabase;
        Cursor cursorQuery = null;
        try {
            readableDatabase = new MY3jR(this.eszJ2B0a).getReadableDatabase();
            try {
                cursorQuery = readableDatabase.query(SFMiYa.CASHBACK_SCREEN_HISTORY, zDWsfFRp, null, null, null, null, null);
                cursorQuery.moveToFirst();
                boolean z10 = cursorQuery.getInt(0) > 0;
                osx7Pl0E(cursorQuery, readableDatabase);
                return z10;
            } catch (Throwable th2) {
                th = th2;
                osx7Pl0E(cursorQuery, readableDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            readableDatabase = null;
        }
    }

    public List zDWsfFRp() throws Throwable {
        SQLiteDatabase readableDatabase;
        MY3jR mY3jR = new MY3jR(this.eszJ2B0a);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            readableDatabase = mY3jR.getReadableDatabase();
            try {
                cursorQuery = readableDatabase.query(SFMiYa.CASHBACK_SCREEN_HISTORY, eLbhX59K, null, null, null, null, "timestamp DESC");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    arrayList.add(new AAnYcst(new VI3TfJlk(string, null, null, com.google.zxing.MY3jR.valueOf(string3), cursorQuery.getLong(3)), string2, cursorQuery.getString(4)));
                }
                osx7Pl0E(cursorQuery, readableDatabase);
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                osx7Pl0E(cursorQuery, readableDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            readableDatabase = null;
        }
    }
}
