package Yn;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class U080F {
    public static final boolean aXYSYCVY(AOTPBottomSheetDetails details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return (details.getPrimaryButton() == null || details.getSecondaryButton() == null) ? false : true;
    }

    public static final String eLbhX59K(Context context) {
        String string = context.getString(Gyx10a.upi_aotp_secondary_button_attempts_exhausted);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
