package bcbyb2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzok;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Acgsei extends JyjRhy {
    public final T7aDR eLbhX59K;
    public boolean zDWsfFRp;

    public Acgsei(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.eLbhX59K = new T7aDR(this, zza(), "google_app_measurement_local.db");
    }

    private final boolean d3penA() {
        return zza().getDatabasePath("google_app_measurement_local.db").exists();
    }

    public static long mK94T(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", meAnPBps.jZdLmCfBv);
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j10 = cursorQuery.getLong(0);
            cursorQuery.close();
            return j10;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final SQLiteDatabase ceTXybVl() {
        if (this.zDWsfFRp) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.eLbhX59K.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.zDWsfFRp = true;
        return null;
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.JyjRhy
    public final boolean eImdmIyv() {
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e5  */
    public final List eTQUrp(int i10) throws Throwable {
        SQLiteDatabase sQLiteDatabaseCeTXybVl;
        Cursor cursorQuery;
        String str;
        String[] strArr;
        zzok zzokVarCreateFromParcel;
        zzaf zzafVarCreateFromParcel;
        q1ORKN();
        Cursor cursor = null;
        if (this.zDWsfFRp) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (d3penA()) {
            int i11 = 5;
            for (int i12 = 0; i12 < 5; i12++) {
                try {
                    sQLiteDatabaseCeTXybVl = ceTXybVl();
                    if (sQLiteDatabaseCeTXybVl == null) {
                        this.zDWsfFRp = true;
                        if (sQLiteDatabaseCeTXybVl != null) {
                            sQLiteDatabaseCeTXybVl.close();
                        }
                        return null;
                    }
                    try {
                        sQLiteDatabaseCeTXybVl.beginTransaction();
                        long jMK94T = mK94T(sQLiteDatabaseCeTXybVl);
                        long j10 = -1;
                        if (jMK94T != -1) {
                            strArr = new String[]{String.valueOf(jMK94T)};
                            str = "rowid<?";
                        } else {
                            str = null;
                            strArr = null;
                        }
                        cursorQuery = sQLiteDatabaseCeTXybVl.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                        while (cursorQuery.moveToNext()) {
                            try {
                                j10 = cursorQuery.getLong(0);
                                int i13 = cursorQuery.getInt(1);
                                byte[] blob = cursorQuery.getBlob(2);
                                if (i13 == 0) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzbh zzbhVarCreateFromParcel = zzbh.CREATOR.createFromParcel(parcelObtain);
                                            parcelObtain.recycle();
                                            if (zzbhVarCreateFromParcel != null) {
                                                arrayList.add(zzbhVarCreateFromParcel);
                                            }
                                        } catch (yp21t1.MY3jR.C2365MY3jR unused) {
                                            dUI84().gA0EO().eszJ2B0a("Failed to load event from local database");
                                            parcelObtain.recycle();
                                        }
                                    } catch (Throwable th2) {
                                        parcelObtain.recycle();
                                        throw th2;
                                    }
                                } else if (i13 == 1) {
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                            parcelObtain2.setDataPosition(0);
                                            zzokVarCreateFromParcel = zzok.CREATOR.createFromParcel(parcelObtain2);
                                            parcelObtain2.recycle();
                                        } catch (Throwable th3) {
                                            parcelObtain2.recycle();
                                            throw th3;
                                        }
                                    } catch (yp21t1.MY3jR.C2365MY3jR unused2) {
                                        dUI84().gA0EO().eszJ2B0a("Failed to load user property from local database");
                                        parcelObtain2.recycle();
                                        zzokVarCreateFromParcel = null;
                                    }
                                    if (zzokVarCreateFromParcel != null) {
                                        arrayList.add(zzokVarCreateFromParcel);
                                    }
                                } else if (i13 == 2) {
                                    Parcel parcelObtain3 = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain3.unmarshall(blob, 0, blob.length);
                                            parcelObtain3.setDataPosition(0);
                                            zzafVarCreateFromParcel = zzaf.CREATOR.createFromParcel(parcelObtain3);
                                            parcelObtain3.recycle();
                                        } catch (yp21t1.MY3jR.C2365MY3jR unused3) {
                                            dUI84().gA0EO().eszJ2B0a("Failed to load conditional user property from local database");
                                            parcelObtain3.recycle();
                                            zzafVarCreateFromParcel = null;
                                        }
                                        if (zzafVarCreateFromParcel != null) {
                                            arrayList.add(zzafVarCreateFromParcel);
                                        }
                                    } catch (Throwable th4) {
                                        parcelObtain3.recycle();
                                        throw th4;
                                    }
                                } else if (i13 == 3) {
                                    dUI84().d3penA().eszJ2B0a("Skipping app launch break");
                                } else {
                                    dUI84().gA0EO().eszJ2B0a("Unknown record type in local database");
                                }
                            } catch (SQLiteDatabaseLockedException unused4) {
                                SystemClock.sleep(i11);
                                i11 += 20;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseCeTXybVl != null) {
                                    sQLiteDatabaseCeTXybVl.close();
                                }
                            } catch (SQLiteFullException e10) {
                                e = e10;
                                dUI84().gA0EO().aXYSYCVY("Error reading entries from local database", e);
                                this.zDWsfFRp = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseCeTXybVl != null) {
                                    sQLiteDatabaseCeTXybVl.close();
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                if (sQLiteDatabaseCeTXybVl != null) {
                                    try {
                                        if (sQLiteDatabaseCeTXybVl.inTransaction()) {
                                            sQLiteDatabaseCeTXybVl.endTransaction();
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseCeTXybVl != null) {
                                            sQLiteDatabaseCeTXybVl.close();
                                        }
                                        throw th;
                                    }
                                }
                                dUI84().gA0EO().aXYSYCVY("Error reading entries from local database", e);
                                this.zDWsfFRp = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseCeTXybVl != null) {
                                    sQLiteDatabaseCeTXybVl.close();
                                }
                            }
                        }
                        if (sQLiteDatabaseCeTXybVl.delete("messages", "rowid <= ?", new String[]{Long.toString(j10)}) < arrayList.size()) {
                            dUI84().gA0EO().eszJ2B0a("Fewer entries removed from local database than expected");
                        }
                        sQLiteDatabaseCeTXybVl.setTransactionSuccessful();
                        sQLiteDatabaseCeTXybVl.endTransaction();
                        cursorQuery.close();
                        sQLiteDatabaseCeTXybVl.close();
                    } catch (SQLiteDatabaseLockedException unused5) {
                        cursorQuery = null;
                    } catch (SQLiteFullException e12) {
                        e = e12;
                        cursorQuery = null;
                    } catch (SQLiteException e13) {
                        e = e13;
                        cursorQuery = null;
                    } catch (Throwable th6) {
                        th = th6;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseCeTXybVl != null) {
                            sQLiteDatabaseCeTXybVl.close();
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused6) {
                    sQLiteDatabaseCeTXybVl = null;
                    cursorQuery = null;
                } catch (SQLiteFullException e14) {
                    e = e14;
                    sQLiteDatabaseCeTXybVl = null;
                    cursorQuery = null;
                } catch (SQLiteException e15) {
                    e = e15;
                    sQLiteDatabaseCeTXybVl = null;
                    cursorQuery = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteDatabaseCeTXybVl = null;
                }
            }
            dUI84().d3penA().eszJ2B0a("Failed to read events from database in reasonable time");
            return null;
        }
        return arrayList;
    }

    public final boolean egsKh() {
        q1ORKN();
        if (this.zDWsfFRp || !d3penA()) {
            return false;
        }
        int i10 = 5;
        for (int i11 = 0; i11 < 5; i11++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseCeTXybVl = ceTXybVl();
                    if (sQLiteDatabaseCeTXybVl == null) {
                        this.zDWsfFRp = true;
                        if (sQLiteDatabaseCeTXybVl != null) {
                            sQLiteDatabaseCeTXybVl.close();
                        }
                        return false;
                    }
                    sQLiteDatabaseCeTXybVl.beginTransaction();
                    sQLiteDatabaseCeTXybVl.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseCeTXybVl.setTransactionSuccessful();
                    sQLiteDatabaseCeTXybVl.endTransaction();
                    sQLiteDatabaseCeTXybVl.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i10);
                    i10 += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteException e10) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th2) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th2;
                        }
                    }
                    dUI84().gA0EO().aXYSYCVY("Error deleting app launch break from local database", e10);
                    this.zDWsfFRp = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteFullException e11) {
                dUI84().gA0EO().aXYSYCVY("Error deleting app launch break from local database", e11);
                this.zDWsfFRp = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        dUI84().d3penA().eszJ2B0a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    public final void fk0tr() {
        int iDelete;
        q1ORKN();
        try {
            SQLiteDatabase sQLiteDatabaseCeTXybVl = ceTXybVl();
            if (sQLiteDatabaseCeTXybVl == null || (iDelete = sQLiteDatabaseCeTXybVl.delete("messages", null, null)) <= 0) {
                return;
            }
            dUI84().ceTXybVl().aXYSYCVY("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e10) {
            dUI84().gA0EO().aXYSYCVY("Error resetting local analytics data. error", e10);
        }
    }

    public final boolean gA0EO(zzok zzokVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzokVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return nyeBEo(1, bArrMarshall);
        }
        dUI84().z3luKc().eszJ2B0a("User property too long for local database. Sending directly to service");
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final boolean jdF33N(zzbh zzbhVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzbhVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return nyeBEo(0, bArrMarshall);
        }
        dUI84().z3luKc().eszJ2B0a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0167  */
    /* JADX WARN: Code duplicated, block: B:102:0x016c  */
    /* JADX WARN: Code duplicated, block: B:109:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[Catch: all -> 0x0060, SQLiteException -> 0x0064, SQLiteDatabaseLockedException -> 0x0068, SQLiteFullException -> 0x00cc, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:25:0x0055, B:27:0x005b, B:40:0x007d, B:42:0x00a1, B:44:0x00ab, B:46:0x00b3, B:58:0x00d4), top: B:107:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108 A[Catch: all -> 0x010c, TryCatch #11 {all -> 0x010c, blocks: (B:73:0x0102, B:75:0x0108, B:78:0x0110), top: B:113:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0123  */
    /* JADX WARN: Code duplicated, block: B:82:0x0128  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0156  */
    /* JADX WARN: Code duplicated, block: B:97:0x015b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v32 */
    /* JADX WARN: Type inference failed for: r16v33 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public final boolean nyeBEo(int i10, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseCeTXybVl;
        ?? r16;
        boolean z10;
        ?? RawQuery;
        ?? r17;
        ?? r10;
        ?? r18;
        ?? r11;
        ?? r19;
        ?? r110;
        long j10;
        long j11;
        long jDelete;
        q1ORKN();
        ?? r12 = 0;
        if (this.zDWsfFRp) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i10));
        contentValues.put("entry", bArr);
        int i11 = 0;
        int i12 = 5;
        for (int i13 = 5; i11 < i13; i13 = 5) {
            ?? r13 = 0;
             = 0;
             = 0;
            r13 = 0;
             = 0;
            ?? r14 = 0;
            ?? r15 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseCeTXybVl = ceTXybVl();
                if (sQLiteDatabaseCeTXybVl != null) {
                    try {
                        try {
                            sQLiteDatabaseCeTXybVl.beginTransaction();
                            RawQuery = sQLiteDatabaseCeTXybVl.rawQuery("select count(1) from messages", null);
                            if (RawQuery == 0) {
                                j10 = 0;
                                if (j10 >= 100000) {
                                    dUI84().gA0EO().eszJ2B0a("Data loss, local db full");
                                    j11 = 100001 - j10;
                                    jDelete = sQLiteDatabaseCeTXybVl.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                    if (jDelete != j11) {
                                        r19 = r12;
                                        z10 = true;
                                        dUI84().gA0EO().zDWsfFRp("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                        r19 = r19;
                                    } else {
                                        r19 = r12;
                                        z10 = true;
                                    }
                                } else {
                                    r19 = r12;
                                    z10 = true;
                                }
                                sQLiteDatabaseCeTXybVl.insertOrThrow("messages", null, contentValues);
                                sQLiteDatabaseCeTXybVl.setTransactionSuccessful();
                                sQLiteDatabaseCeTXybVl.endTransaction();
                                if (RawQuery != 0) {
                                    RawQuery.close();
                                }
                                sQLiteDatabaseCeTXybVl.close();
                                return z10;
                            }
                            try {
                                try {
                                    try {
                                        if (RawQuery.moveToFirst()) {
                                            j10 = RawQuery.getLong(r12);
                                        } else {
                                            j10 = 0;
                                        }
                                        if (j10 >= 100000) {
                                            try {
                                                dUI84().gA0EO().eszJ2B0a("Data loss, local db full");
                                                j11 = 100001 - j10;
                                                jDelete = sQLiteDatabaseCeTXybVl.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                                if (jDelete != j11) {
                                                    r19 = r12;
                                                    try {
                                                        try {
                                                            z10 = true;
                                                            try {
                                                                dUI84().gA0EO().zDWsfFRp("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                                                r19 = r19;
                                                            } catch (SQLiteFullException e10) {
                                                                e = e10;
                                                                r110 = r19;
                                                                r15 = RawQuery;
                                                                r16 = r110;
                                                                dUI84().gA0EO().aXYSYCVY("Error writing entry; local database full", e);
                                                                this.zDWsfFRp = true;
                                                                if (r15 != 0) {
                                                                    r15.close();
                                                                }
                                                                if (sQLiteDatabaseCeTXybVl != null) {
                                                                    sQLiteDatabaseCeTXybVl.close();
                                                                }
                                                                i11++;
                                                                r12 = r16;
                                                            } catch (SQLiteException e11) {
                                                                e = e11;
                                                                r11 = RawQuery;
                                                                r18 = r19;
                                                                sQLiteDatabase = sQLiteDatabaseCeTXybVl;
                                                                RawQuery = r11;
                                                                r16 = r18;
                                                                if (sQLiteDatabase != null) {
                                                                    if (sQLiteDatabase.inTransaction()) {
                                                                        sQLiteDatabase.endTransaction();
                                                                    }
                                                                }
                                                                dUI84().gA0EO().aXYSYCVY("Error writing entry to local database", e);
                                                                this.zDWsfFRp = z10;
                                                                if (RawQuery != 0) {
                                                                    RawQuery.close();
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    sQLiteDatabase.close();
                                                                }
                                                                i11++;
                                                                r12 = r16;
                                                            }
                                                        } catch (SQLiteFullException e12) {
                                                            e = e12;
                                                            r110 = r19;
                                                            r15 = RawQuery;
                                                            r16 = r110;
                                                            dUI84().gA0EO().aXYSYCVY("Error writing entry; local database full", e);
                                                            this.zDWsfFRp = true;
                                                            if (r15 != 0) {
                                                                r15.close();
                                                            }
                                                            if (sQLiteDatabaseCeTXybVl != null) {
                                                                sQLiteDatabaseCeTXybVl.close();
                                                            }
                                                            i11++;
                                                            r12 = r16;
                                                        } catch (SQLiteException e13) {
                                                            e = e13;
                                                            r10 = RawQuery;
                                                            r17 = r19;
                                                            z10 = true;
                                                            r11 = r10;
                                                            r18 = r17;
                                                            sQLiteDatabase = sQLiteDatabaseCeTXybVl;
                                                            RawQuery = r11;
                                                            r16 = r18;
                                                            if (sQLiteDatabase != null) {
                                                                if (sQLiteDatabase.inTransaction()) {
                                                                    sQLiteDatabase.endTransaction();
                                                                }
                                                            }
                                                            dUI84().gA0EO().aXYSYCVY("Error writing entry to local database", e);
                                                            this.zDWsfFRp = z10;
                                                            if (RawQuery != 0) {
                                                                RawQuery.close();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            i11++;
                                                            r12 = r16;
                                                        }
                                                    } catch (SQLiteDatabaseLockedException unused) {
                                                        r14 = RawQuery;
                                                        r16 = r19;
                                                        SystemClock.sleep(i12);
                                                        i12 += 20;
                                                        if (r14 != 0) {
                                                            r14.close();
                                                        }
                                                        if (sQLiteDatabaseCeTXybVl != null) {
                                                            sQLiteDatabaseCeTXybVl.close();
                                                        }
                                                        i11++;
                                                        r12 = r16;
                                                    }
                                                } else {
                                                    r19 = r12;
                                                    z10 = true;
                                                }
                                            } catch (SQLiteFullException e14) {
                                                e = e14;
                                                r19 = r12;
                                            }
                                        } else {
                                            r19 = r12;
                                            z10 = true;
                                        }
                                        sQLiteDatabaseCeTXybVl.insertOrThrow("messages", null, contentValues);
                                        sQLiteDatabaseCeTXybVl.setTransactionSuccessful();
                                        sQLiteDatabaseCeTXybVl.endTransaction();
                                        if (RawQuery != 0) {
                                            RawQuery.close();
                                        }
                                        sQLiteDatabaseCeTXybVl.close();
                                        return z10;
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        r19 = r12;
                                        r14 = RawQuery;
                                        r16 = r19;
                                        SystemClock.sleep(i12);
                                        i12 += 20;
                                        if (r14 != 0) {
                                            r14.close();
                                        }
                                        if (sQLiteDatabaseCeTXybVl != null) {
                                            sQLiteDatabaseCeTXybVl.close();
                                        }
                                        i11++;
                                        r12 = r16;
                                    } catch (SQLiteException e15) {
                                        e = e15;
                                        r17 = r12;
                                        r10 = RawQuery;
                                        z10 = true;
                                        r11 = r10;
                                        r18 = r17;
                                        sQLiteDatabase = sQLiteDatabaseCeTXybVl;
                                        RawQuery = r11;
                                        r16 = r18;
                                        if (sQLiteDatabase != null) {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                        dUI84().gA0EO().aXYSYCVY("Error writing entry to local database", e);
                                        this.zDWsfFRp = z10;
                                        if (RawQuery != 0) {
                                            RawQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i11++;
                                        r12 = r16;
                                    }
                                } catch (SQLiteFullException e16) {
                                    e = e16;
                                    r110 = r12;
                                    r15 = RawQuery;
                                    r16 = r110;
                                    dUI84().gA0EO().aXYSYCVY("Error writing entry; local database full", e);
                                    this.zDWsfFRp = true;
                                    if (r15 != 0) {
                                        r15.close();
                                    }
                                    if (sQLiteDatabaseCeTXybVl != null) {
                                        sQLiteDatabaseCeTXybVl.close();
                                    }
                                    i11++;
                                    r12 = r16;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r13 = RawQuery;
                                if (r13 != 0) {
                                    r13.close();
                                }
                                if (sQLiteDatabaseCeTXybVl != null) {
                                    sQLiteDatabaseCeTXybVl.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteFullException e17) {
                            e = e17;
                            r16 = r12;
                        } catch (SQLiteException e18) {
                            e = e18;
                            r18 = r12;
                            z10 = true;
                            r11 = 0;
                        }
                    } catch (SQLiteDatabaseLockedException unused3) {
                        r16 = r12;
                    }
                    if (r13 != 0) {
                        r13.close();
                    }
                    if (sQLiteDatabaseCeTXybVl != null) {
                        sQLiteDatabaseCeTXybVl.close();
                    }
                    throw th;
                }
                try {
                    try {
                        this.zDWsfFRp = true;
                        if (sQLiteDatabaseCeTXybVl != null) {
                            sQLiteDatabaseCeTXybVl.close();
                        }
                        return r12;
                    } catch (SQLiteFullException e19) {
                        e = e19;
                        r16 = r12;
                        dUI84().gA0EO().aXYSYCVY("Error writing entry; local database full", e);
                        this.zDWsfFRp = true;
                        if (r15 != 0) {
                            r15.close();
                        }
                        if (sQLiteDatabaseCeTXybVl != null) {
                            sQLiteDatabaseCeTXybVl.close();
                        }
                        i11++;
                        r12 = r16;
                    } catch (SQLiteException e20) {
                        e = e20;
                        r17 = r12;
                        r10 = 0;
                        z10 = true;
                        r11 = r10;
                        r18 = r17;
                        sQLiteDatabase = sQLiteDatabaseCeTXybVl;
                        RawQuery = r11;
                        r16 = r18;
                        if (sQLiteDatabase != null) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteDatabaseCeTXybVl = sQLiteDatabase;
                                r13 = RawQuery;
                                if (r13 != 0) {
                                    r13.close();
                                }
                                if (sQLiteDatabaseCeTXybVl != null) {
                                    sQLiteDatabaseCeTXybVl.close();
                                }
                                throw th;
                            }
                        }
                        dUI84().gA0EO().aXYSYCVY("Error writing entry to local database", e);
                        this.zDWsfFRp = z10;
                        if (RawQuery != 0) {
                            RawQuery.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        i11++;
                        r12 = r16;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                r16 = r12;
            } catch (SQLiteDatabaseLockedException unused4) {
                r16 = r12;
                sQLiteDatabaseCeTXybVl = null;
            } catch (SQLiteFullException e21) {
                e = e21;
                r16 = r12;
                sQLiteDatabaseCeTXybVl = null;
            } catch (SQLiteException e22) {
                e = e22;
                r16 = r12;
                z10 = true;
                RawQuery = 0;
            } catch (Throwable th5) {
                th = th5;
                sQLiteDatabaseCeTXybVl = null;
            }
            SystemClock.sleep(i12);
            i12 += 20;
            if (r14 != 0) {
                r14.close();
            }
            if (sQLiteDatabaseCeTXybVl != null) {
                sQLiteDatabaseCeTXybVl.close();
            }
            i11++;
            r12 = r16;
        }
        ?? r111 = r12;
        dUI84().ceTXybVl().eszJ2B0a("Failed to write entry to local database");
        return r111;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ LQxb1W8 rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ IeaDhWyT rtsRj() {
        return super.rtsRj();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    public final boolean wtGiK9b(zzaf zzafVar) {
        oZ7qYn();
        byte[] bArrYRhi0ouT = UmEcNy.yRhi0ouT(zzafVar);
        if (bArrYRhi0ouT.length <= 131072) {
            return nyeBEo(2, bArrYRhi0ouT);
        }
        dUI84().z3luKc().eszJ2B0a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    public final boolean z3luKc() {
        return nyeBEo(3, new byte[0]);
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
