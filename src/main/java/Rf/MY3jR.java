package Rf;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static final C0175MY3jR eszJ2B0a = new C0175MY3jR(null);
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.MOVIES;
    public static final String eLbhX59K = "user_selected_city";

    /* JADX INFO: renamed from: Rf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0175MY3jR {
        public /* synthetic */ C0175MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            String strBsO5Vo;
            try {
                Context applicationContext = CJRJarvisApplication.INSTANCE.aXYSYCVY().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                strBsO5Vo = eszJ2B0a(applicationContext).bsO5Vo(MY3jR.eLbhX59K, "", false);
            } catch (Exception unused) {
                strBsO5Vo = null;
            }
            if (Intrinsics.areEqual(strBsO5Vo, "")) {
                return null;
            }
            return strBsO5Vo;
        }

        public final C6.AAnYcst eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, MY3jR.aXYSYCVY);
        }

        public C0175MY3jR() {
        }
    }
}
