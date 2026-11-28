package Q5;

import android.content.Context;
import android.provider.Settings;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;
import p497q7.U080F;
import p585t5.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = "StandardIntegrity";
    public static String eLbhX59K = "boot_count_integrity";
    public static String zDWsfFRp = "re_integrity_required";

    public static final C6.AAnYcst ivfTYNl(Lazy lazy) {
        return (C6.AAnYcst) lazy.getValue();
    }

    public static final C6.AAnYcst zDWsfFRp(Context context) {
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public final void aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iRJCQt16 = eLbhX59K(context).rJCQt16(eLbhX59K, 0, false);
        try {
            int i10 = Settings.Global.getInt(context.getContentResolver(), "boot_count");
            if (iRJCQt16 != 0 && i10 > iRJCQt16) {
                zPJpxWz(context);
            }
            eLbhX59K(context).eTQUrp(eLbhX59K, i10, false);
        } catch (Settings.SettingNotFoundException unused) {
        }
    }

    public final boolean dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6.AAnYcst.q1ORKN(eLbhX59K(context), zDWsfFRp, false, false, 4, null);
    }

    public final C6.AAnYcst eLbhX59K(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ivfTYNl(LazyKt.lazy(new Function0() { // from class: Q5.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.zDWsfFRp(context);
            }
        }));
    }

    public final int oZ7qYn(String str) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String str2;
        Integer intOrNull;
        if (str == null || (matchResultFind$default = Regex.find$default(new Regex("(-?\\d+):"), str, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str2 = (String) CollectionsKt.getOrNull(groupValues, 1)) == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public final P5.AAnYcst osx7Pl0E(Context context, P5.MY3jR warmUpSource, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(warmUpSource, "warmUpSource");
        switch (RFQ3AA8.eszJ2B0a[warmUpSource.ordinal()]) {
            case 1:
                if (p497q7.LNd998w.iQPti(context)) {
                    return z10 ? P5.AAnYcst.REBOOT_LAUNCH : P5.AAnYcst.UNSET;
                }
                return P5.AAnYcst.APP_LAUNCH;
            case 2:
                return P5.AAnYcst.LOGOUT;
            case 3:
                return P5.AAnYcst.AUTH_BOTTOM_SHEET;
            case 4:
                return P5.AAnYcst.FORCE;
            case 5:
                return P5.AAnYcst.TRANSACTION;
            case 6:
                return P5.AAnYcst.REMEDIATION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void qLLw0g(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        eLbhX59K(context).eImdmIyv(SFMiYa.IS_DEVICE_ROOTED, z10, false);
        eLbhX59K(context).eImdmIyv(GU39Hcg.eszJ2B0a.eszJ2B0a(), z10, false);
    }

    public final void rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        eLbhX59K(context).eImdmIyv(zDWsfFRp, false, false);
    }

    public final void zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        eLbhX59K(context).eImdmIyv(zDWsfFRp, true, false);
    }
}
