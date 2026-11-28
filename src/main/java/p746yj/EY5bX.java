package p746yj;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EY5bX {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                Qq2TyU2J.aXYSYCVY(context, str, str2, str4, str5, value, str3, "TPAP_UPI");
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }

        public MY3jR() {
        }
    }
}
