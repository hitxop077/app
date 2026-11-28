package net.one97.paytm.utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CPitRVD {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.HOME;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C6.AAnYcst aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CPitRVD.aXYSYCVY);
        }

        public final C6.AAnYcst eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.dUI84(context, CPitRVD.aXYSYCVY, p497q7.U080F.LAUNCH);
        }

        public MY3jR() {
        }
    }

    public static final C6.AAnYcst aXYSYCVY(Context context) {
        return eszJ2B0a.aXYSYCVY(context);
    }

    public static final C6.AAnYcst eszJ2B0a(Context context) {
        return eszJ2B0a.eszJ2B0a(context);
    }
}
