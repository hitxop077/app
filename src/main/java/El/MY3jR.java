package El;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.common.utils.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(Context context, String categoryId, String response) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("categoryid", categoryId);
            contentValues.put("response", response);
            if (eszJ2B0a.eLbhX59K(context, categoryId) != null) {
                return;
            }
            Gl.MY3jR mY3jR = Gl.MY3jR.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            SQLiteDatabase sQLiteDatabaseAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
            if (sQLiteDatabaseAXYSYCVY != null) {
                sQLiteDatabaseAXYSYCVY.insert(Fl.MY3jR.njNibPNp.eszJ2B0a(), null, contentValues);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0098 A[Catch: all -> 0x00b1, PHI: r1
  0x0098: PHI (r1v8 android.database.Cursor) = (r1v7 android.database.Cursor), (r1v10 android.database.Cursor) binds: [B:41:0x00ae, B:32:0x0096] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00b1, blocks: (B:3:0x000b, B:17:0x005a, B:19:0x0060, B:26:0x0086, B:28:0x008c, B:31:0x0092, B:33:0x0098, B:35:0x009e, B:37:0x00a4, B:38:0x00a7, B:40:0x00aa), top: B:46:0x000b }] */
    public final String eLbhX59K(Context context, String categoryId) {
        Cursor cursorRawQuery;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        try {
            String str = "Select * from " + Fl.MY3jR.njNibPNp.eszJ2B0a() + " where categoryid = " + categoryId;
            try {
                Gl.MY3jR mY3jR = Gl.MY3jR.eszJ2B0a;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                SQLiteDatabase sQLiteDatabaseEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
                cursorRawQuery = sQLiteDatabaseEszJ2B0a != null ? sQLiteDatabaseEszJ2B0a.rawQuery(str, null) : null;
                if (cursorRawQuery == null) {
                    if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
                try {
                    cursorRawQuery.moveToFirst();
                    do {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("response"));
                        if (string != null) {
                            cursorRawQuery.close();
                            if (!cursorRawQuery.isClosed()) {
                                cursorRawQuery.close();
                            }
                            return string;
                        }
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    Unit unit = Unit.INSTANCE;
                    String strAXYSYCVY = TPlO3.aXYSYCVY(context, categoryId + "_getcategory.json");
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return strAXYSYCVY;
                } catch (Exception unused) {
                    if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                cursorRawQuery = null;
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
        } catch (Throwable unused3) {
        }
    }

    public final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gl.MY3jR.eszJ2B0a.eLbhX59K(context);
    }
}
