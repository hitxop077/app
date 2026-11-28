package N6;

import Q6.GU39Hcg;
import android.content.Context;
import android.util.Size;
import com.paytm.scannerx.usecase.HicDZW;
import com.paytm.scannerx.usecase.N1vNRFSd;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZIAa4n;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements M6.MY3jR {
        public final Void aXYSYCVY;
        public final Size eszJ2B0a;

        public MY3jR(M6.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = new Size(rfq3aa8.mK94T(), rfq3aa8.eImdmIyv());
        }

        @Override // M6.MY3jR, p011a7.MY3jR
        public Size aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // M6.MY3jR
        public Size eLbhX59K() {
            return M6.MY3jR.C0119MY3jR.aXYSYCVY(this);
        }

        @Override // M6.MY3jR, p011a7.MY3jR
        public /* bridge */ /* synthetic */ M6.MY3jR.RFQ3AA8 eszJ2B0a() {
            return (M6.MY3jR.RFQ3AA8) ivfTYNl();
        }

        public Void ivfTYNl() {
            return this.aXYSYCVY;
        }

        @Override // M6.MY3jR
        public M6.MY3jR.AAnYcst zDWsfFRp() {
            return M6.MY3jR.C0119MY3jR.eszJ2B0a(this);
        }
    }

    public static /* synthetic */ N6.MY3jR aXYSYCVY(RFQ3AA8 rfq3aa8, Context context, M6.RFQ3AA8 rfq3aa9, M6.MY3jR mY3jR, Set set, QLaNltKD qLaNltKD, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            mY3jR = null;
        }
        M6.MY3jR mY3jR2 = mY3jR;
        if ((i10 & 8) != 0) {
            set = SetsKt.emptySet();
        }
        Set set2 = set;
        if ((i10 & 16) != 0) {
            qLaNltKD = YcaGN.aXYSYCVY();
        }
        return rfq3aa8.eszJ2B0a(context, rfq3aa9, mY3jR2, set2, qLaNltKD);
    }

    public final N6.MY3jR eszJ2B0a(Context context, M6.RFQ3AA8 textScannerConfig, M6.MY3jR mY3jR, Set featureExtensions, QLaNltKD analysisScope) {
        D6.MY3jR mY3jREszJ2B0a;
        com.paytm.scannerx.camera.RFQ3AA8 rfq3aa8EszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textScannerConfig, "textScannerConfig");
        Intrinsics.checkNotNullParameter(featureExtensions, "featureExtensions");
        Intrinsics.checkNotNullParameter(analysisScope, "analysisScope");
        try {
            mY3jREszJ2B0a = D6.MY3jR.eszJ2B0a.eszJ2B0a();
        } catch (IllegalStateException unused) {
            mY3jREszJ2B0a = null;
        }
        if (mY3jREszJ2B0a == null || (rfq3aa8EszJ2B0a = mY3jREszJ2B0a.eszJ2B0a()) == null) {
            throw new IllegalStateException("PaytmScanner must be initialized before creating TextScanner. The TextScanner shares camera resources with PaytmScanner.");
        }
        M6.MY3jR mY3jR2 = mY3jR == null ? new MY3jR(textScannerConfig) : mY3jR;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(textScannerConfig.c1pvtY() < 200 ? 3 : 2, GU39Hcg.aXYSYCVY("TextScanner-Analysis-Config"));
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        ZIAa4n zIAa4nELbhX59K = Ctz0A.eLbhX59K(scheduledExecutorServiceNewScheduledThreadPool);
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool2 = Executors.newScheduledThreadPool(1, GU39Hcg.aXYSYCVY("TextScanner-Config"));
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool2, "newScheduledThreadPool(...)");
        ZIAa4n zIAa4nELbhX59K2 = Ctz0A.eLbhX59K(scheduledExecutorServiceNewScheduledThreadPool2);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        N1vNRFSd n1vNRFSdEszJ2B0a = HicDZW.eszJ2B0a(context);
        Executor executorRjljd6i = fc6oya3h.RFQ3AA8.rjljd6i(context);
        Intrinsics.checkNotNullExpressionValue(executorRjljd6i, "getMainExecutor(...)");
        return new O6.MY3jR(rfq3aa8EszJ2B0a, applicationContext, mY3jR2, zIAa4nELbhX59K, analysisScope, featureExtensions, zIAa4nELbhX59K2, n1vNRFSdEszJ2B0a, executorRjljd6i, textScannerConfig);
    }
}
