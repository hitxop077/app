package Q6;

import a4dh7ol.Lx1jI;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public static volatile K0.RFQ3AA8 aXYSYCVY;
    public static boolean eLbhX59K;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static int ivfTYNl;
    public static volatile boolean osx7Pl0E;
    public static volatile I0.MY3jR zDWsfFRp;

    public static final boolean dUI84() {
        if (osx7Pl0E) {
            return true;
        }
        ivfTYNl++;
        try {
            LNd998w lNd998w = eszJ2B0a;
            Task taskBzHsCEa = lNd998w.osx7Pl0E().bzHsCEa(lNd998w.zDWsfFRp());
            Intrinsics.checkNotNullExpressionValue(taskBzHsCEa, "process(...)");
            Lx1jI.aXYSYCVY(taskBzHsCEa, 1000L, TimeUnit.MILLISECONDS);
            osx7Pl0E = true;
            return true;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message != null && StringsKt.contains((CharSequence) message, (CharSequence) "timeout", true)) {
                return false;
            }
            e10.getMessage();
            K0.RFQ3AA8 rfq3aa8 = aXYSYCVY;
            if (rfq3aa8 != null) {
                rfq3aa8.close();
            }
            aXYSYCVY = null;
            return false;
        }
    }

    public static final boolean oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = eszJ2B0a;
        if (lNd998w.rjljd6i(context)) {
            osx7Pl0E = true;
            return true;
        }
        if (osx7Pl0E) {
            return true;
        }
        ivfTYNl++;
        try {
            Task taskBzHsCEa = lNd998w.osx7Pl0E().bzHsCEa(lNd998w.zDWsfFRp());
            Intrinsics.checkNotNullExpressionValue(taskBzHsCEa, "process(...)");
            Lx1jI.aXYSYCVY(taskBzHsCEa, 1000L, TimeUnit.MILLISECONDS);
            osx7Pl0E = true;
            lNd998w.qLLw0g(context, true);
            return true;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null || !StringsKt.contains((CharSequence) message, (CharSequence) "timeout", true)) {
                e10.getMessage();
                K0.RFQ3AA8 rfq3aa8 = aXYSYCVY;
                if (rfq3aa8 != null) {
                    rfq3aa8.close();
                }
                aXYSYCVY = null;
                eszJ2B0a.qLLw0g(context, false);
            }
            return false;
        }
    }

    public static final void zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = eszJ2B0a;
        synchronized (lNd998w) {
            osx7Pl0E = false;
            lNd998w.ivfTYNl(context).edit().remove("ocr_model_downloaded").remove("model_verified_time").apply();
        }
    }

    public final I0.MY3jR aXYSYCVY() {
        I0.MY3jR mY3jREszJ2B0a = I0.MY3jR.eszJ2B0a(Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888), 0);
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "fromBitmap(...)");
        return mY3jREszJ2B0a;
    }

    public final K0.RFQ3AA8 eLbhX59K() {
        eszJ2B0a();
        K0.RFQ3AA8 rfq3aa8EszJ2B0a = K0.AAnYcst.eszJ2B0a(M0.MY3jR.zDWsfFRp);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "getClient(...)");
        return rfq3aa8EszJ2B0a;
    }

    public final void eszJ2B0a() {
        if (eLbhX59K) {
            return;
        }
        eLbhX59K = true;
    }

    public final SharedPreferences ivfTYNl(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mlkit_model_status", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final K0.RFQ3AA8 osx7Pl0E() {
        K0.RFQ3AA8 rfq3aa8ELbhX59K;
        K0.RFQ3AA8 rfq3aa8 = aXYSYCVY;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        synchronized (this) {
            rfq3aa8ELbhX59K = aXYSYCVY;
            if (rfq3aa8ELbhX59K == null) {
                rfq3aa8ELbhX59K = eszJ2B0a.eLbhX59K();
                aXYSYCVY = rfq3aa8ELbhX59K;
            }
        }
        return rfq3aa8ELbhX59K;
    }

    public final void qLLw0g(Context context, boolean z10) {
        ivfTYNl(context).edit().putBoolean("ocr_model_downloaded", z10).putLong("model_verified_time", System.currentTimeMillis()).apply();
    }

    public final boolean rjljd6i(Context context) {
        SharedPreferences sharedPreferencesIvfTYNl = ivfTYNl(context);
        return sharedPreferencesIvfTYNl.getBoolean("ocr_model_downloaded", false) && (System.currentTimeMillis() - sharedPreferencesIvfTYNl.getLong("model_verified_time", 0L)) / ((long) 3600000) < 24;
    }

    public final I0.MY3jR zDWsfFRp() {
        I0.MY3jR mY3jRAXYSYCVY;
        I0.MY3jR mY3jR = zDWsfFRp;
        if (mY3jR != null) {
            return mY3jR;
        }
        synchronized (this) {
            mY3jRAXYSYCVY = zDWsfFRp;
            if (mY3jRAXYSYCVY == null) {
                mY3jRAXYSYCVY = eszJ2B0a.aXYSYCVY();
                zDWsfFRp = mY3jRAXYSYCVY;
            }
        }
        return mY3jRAXYSYCVY;
    }
}
