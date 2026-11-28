package p688wj;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.MY3jR;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class O5Z56VT6 {
    public static final ExecutorService aXYSYCVY;
    public static final int eLbhX59K;
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        aXYSYCVY = executorServiceNewCachedThreadPool;
        eLbhX59K = 8;
    }

    public static /* synthetic */ void dUI84(O5Z56VT6 o5z56vt6, Context context, HicDZW hicDZW, GU39Hcg gU39Hcg, String str, N1vNRFSd n1vNRFSd, XbU7b xbU7b, W7Cnq5 w7Cnq5, Long l10, Long l11, Long l12, String str2, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            xbU7b = null;
        }
        if ((i10 & 64) != 0) {
            w7Cnq5 = null;
        }
        if ((i10 & 128) != 0) {
            l10 = null;
        }
        if ((i10 & 256) != 0) {
            l11 = null;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            l12 = null;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str2 = null;
        }
        o5z56vt6.osx7Pl0E(context, hicDZW, gU39Hcg, str, n1vNRFSd, xbU7b, w7Cnq5, l10, l11, l12, str2);
    }

    public static final void ivfTYNl(HicDZW hicDZW, GU39Hcg gU39Hcg, String str, N1vNRFSd n1vNRFSd, XbU7b xbU7b, W7Cnq5 w7Cnq5, Context context) {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        if (mY3jR.eLbhX59K().fk0tr()) {
            mY3jR.eLbhX59K().uTIfLNK0(context, new UPIHawkEyeDataModel(hicDZW, gU39Hcg, str, n1vNRFSd, xbU7b == null ? new LNd998w(null, null) : xbU7b, w7Cnq5 == null ? new JQAVH("") : w7Cnq5, null, UpiUtilsKT.mTWLV(System.currentTimeMillis()), null, null, null, null, 3904, null));
        }
    }

    public static final void oZ7qYn(HicDZW hicDZW, GU39Hcg gU39Hcg, String str, N1vNRFSd n1vNRFSd, XbU7b xbU7b, W7Cnq5 w7Cnq5, Long l10, Long l11, Long l12, String str2, Context context) {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        if (mY3jR.eLbhX59K().fk0tr()) {
            mY3jR.eLbhX59K().mTWLV(context, new UPIHawkEyeDataModel(hicDZW, gU39Hcg, str, n1vNRFSd, xbU7b == null ? new LNd998w(null, null) : xbU7b, w7Cnq5 == null ? new JQAVH("") : w7Cnq5, null, UpiUtilsKT.mTWLV(System.currentTimeMillis()), l10, l11, l12, str2, 64, null));
        }
    }

    public static /* synthetic */ void zDWsfFRp(O5Z56VT6 o5z56vt6, Context context, HicDZW hicDZW, GU39Hcg gU39Hcg, String str, N1vNRFSd n1vNRFSd, XbU7b xbU7b, W7Cnq5 w7Cnq5, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            xbU7b = null;
        }
        if ((i10 & 64) != 0) {
            w7Cnq5 = null;
        }
        o5z56vt6.eLbhX59K(context, hicDZW, gU39Hcg, str, n1vNRFSd, xbU7b, w7Cnq5);
    }

    public final void eLbhX59K(final Context context, final HicDZW eventType, final GU39Hcg eventName, final String screenName, final N1vNRFSd eventAction, final XbU7b xbU7b, final W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        aXYSYCVY.execute(new Runnable() { // from class: wj.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                O5Z56VT6.ivfTYNl(eventType, eventName, screenName, eventAction, xbU7b, w7Cnq5, context);
            }
        });
    }

    public final void osx7Pl0E(final Context context, final HicDZW eventType, final GU39Hcg eventName, final String screenName, final N1vNRFSd eventAction, final XbU7b xbU7b, final W7Cnq5 w7Cnq5, final Long l10, final Long l11, final Long l12, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        aXYSYCVY.execute(new Runnable() { // from class: wj.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                O5Z56VT6.oZ7qYn(eventType, eventName, screenName, eventAction, xbU7b, w7Cnq5, l10, l11, l12, str, context);
            }
        });
    }
}
