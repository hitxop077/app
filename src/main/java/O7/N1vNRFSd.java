package O7;

import Ac.HicDZW;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.JQAVH;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p136ed.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Executor {
        public final StackTraceElement[] gmzPK;
        public final CJRCommonNetworkCall.VerticalId njNibPNp;
        public final boolean vo5p9AUA;
        public final Handler zYD7SXW6;
        public static final C0143MY3jR xINpNt2d = new C0143MY3jR(null);
        public static final Lazy fdmP9GD = LazyKt.lazy(new Function0() { // from class: O7.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.MY3jR.dUI84();
            }
        });
        public static final Lazy vskcqLTQ = LazyKt.lazy(new Function0() { // from class: O7.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(N1vNRFSd.MY3jR.qLLw0g());
            }
        });

        /* JADX INFO: renamed from: O7.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0143MY3jR {
            public /* synthetic */ C0143MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ExecutorService eLbhX59K() {
                return (ExecutorService) MY3jR.fdmP9GD.getValue();
            }

            public final boolean zDWsfFRp() {
                return ((Boolean) MY3jR.vskcqLTQ.getValue()).booleanValue();
            }

            public C0143MY3jR() {
            }
        }

        public MY3jR(CJRCommonNetworkCall.VerticalId verticalId, boolean z10) {
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            this.njNibPNp = verticalId;
            this.vo5p9AUA = z10;
            this.gmzPK = new Throwable().getStackTrace();
            this.zYD7SXW6 = new Handler(Looper.getMainLooper());
        }

        public static final ExecutorService dUI84() {
            return Executors.newFixedThreadPool(2);
        }

        public static final void oZ7qYn(MY3jR mY3jR, Runnable runnable) {
            mY3jR.zPJpxWz(runnable);
        }

        public static final boolean qLLw0g() {
            return XbU7b.zDWsfFRp().getBoolean("crashOnDiffUtilInternalCrash", false);
        }

        public static final void rjljd6i(MY3jR mY3jR, Runnable runnable) {
            mY3jR.zPJpxWz(runnable);
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            if (this.vo5p9AUA) {
                this.zYD7SXW6.post(new Runnable() { // from class: O7.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        N1vNRFSd.MY3jR.oZ7qYn(this.njNibPNp, runnable);
                    }
                });
            } else {
                xINpNt2d.eLbhX59K().execute(new Runnable() { // from class: O7.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        N1vNRFSd.MY3jR.rjljd6i(this.njNibPNp, runnable);
                    }
                });
            }
        }

        public final void zPJpxWz(Runnable runnable) {
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable th2) {
                    StackTraceElement[] stackTrace = th2.getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    StackTraceElement[] callStackTrace = this.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(callStackTrace, "callStackTrace");
                    th2.setStackTrace((StackTraceElement[]) ArraysKt.plus((Object[]) stackTrace, (Object[]) callStackTrace));
                    IllegalStateException illegalStateException = new IllegalStateException("Error occurred in DiffUtil in vertical - " + this.njNibPNp, th2);
                    HicDZW.zDWsfFRp(illegalStateException);
                    if (xINpNt2d.zDWsfFRp()) {
                        throw illegalStateException;
                    }
                }
            }
        }
    }

    public static final androidx.recyclerview.widget.RFQ3AA8 eszJ2B0a(CJRCommonNetworkCall.VerticalId verticalId, JQAVH.XbU7b itemCallback) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(itemCallback, "itemCallback");
        androidx.recyclerview.widget.RFQ3AA8 rfq3aa8EszJ2B0a = new androidx.recyclerview.widget.RFQ3AA8.MY3jR(itemCallback).eLbhX59K(new MY3jR(verticalId, true)).aXYSYCVY(new MY3jR(verticalId, false)).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "build(...)");
        return rfq3aa8EszJ2B0a;
    }
}
