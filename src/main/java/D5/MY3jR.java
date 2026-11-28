package D5;

import android.content.Context;
import android.os.SystemClock;
import com.paytm.sprint.sdk.SprintConfig;
import easypay.manager.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static String aXYSYCVY = null;
    public static long eLbhX59K = 0;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static volatile String ivfTYNl = "NA";
    public static volatile String zDWsfFRp = "NA";

    public static /* synthetic */ String aXYSYCVY(Context context, String str, byte[] bArr, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bArr = null;
        }
        return eszJ2B0a(context, str, bArr);
    }

    public static final String eLbhX59K() {
        return zDWsfFRp;
    }

    public static final synchronized String eszJ2B0a(Context context, String pbid, byte[] bArr) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pbid, "pbid");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bArr == null && (str = aXYSYCVY) != null && jElapsedRealtime - eLbhX59K < SprintConfig.DEFAULT_CACHE_TIMEOUT) {
            return str;
        }
        String str2 = null;
        try {
            String str3 = (String) C5.MY3jR.eszJ2B0a.eszJ2B0a(context, pbid).getFirst();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            String strAXYSYCVY = rfq3aa8.aXYSYCVY(context, str3, bArr);
            if (bArr == null) {
                aXYSYCVY = strAXYSYCVY;
                eLbhX59K = jElapsedRealtime;
            }
            MY3jR mY3jR = eszJ2B0a;
            String str4 = "NA:" + rfq3aa8.eLbhX59K();
            mY3jR.getClass();
            String strTake = StringsKt.take(str4, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
            if (bArr == null) {
                zDWsfFRp = strTake;
            } else {
                ivfTYNl = strTake;
            }
            str2 = strAXYSYCVY;
        } catch (LNd998w e10) {
            MY3jR mY3jR2 = eszJ2B0a;
            String strZzzipaaa = e10.zzzipaaa();
            mY3jR2.getClass();
            String strTake2 = StringsKt.take(strZzzipaaa, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
            if (bArr == null) {
                zDWsfFRp = strTake2;
            } else {
                ivfTYNl = strTake2;
            }
            e10.zzzipaaa();
        } catch (Throwable th2) {
            MY3jR mY3jR3 = eszJ2B0a;
            String str5 = "fingerprint:" + th2.getClass().getSimpleName();
            mY3jR3.getClass();
            String strTake3 = StringsKt.take(str5, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
            if (bArr == null) {
                zDWsfFRp = strTake3;
            } else {
                ivfTYNl = strTake3;
            }
            th2.getMessage();
        }
        return str2;
    }
}
