package p448oj;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w implements RFQ3AA8 {
    public static volatile RFQ3AA8 osx7Pl0E;
    public final p448oj.MY3jR aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final p448oj.AAnYcst eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ JQAVH eszJ2B0a;

        public AAnYcst(JQAVH jqavh) {
            this.eszJ2B0a = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RFQ3AA8 aXYSYCVY(MY3jR mY3jR, Context context, W7Cnq5 w7Cnq5, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                w7Cnq5 = null;
            }
            return mY3jR.eszJ2B0a(context, w7Cnq5);
        }

        public final RFQ3AA8 eszJ2B0a(Context context, W7Cnq5 w7Cnq5) {
            RFQ3AA8 lNd998w;
            Intrinsics.checkNotNullParameter(context, "context");
            RFQ3AA8 rfq3aa8 = LNd998w.osx7Pl0E;
            if (rfq3aa8 != null) {
                return rfq3aa8;
            }
            synchronized (this) {
                lNd998w = LNd998w.osx7Pl0E;
                if (lNd998w == null) {
                    lNd998w = new LNd998w(p508qj.W7Cnq5.dUI84.eszJ2B0a(context), p478pj.MY3jR.aXYSYCVY.eszJ2B0a(context), w7Cnq5, null);
                    LNd998w.osx7Pl0E = lNd998w;
                }
            }
            return lNd998w;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LNd998w(p448oj.AAnYcst aAnYcst, p448oj.MY3jR mY3jR, W7Cnq5 w7Cnq5, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, mY3jR, w7Cnq5);
    }

    @Override // p448oj.RFQ3AA8
    public void eszJ2B0a(JQAVH callback, String onboardPsp, String ifscList, boolean z10, String screenName) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        Intrinsics.checkNotNullParameter(ifscList, "ifscList");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a.eszJ2B0a(new AAnYcst(callback), onboardPsp, ifscList, z10, screenName);
    }

    public LNd998w(p448oj.AAnYcst aAnYcst, p448oj.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = w7Cnq5;
    }
}
