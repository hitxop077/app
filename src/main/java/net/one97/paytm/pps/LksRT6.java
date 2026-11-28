package net.one97.paytm.pps;

import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LksRT6 {
    public static boolean eLbhX59K;
    public static final LksRT6 eszJ2B0a = new LksRT6();
    public static final Object aXYSYCVY = new Object();
    public static final List zDWsfFRp = new ArrayList();
    public static final int ivfTYNl = 8;

    public static final void aXYSYCVY() {
        List list;
        synchronized (aXYSYCVY) {
            eLbhX59K = true;
            List list2 = zDWsfFRp;
            list = CollectionsKt.toList(list2);
            list2.clear();
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((Function0) it2.next()).invoke();
        }
    }

    public static /* synthetic */ void dUI84(LksRT6 lksRT6, String str, String str2, String str3, String str4, long j10, Integer num, int i10, Object obj) {
        lksRT6.osx7Pl0E(str, str2, str3, str4, j10, (i10 & 32) != 0 ? null : num);
    }

    public static final Unit oZ7qYn(String str, String str2, String str3, String str4, Integer num, long j10) {
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY(str, str2, str3, str4, num != null ? num.intValue() : eszJ2B0a.rJCQt16(j10), j10);
        return Unit.INSTANCE;
    }

    public final String eLbhX59K() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsAppInForegroundState() ? "fg" : "bg";
    }

    public final void ivfTYNl(String status, String statusCode, String source, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(source, "source");
        dUI84(this, "clearAll", status, statusCode, source, j10, null, 32, null);
    }

    public final void mTWLV(Function0 function0) {
        boolean z10;
        synchronized (aXYSYCVY) {
            if (eLbhX59K) {
                z10 = true;
            } else {
                zDWsfFRp.add(function0);
                z10 = false;
            }
        }
        if (z10) {
            function0.invoke();
        }
    }

    public final void osx7Pl0E(final String str, final String str2, final String str3, final String str4, final long j10, final Integer num) {
        mTWLV(new Function0() { // from class: net.one97.paytm.pps.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LksRT6.oZ7qYn(str, str2, str3, str4, num, j10);
            }
        });
    }

    public final void q1ORKN(String status, String statusCode, String source, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(source, "source");
        dUI84(this, "signerHandshakeComplete", status, statusCode, source, j10, null, 32, null);
    }

    public final void qLLw0g(String str, long j10) {
        String strSubstringBefore$default;
        String strTake = null;
        if (str != null && (strSubstringBefore$default = StringsKt.substringBefore$default(str, '?', (String) null, 2, (Object) null)) != null) {
            strTake = StringsKt.take(strSubstringBefore$default, 90);
        }
        if (strTake == null) {
            strTake = "";
        }
        if (StringsKt.isBlank(strTake)) {
            strTake = "-1";
        }
        dUI84(this, "signSdkNotReady", "-5", strTake, eLbhX59K(), j10, null, 32, null);
    }

    public final int rJCQt16(long j10) {
        if (j10 <= 0) {
            return 0;
        }
        if (j10 < 50) {
            return 1;
        }
        if (j10 < 100) {
            return 2;
        }
        if (j10 < 250) {
            return 3;
        }
        if (j10 < 500) {
            return 4;
        }
        if (j10 < 1000) {
            return 5;
        }
        if (j10 < 2000) {
            return 6;
        }
        if (j10 < SprintConfig.DEFAULT_CACHE_TIMEOUT) {
            return 7;
        }
        return j10 < 10000 ? 8 : 9;
    }

    public final void rjljd6i(String signal, String source, long j10) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!StringsKt.isBlank(signal) && !Intrinsics.areEqual(signal, "-1") && !Intrinsics.areEqual(signal, "-2")) {
            signal = StringsKt.takeLast(signal, 5);
        } else if (StringsKt.isBlank(signal)) {
            signal = "-1";
        }
        osx7Pl0E("getATSSignal", signal, String.valueOf(System.currentTimeMillis()), source, j10, Integer.valueOf((int) Bv3FS.eszJ2B0a.qLLw0g()));
    }

    public final void uTIfLNK0(String status, String statusCode, String source, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(source, "source");
        dUI84(this, "signerInit", status, statusCode, source, j10, null, 32, null);
    }

    public final void uYRSwDm(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        dUI84(this, "signerInitStart", "started", "0", source, 0L, null, 32, null);
    }

    public final void yxejkub(String status, String reason, String source, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(source, "source");
        dUI84(this, "signerInitTotal", status, StringsKt.take(reason, 90), source, j10, null, 32, null);
    }

    public final String zDWsfFRp(boolean z10) {
        if (z10) {
            return "app_launch";
        }
        return CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsAppInForegroundState() ? "fg" : "bg";
    }

    public final void zPJpxWz(String status, String statusCode, String source, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(source, "source");
        dUI84(this, "getInstance", status, statusCode, source, j10, null, 32, null);
    }
}
