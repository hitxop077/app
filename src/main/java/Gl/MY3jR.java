package Gl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static Fl.MY3jR aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String eLbhX59K = "recharge_cache";
    public static final int zDWsfFRp = 1;

    public final SQLiteDatabase aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            eLbhX59K(applicationContext);
        }
        Fl.MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            return mY3jR.getWritableDatabase();
        }
        return null;
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            aXYSYCVY = new Fl.MY3jR(applicationContext, eLbhX59K, zDWsfFRp);
        }
    }

    public final SQLiteDatabase eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            eLbhX59K(applicationContext);
        }
        Fl.MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            return mY3jR.getReadableDatabase();
        }
        return null;
    }
}
