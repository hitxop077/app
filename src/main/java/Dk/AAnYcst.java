package Dk;

import android.content.Context;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import kotlin.jvm.internal.Intrinsics;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static FjjWA4N aXYSYCVY;
    public static FjjWA4N eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int ivfTYNl;
    public static String zDWsfFRp;

    static {
        Boolean bool = Boolean.FALSE;
        aXYSYCVY = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        eLbhX59K = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        zDWsfFRp = "";
        ivfTYNl = 8;
    }

    public final FjjWA4N aXYSYCVY() {
        return aXYSYCVY;
    }

    public final FjjWA4N eLbhX59K() {
        return eLbhX59K;
    }

    public final String eszJ2B0a() {
        return zDWsfFRp;
    }

    public final void ivfTYNl(Context context, String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        if (mY3jR.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a(context, "upi_bank_selection_new", action, "", "", "/to_bank_lap_landing_new", "");
        } else {
            Qq2TyU2J.aXYSYCVY(context, "upi_bank_linking_new", action, mY3jR.zPJpxWz(), mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no", "", "/lap_landing_new", "");
        }
    }

    public final void osx7Pl0E(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        zDWsfFRp = str;
    }

    public final void zDWsfFRp(Context context, String trace) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trace, "trace");
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(context, "UpiBankLinking", "LAP", "BankLinking_AllComponents_Trace", trace);
    }
}
