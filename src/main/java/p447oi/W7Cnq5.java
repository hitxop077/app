package p447oi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.VVpVRy;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public static /* synthetic */ void zDWsfFRp(W7Cnq5 w7Cnq5, View view, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        w7Cnq5.eLbhX59K(view, i10);
    }

    public final void aXYSYCVY(View view) {
        ivfTYNl(view, view.getResources().getDimensionPixelSize(VVpVRy.dimen_12dp));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackgroundColor(UvR31Td.dUI84(context, Bv3FS.surface1));
    }

    public final void eLbhX59K(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        aXYSYCVY(view);
    }

    public final void eszJ2B0a(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        aXYSYCVY(view);
    }

    public final void ivfTYNl(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.getMarginStart() == i10 && marginLayoutParams.getMarginEnd() == i10) {
            return;
        }
        marginLayoutParams.setMarginStart(i10);
        marginLayoutParams.setMarginEnd(i10);
        view.setLayoutParams(marginLayoutParams);
    }
}
