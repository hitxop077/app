package net.one97.paytm.smssdk.common;

import C6.AAnYcst;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static AAnYcst aXYSYCVY;
    public static final C2013MY3jR eszJ2B0a = new C2013MY3jR(null);

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2013MY3jR {
        public /* synthetic */ C2013MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (MY3jR.aXYSYCVY == null) {
                synchronized (MY3jR.class) {
                    try {
                        if (MY3jR.aXYSYCVY == null) {
                            AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            MY3jR.aXYSYCVY = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.SMS, U080F.SMS_SDK_PREF);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AAnYcst aAnYcst = MY3jR.aXYSYCVY;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
            return null;
        }

        public C2013MY3jR() {
        }
    }
}
