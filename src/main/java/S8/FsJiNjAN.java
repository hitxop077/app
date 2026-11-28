package S8;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FsJiNjAN {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.PAYMENTSBANK;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CJRCommonNetworkCall.VerticalId aXYSYCVY() {
            return CJRCommonNetworkCall.VerticalId.HOME;
        }

        public final C6.AAnYcst eszJ2B0a(Context context, CJRCommonNetworkCall.VerticalId verticalId, p497q7.U080F prefName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(prefName, "prefName");
            return C6.AAnYcst.aXYSYCVY.dUI84(context, verticalId, prefName);
        }

        public MY3jR() {
        }
    }
}
