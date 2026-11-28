package p413ne;

import M7.JQAVH;
import M7.LandingScreen;
import M7.U080F;
import android.os.Handler;
import android.os.Looper;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.landingpage.utils.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b implements Lx1jI {
    public IDClkQ0 gmzPK;
    public final W7Cnq5 njNibPNp;
    public boolean vo5p9AUA;
    public JmXmcSi xINpNt2d;
    public IDClkQ0 zYD7SXW6;

    public XbU7b(W7Cnq5 dispatcherListener) {
        Intrinsics.checkNotNullParameter(dispatcherListener, "dispatcherListener");
        this.njNibPNp = dispatcherListener;
        this.vo5p9AUA = true;
        this.xINpNt2d = JmXmcSi.NOT_INITIATED;
        uYRSwDm();
    }

    public static final boolean jAM6dcNA(XbU7b xbU7b, MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return xbU7b.xINpNt2d == JmXmcSi.NOT_INITIATED;
    }

    public static final boolean mTWLV(XbU7b xbU7b, MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return xbU7b.oZ7qYn();
    }

    public static final boolean rtsRj(XbU7b xbU7b, MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return xbU7b.rjljd6i();
    }

    public static final boolean yxejkub(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final void zPJpxWz(XbU7b xbU7b) {
        xbU7b.njNibPNp.eszJ2B0a();
    }

    public final void dUI84() {
        if (uTIfLNK0()) {
            U080F.eszJ2B0a.rJCQt16(JQAVH.AJRMainActivity);
            this.vo5p9AUA = false;
            this.xINpNt2d = JmXmcSi.NOT_INITIATED;
            rJCQt16();
        }
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return "PdsResultDispatcher";
    }

    public final boolean oZ7qYn() {
        IDClkQ0 iDClkQ0 = this.zYD7SXW6;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.zYD7SXW6 = null;
        dUI84();
        return true;
    }

    public final JmXmcSi osx7Pl0E() {
        return this.xINpNt2d;
    }

    public final void q1ORKN() {
        this.xINpNt2d = JmXmcSi.PENDING;
    }

    public final void qLLw0g() {
        this.xINpNt2d = JmXmcSi.DECLARED;
    }

    public final void rJCQt16() {
        this.gmzPK = N1vNRFSd.eszJ2B0a.mTWLV(this, EventType.APP_IN_FOREGROUND, new Function1() { // from class: ne.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.jAM6dcNA(this.njNibPNp, (MY3jR) obj));
            }
        }, new Function1() { // from class: ne.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.rtsRj(this.njNibPNp, (MY3jR) obj));
            }
        });
    }

    public final boolean rjljd6i() {
        Long cacheWaitTime;
        LandingScreen landingScreen = U080F.eszJ2B0a.uYRSwDm().ivfTYNl().getLandingScreen();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ne.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.zPJpxWz(this.njNibPNp);
            }
        }, (landingScreen == null || (cacheWaitTime = landingScreen.getCacheWaitTime()) == null) ? 300L : cacheWaitTime.longValue());
        IDClkQ0 iDClkQ0 = this.gmzPK;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.gmzPK = null;
        return true;
    }

    public final boolean uTIfLNK0() {
        return this.vo5p9AUA;
    }

    public final void uYRSwDm() {
        this.zYD7SXW6 = N1vNRFSd.eszJ2B0a.mTWLV(this, EventType.APP_IN_BACKGROUND, new Function1() { // from class: ne.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.yxejkub((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: ne.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.mTWLV(this.njNibPNp, (MY3jR) obj));
            }
        });
    }
}
