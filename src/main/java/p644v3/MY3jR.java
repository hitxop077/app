package p644v3;

import android.app.Application;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.O0DWnU;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.HicDZW;
import p673w3.EMQXConnConfig;
import p673w3.N1vNRFSd;
import p731y3.LNd998w;
import p731y3.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static volatile MY3jR q1ORKN;
    public final p644v3.AAnYcst aXYSYCVY;
    public final p673w3.MY3jR dUI84;
    public final com.paytm.android.emqx.service.MY3jR eLbhX59K;
    public final Application eszJ2B0a;
    public final com.paytm.android.emqx.cache.MY3jR ivfTYNl;
    public final com.paytm.android.emqx.provider.MY3jR oZ7qYn;
    public final LNd998w osx7Pl0E;
    public final N1vNRFSd rjljd6i;
    public final RFQ3AA8 zDWsfFRp;
    public static final C2293MY3jR zPJpxWz = new C2293MY3jR(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ MY3jR njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QChIE25g.MY3jR mY3jR, MY3jR mY3jR2) {
            super(mY3jR);
            this.njNibPNp = mY3jR2;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            this.njNibPNp.oZ7qYn("EMQXService Common Exception Handler", th2);
        }
    }

    /* JADX INFO: renamed from: v3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2293MY3jR {
        public /* synthetic */ C2293MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized void aXYSYCVY(Application application, p644v3.AAnYcst communicator) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(communicator, "communicator");
            if (MY3jR.q1ORKN == null) {
                MY3jR.q1ORKN = new MY3jR(application, communicator);
            }
        }

        public final MY3jR eszJ2B0a() {
            MY3jR mY3jR = MY3jR.q1ORKN;
            if (mY3jR != null) {
                return mY3jR;
            }
            throw new IllegalStateException("Did you forgot to call EMQX.init() ?");
        }

        public C2293MY3jR() {
        }
    }

    public MY3jR(Application application, p644v3.AAnYcst communicator) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = application;
        this.aXYSYCVY = communicator;
        rjljd6i(this, "EMQX Init", null, 2, null);
        rjljd6i(this, "EMQX clientId " + communicator.eszJ2B0a(), null, 2, null);
        rjljd6i(this, "EMQX enableHawkeyeTraces " + communicator.eLbhX59K(), null, 2, null);
        rjljd6i(this, "EMQX enableTraceLogs " + communicator.aXYSYCVY(), null, 2, null);
        N1vNRFSd n1vNRFSd = new N1vNRFSd(communicator);
        this.dUI84 = n1vNRFSd;
        rjljd6i(this, "EMQX broker url " + n1vNRFSd.eLbhX59K(), null, 2, null);
        rjljd6i(this, "EMQX Connection Config " + n1vNRFSd.aXYSYCVY(), null, 2, null);
        LNd998w lNd998w = new LNd998w(application, n1vNRFSd);
        this.zDWsfFRp = lNd998w;
        com.paytm.android.emqx.cache.RFQ3AA8 rfq3aa8 = new com.paytm.android.emqx.cache.RFQ3AA8(application, Q5YIo.aXYSYCVY());
        this.ivfTYNl = rfq3aa8;
        LNd998w lNd998w2 = new LNd998w(communicator.eLbhX59K(), communicator.aXYSYCVY());
        this.osx7Pl0E = lNd998w2;
        XbU7b xbU7b = new XbU7b(application);
        this.rjljd6i = xbU7b;
        com.paytm.android.emqx.provider.LNd998w lNd998w3 = new com.paytm.android.emqx.provider.LNd998w(n1vNRFSd, communicator, Q5YIo.aXYSYCVY());
        this.oZ7qYn = lNd998w3;
        this.eLbhX59K = new com.paytm.android.emqx.service.AAnYcst(YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(new AAnYcst(QChIE25g.mK94T, this)).plus(new O0DWnU("EMQXService Scope"))), lNd998w, rfq3aa8, n1vNRFSd, lNd998w2, lNd998w3, xbU7b, Q5YIo.eszJ2B0a(), Q5YIo.aXYSYCVY());
    }

    public static /* synthetic */ void rjljd6i(MY3jR mY3jR, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        mY3jR.oZ7qYn(str, th2);
    }

    public final boolean dUI84() {
        return this.eLbhX59K.eszJ2B0a();
    }

    public final HicDZW ivfTYNl() {
        return this.eLbhX59K.osx7Pl0E();
    }

    public final void oZ7qYn(String str, Throwable th2) {
        RFQ3AA8.eszJ2B0a.eszJ2B0a("EMQX", str, th2);
    }

    public final Object osx7Pl0E(Continuation continuation) {
        Object objELbhX59K = this.eLbhX59K.eLbhX59K(continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public final HicDZW q1ORKN() {
        return this.eLbhX59K.zDWsfFRp();
    }

    public final long qLLw0g() {
        Long looperIntervalSec;
        EMQXConnConfig eMQXConnConfigAXYSYCVY = this.dUI84.aXYSYCVY();
        if (eMQXConnConfigAXYSYCVY == null || (looperIntervalSec = eMQXConnConfigAXYSYCVY.getLooperIntervalSec()) == null) {
            return 30L;
        }
        return looperIntervalSec.longValue();
    }

    public final Object zDWsfFRp(Continuation continuation) {
        return this.eLbhX59K.ivfTYNl(continuation);
    }

    public final void zPJpxWz() {
        this.eLbhX59K.aXYSYCVY();
    }
}
