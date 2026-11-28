package p717xj;

import Xj.RFQ3AA8;
import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.MY3jR;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import p688wj.HicDZW;
import p688wj.JQAVH;
import p688wj.N1vNRFSd;
import p688wj.O5Z56VT6;
import p746yj.GU39Hcg;
import p746yj.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: xj.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.oZ7qYn();
        }
    });
    public static final int eLbhX59K = 8;

    public static final void dUI84(String str, String str2, String str3, boolean z10, Context context) {
        RFQ3AA8 rfq3aa8Osx7Pl0E = MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.ceTXybVl("Lite Autopay is requested", Lx1jI.eszJ2B0a.osx7Pl0E(), GU39Hcg.eszJ2B0a.q1ORKN(), "TPAP_MONEYTRANSFER", str, str2, str3, String.valueOf(z10));
        }
        O5Z56VT6.dUI84(O5Z56VT6.eszJ2B0a, context, HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str, N1vNRFSd.SUCCESS, new p688wj.Lx1jI("LiteAutoPayRequested", "isDebitFlow: " + z10 + ", url: " + str3 + ", flow: " + str2), new JQAVH(str2), null, null, null, null, 1920, null);
    }

    public static final void ivfTYNl(boolean z10, String str, String str2, String str3, Context context) {
        RFQ3AA8 rfq3aa8Osx7Pl0E = MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.ceTXybVl("Lite Autopay flux", Lx1jI.eszJ2B0a.ivfTYNl(), GU39Hcg.eszJ2B0a.qLLw0g(), "TPAP_MONEYTRANSFER", "UpiEventFluxImpl", String.valueOf(z10), z10 ? str : str2, str3);
        }
        O5Z56VT6.dUI84(O5Z56VT6.eszJ2B0a, context, HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiEventFluxImpl", z10 ? N1vNRFSd.SUCCESS : N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteAutoPayFlux", "isSyncPerformed: " + z10 + ", statusOfSync: " + str + ", errorReason: " + str2 + ", eventData: " + str3), new JQAVH(str3), null, null, null, null, 1920, null);
    }

    public static final ExecutorService oZ7qYn() {
        return Executors.newCachedThreadPool();
    }

    public final void osx7Pl0E(final Context context, final boolean z10, final String url, final String flow, final String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            rjljd6i().execute(new Runnable() { // from class: xj.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.dUI84(screenName, flow, url, z10, context);
                }
            });
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final ExecutorService rjljd6i() {
        Object value = aXYSYCVY.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final void zDWsfFRp(final Context context, final String eventData, final boolean z10, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        try {
            rjljd6i().execute(new Runnable() { // from class: xj.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.ivfTYNl(z10, str, str2, eventData, context);
                }
            });
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }
}
