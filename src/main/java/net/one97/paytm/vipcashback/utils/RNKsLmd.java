package net.one97.paytm.vipcashback.utils;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RNKsLmd {
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();

    public static /* synthetic */ void eLbhX59K(RNKsLmd rNKsLmd, View view, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 48;
        }
        rNKsLmd.aXYSYCVY(view, i10);
    }

    public static final void zDWsfFRp(int i10, View view, View view2) {
        int i11 = (int) (i10 * view.getResources().getDisplayMetrics().density);
        Rect rect = new Rect();
        view.getHitRect(rect);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((i11 - rect.width()) / 2, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((i11 - rect.height()) / 2, 0);
        if (iCoerceAtLeast == 0 && iCoerceAtLeast2 == 0) {
            return;
        }
        rect.left -= iCoerceAtLeast;
        rect.right += iCoerceAtLeast;
        rect.top -= iCoerceAtLeast2;
        rect.bottom += iCoerceAtLeast2;
        view2.setTouchDelegate(new TouchDelegate(rect, view));
    }

    public final void aXYSYCVY(final View view, final int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view.getParent();
        final View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return;
        }
        view2.post(new Runnable() { // from class: net.one97.paytm.vipcashback.utils.AfGFIA
            @Override // java.lang.Runnable
            public final void run() {
                RNKsLmd.zDWsfFRp(i10, view, view2);
            }
        });
    }
}
