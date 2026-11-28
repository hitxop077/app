package Bq;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst implements Bq.MY3jR {
    public static SQLiteDatabase oZ7qYn;
    public static final String uYRSwDm;
    public static final String yxejkub;
    public final Aq.AAnYcst aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public int osx7Pl0E;
    public final String zDWsfFRp;
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final String rjljd6i = "tableEvent";
    public static final String zPJpxWz = "id";
    public static final String qLLw0g = "data";
    public static final String q1ORKN = "event_id";
    public static final String uTIfLNK0 = "CREATE TABLE tableEvent(id INTEGER PRIMARY KEY AUTOINCREMENT,data TEXT,event_id INTEGER NOT NULL UNIQUE)";

    /* JADX INFO: renamed from: Bq.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0014AAnYcst extends SQLiteOpenHelper {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0014AAnYcst(Context context, String name, int i10) {
            super(context, name, (SQLiteDatabase.CursorFactory) null, i10);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.execSQL(AAnYcst.dUI84.aXYSYCVY());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.execSQL("DROP TABLE IF EXISTS " + AAnYcst.rjljd6i);
            onCreate(db2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return AAnYcst.uTIfLNK0;
        }

        public final SQLiteDatabase eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (AAnYcst.oZ7qYn == null) {
                AAnYcst.oZ7qYn = new C0014AAnYcst(context, "batch", 1).getWritableDatabase();
            }
            SQLiteDatabase sQLiteDatabase = AAnYcst.oZ7qYn;
            Intrinsics.checkNotNull(sQLiteDatabase);
            return sQLiteDatabase;
        }

        public MY3jR() {
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT COUNT(*) FROM ");
        sb2.append("tableEvent");
        uYRSwDm = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("event_id");
        sb3.append(" IN (?) ");
        yxejkub = sb3.toString();
    }

    public AAnYcst(Context context, Aq.AAnYcst serializationStrategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        this.eszJ2B0a = context;
        this.aXYSYCVY = serializationStrategy;
        this.eLbhX59K = "tableEvent";
        this.zDWsfFRp = "id";
        this.ivfTYNl = "data";
    }

    @Override // Bq.MY3jR
    public int aXYSYCVY() {
        int i10 = this.osx7Pl0E;
        if (i10 > 0) {
            return i10;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = dUI84.eszJ2B0a(this.eszJ2B0a).rawQuery(uYRSwDm, null);
                cursorRawQuery.moveToFirst();
                int i11 = cursorRawQuery.getInt(0);
                this.osx7Pl0E = i11;
                cursorRawQuery.close();
                return i11;
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursorRawQuery == null) {
                    return -1;
                }
                cursorRawQuery.close();
                return -1;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    @Override // Bq.MY3jR
    public boolean eLbhX59K(ArrayList eventIdList) {
        Intrinsics.checkNotNullParameter(eventIdList, "eventIdList");
        String strJoin = TextUtils.join(",", eventIdList);
        Intrinsics.checkNotNullExpressionValue(strJoin, "join(\",\", eventIdList)");
        SQLiteDatabase sQLiteDatabaseEszJ2B0a = dUI84.eszJ2B0a(this.eszJ2B0a);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("DELETE FROM " + this.eLbhX59K + " WHERE " + q1ORKN + " IN (%s);", Arrays.copyOf(new Object[]{strJoin}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        sQLiteDatabaseEszJ2B0a.execSQL(str);
        this.osx7Pl0E = this.osx7Pl0E - eventIdList.size();
        return true;
    }

    @Override // Bq.MY3jR
    public ArrayList eszJ2B0a() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = dUI84.eszJ2B0a(this.eszJ2B0a).query(this.eLbhX59K, new String[]{this.ivfTYNl}, null, null, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        Aq.AAnYcst aAnYcst = this.aXYSYCVY;
                        String string = cursorQuery.getString(0);
                        Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(0)");
                        arrayList.add(aAnYcst.eLbhX59K(string));
                    } while (cursorQuery.moveToNext());
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    @Override // Bq.MY3jR
    public long zDWsfFRp(p782zq.AAnYcst entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        try {
            SQLiteDatabase sQLiteDatabaseEszJ2B0a = dUI84.eszJ2B0a(this.eszJ2B0a);
            ContentValues contentValues = new ContentValues();
            contentValues.put(q1ORKN, Long.valueOf(entity.dUI84()));
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("eventId = " + entity.dUI84());
            contentValues.put(this.ivfTYNl, this.aXYSYCVY.aXYSYCVY(entity).toString());
            sQLiteDatabaseEszJ2B0a.insertOrThrow(this.eLbhX59K, null, contentValues);
            this.osx7Pl0E = this.osx7Pl0E + 1;
            return 1L;
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1L;
        }
    }
}
