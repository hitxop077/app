package net.one97.paytm.oauth.utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class QLaNltKD {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.OAUTH;
    public static final CJRCommonNetworkCall.VerticalId eLbhX59K = CJRCommonNetworkCall.VerticalId.HOME;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C6.AAnYcst aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, QLaNltKD.aXYSYCVY);
        }

        public final C6.AAnYcst eLbhX59K(Context context, CJRCommonNetworkCall.VerticalId verticalId, p497q7.U080F prefName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(prefName, "prefName");
            return C6.AAnYcst.aXYSYCVY.dUI84(context, verticalId, prefName);
        }

        public final CJRCommonNetworkCall.VerticalId eszJ2B0a() {
            return QLaNltKD.eLbhX59K;
        }

        public MY3jR() {
        }
    }
}
