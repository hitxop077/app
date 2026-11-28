package Q7;

import android.content.Context;
import android.os.AsyncTask;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.FtRxP0tp;
import p497q7.KpPYc30;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class N1vNRFSd {
    public final Executor aXYSYCVY;
    public final Lazy eLbhX59K;
    public final Context eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: Q7.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.qLLw0g();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            return (N1vNRFSd) N1vNRFSd.osx7Pl0E.getValue();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = AsyncTask.SERIAL_EXECUTOR;
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: Q7.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(N1vNRFSd.jAM6dcNA(this.njNibPNp));
            }
        });
    }

    public static final void dUI84(N1vNRFSd n1vNRFSd) {
        try {
            n1vNRFSd.oZ7qYn().eImdmIyv(SFMiYa.IS_DARK_ENABLED, false, false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final boolean jAM6dcNA(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.mTWLV();
    }

    public static final void n84TFkA9(N1vNRFSd n1vNRFSd, boolean z10) {
        try {
            n1vNRFSd.oZ7qYn().eImdmIyv(SFMiYa.IS_DARK_ENABLED, z10, false);
        } catch (Exception unused) {
        }
    }

    public static final N1vNRFSd qLLw0g() {
        return new N1vNRFSd(null, 1, 0 == true ? 1 : 0);
    }

    public static final N1vNRFSd rjljd6i() {
        return zDWsfFRp.eszJ2B0a();
    }

    public final boolean mTWLV() {
        boolean z10 = p497q7.LNd998w.iQPti(this.eszJ2B0a) && zPJpxWz(this.eszJ2B0a);
        if (FtRxP0tp.eLbhX59K() == null) {
            return true;
        }
        KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
        return (kpPYc30ELbhX59K != null ? kpPYc30ELbhX59K.dUI84(SFMiYa.MERCHANT_ELIGIBLE_FLAG_KEY) : false) && z10;
    }

    public final C6.AAnYcst oZ7qYn() {
        return C6.AAnYcst.aXYSYCVY.dUI84(this.eszJ2B0a, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public final void osx7Pl0E() {
        this.aXYSYCVY.execute(new Runnable() { // from class: Q7.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.dUI84(this.njNibPNp);
            }
        });
    }

    public final void oyaOvpOs(final boolean z10) {
        this.aXYSYCVY.execute(new Runnable() { // from class: Q7.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.n84TFkA9(this.njNibPNp, z10);
            }
        });
    }

    public final boolean q1ORKN() {
        if (!rJCQt16()) {
            return uYRSwDm();
        }
        osx7Pl0E();
        return false;
    }

    public final boolean rJCQt16() {
        return ((Boolean) this.eLbhX59K.getValue()).booleanValue();
    }

    public final boolean uTIfLNK0() {
        return false;
    }

    public final boolean uYRSwDm() {
        try {
            return oZ7qYn().qLLw0g(SFMiYa.IS_DARK_ENABLED, false, false);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public final boolean zPJpxWz(Context context) {
        String str;
        Map mapYiLiUsMh;
        if (context != null && (mapYiLiUsMh = p497q7.LNd998w.yiLiUsMh(context, (str = YXAkFhvmrjl.ILg))) != null) {
            mapYiLiUsMh.toString();
            if (mapYiLiUsMh.containsKey(str)) {
                try {
                    return Boolean.parseBoolean((String) mapYiLiUsMh.get(str));
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    public /* synthetic */ N1vNRFSd(Context context, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? T4.MY3jR.eszJ2B0a.get() : context);
    }

    public final void rtsRj(boolean z10) {
    }
}
