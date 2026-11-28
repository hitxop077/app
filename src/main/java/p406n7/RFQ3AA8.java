package p406n7;

import C6.AAnYcst;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class RFQ3AA8 {
    public static AAnYcst aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (RFQ3AA8.aXYSYCVY == null) {
                synchronized (RFQ3AA8.class) {
                    try {
                        if (RFQ3AA8.aXYSYCVY == null) {
                            AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            RFQ3AA8.aXYSYCVY = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.TASK_PILOT, U080F.TASK_PILOT_PREF_KEY);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AAnYcst aAnYcst = RFQ3AA8.aXYSYCVY;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            Intrinsics.throwUninitializedPropertyAccessException("periodicExecutionPref");
            return null;
        }

        public MY3jR() {
        }
    }
}
