package net.one97.paytm.nativesdk.common.theme;

import android.content.Context;
import android.content.res.Configuration;
import android.util.TypedValue;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\t\u001a\u00020\u00112\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/common/theme/SafeColors;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "attrRes", "fallbackRes", "color", "(Landroid/content/Context;II)I", "", "reason", "useFallback", "(Landroid/content/Context;IILjava/lang/String;)I", "contextAlignedToSdkDarkMode", "(Landroid/content/Context;)Landroid/content/Context;", "Landroidx/compose/ui/graphics/ANa7XE;", "color-wmQWz5c", "(IILandroidx/compose/runtime/SFMiYa;I)J", RkpDetection.RKP_TAG, "Ljava/lang/String;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SafeColors {
    public static final int $stable = 0;
    public static final SafeColors INSTANCE = new SafeColors();
    private static final String TAG = "SafeColors";

    private SafeColors() {
    }

    @JvmStatic
    public static final int color(Context context, int attrRes, int fallbackRes) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            TypedValue typedValue = new TypedValue();
            boolean zResolveAttribute = context.getTheme().resolveAttribute(attrRes, typedValue, true);
            if (!zResolveAttribute || (i11 = typedValue.resourceId) == 0) {
                return (!zResolveAttribute || 28 > (i10 = typedValue.type) || i10 >= 32) ? INSTANCE.useFallback(context, attrRes, fallbackRes, "unresolved theme attr") : typedValue.data;
            }
            return fc6oya3h.RFQ3AA8.eLbhX59K(context, i11);
        } catch (Exception e10) {
            SafeColors safeColors = INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "resolve failed";
            }
            return safeColors.useFallback(context, attrRes, fallbackRes, message);
        }
    }

    private final Context contextAlignedToSdkDarkMode(Context context) {
        boolean zIsIsDarkModeEnabled = PaytmSDK.isIsDarkModeEnabled();
        if (zIsIsDarkModeEnabled == ((context.getResources().getConfiguration().uiMode & 48) == 32)) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | (zIsIsDarkModeEnabled ? 32 : 16);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }

    private final int useFallback(Context context, int attrRes, int fallbackRes, String reason) {
        LogUtility.d(TAG, "Using pg_* fallback for attr=0x" + Integer.toHexString(attrRes) + " (" + reason + ")");
        return fc6oya3h.RFQ3AA8.eLbhX59K(contextAlignedToSdkDarkMode(context), fallbackRes);
    }

    /* JADX INFO: renamed from: color-wmQWz5c, reason: not valid java name */
    public final long m1963colorwmQWz5c(int i10, int i11, SFMiYa sFMiYa, int i12) {
        sFMiYa.rJCQt16(995792567);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(995792567, i12, -1, "net.one97.paytm.nativesdk.common.theme.SafeColors.color (SafeColors.kt:49)");
        }
        long jAXYSYCVY = IvVqPzQ.aXYSYCVY(color((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10, i11));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jAXYSYCVY;
    }
}
