package net.one97.paytm.postpaymentsdk.util;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
    public static final String eLbhX59K = "postpayment_bottomsheet_feedback_timestamp";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C6.AAnYcst aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, LNd998w.aXYSYCVY);
        }

        public final void eLbhX59K(Context context, long j10) {
            Intrinsics.checkNotNullParameter(context, "context");
            aXYSYCVY(context).nyeBEo(LNd998w.eLbhX59K, j10, true);
        }

        public final long eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return aXYSYCVY(context).rtsRj(LNd998w.eLbhX59K, 0L, true);
        }

        public MY3jR() {
        }
    }
}
