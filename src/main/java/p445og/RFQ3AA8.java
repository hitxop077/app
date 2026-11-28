package p445og;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import p475pg.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface RFQ3AA8 {
    void onContinueWithOtpClicked();

    default void onFailure(boolean z10, String previousScreen, Lx1jI errorType) {
        Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        onFailure(z10, previousScreen, errorType, EMPTY);
    }

    void onFailure(boolean z10, String str, Lx1jI lx1jI, Bundle bundle);

    void onSuccess(Bundle bundle);
}
