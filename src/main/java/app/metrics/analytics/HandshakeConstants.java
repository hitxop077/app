package app.metrics.analytics;

import app.metrics.analytics.HandshakeConstants;
import fe722t.FgkUs1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lapp/metrics/analytics/HandshakeConstants;", "", "", "lgwmumac", "()Ljava/lang/String;", "jbgndhjj", "tlurzsyu", "analytics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HandshakeConstants {
    public static final Lazy aXYSYCVY;
    public static final Lazy eLbhX59K;
    public static final HandshakeConstants eszJ2B0a = new HandshakeConstants();
    public static final Lazy zDWsfFRp;

    static {
        FgkUs1.eszJ2B0a.eszJ2B0a();
        aXYSYCVY = LazyKt.lazy(new Function0() { // from class: fe722t.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HandshakeConstants.eszJ2B0a();
            }
        });
        eLbhX59K = LazyKt.lazy(new Function0() { // from class: fe722t.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HandshakeConstants.eLbhX59K();
            }
        });
        zDWsfFRp = LazyKt.lazy(new Function0() { // from class: fe722t.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HandshakeConstants.aXYSYCVY();
            }
        });
    }

    public static final String aXYSYCVY() {
        return eszJ2B0a.tlurzsyu();
    }

    public static final String eLbhX59K() {
        return eszJ2B0a.jbgndhjj();
    }

    public static final String eszJ2B0a() {
        return eszJ2B0a.lgwmumac();
    }

    private final native String jbgndhjj();

    private final native String lgwmumac();

    private final native String tlurzsyu();
}
