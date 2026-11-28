package p714xg;

import android.content.Context;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.sprint.sdk.color.SprintColorDelegateKt;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final long aXYSYCVY(BindsValue bindsValue, String str, long j10, SFMiYa sFMiYa, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        sFMiYa.rJCQt16(-35842949);
        if ((i11 & 4) != 0) {
            j10 = ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        long j11 = j10;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-35842949, i10, -1, "net.one97.paytm.oauth.sprint.login.theme.LoginSprintColorResolver.resolveColorToken (LoginSprintColorResolver.kt:15)");
        }
        long jEszJ2B0a = eszJ2B0a((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), bindsValue, str, j11);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEszJ2B0a;
    }

    public final long eszJ2B0a(Context context, BindsValue bindsValue, String str, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        if (str != null && !StringsKt.isBlank(str)) {
            String strRemovePrefix = StringsKt.removePrefix(bindsValue.resolveString(str), (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX);
            ANa7XE aNa7XEEszJ2B0a = LNd998w.eszJ2B0a.eszJ2B0a(context, strRemovePrefix);
            if (aNa7XEEszJ2B0a != null) {
                return aNa7XEEszJ2B0a.sMxPLer();
            }
            ANa7XE aNa7XEELbhX59K = AAnYcst.eszJ2B0a.eLbhX59K(context, strRemovePrefix);
            if (aNa7XEELbhX59K != null) {
                if (!ANa7XE.yxejkub(aNa7XEELbhX59K.sMxPLer(), ANa7XE.aXYSYCVY.osx7Pl0E())) {
                    return aNa7XEELbhX59K.sMxPLer();
                }
            }
        }
        return j10;
    }
}
