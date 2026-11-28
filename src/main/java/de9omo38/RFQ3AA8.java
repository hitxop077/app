package de9omo38;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements AAnYcst {
    public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

    @Override // de9omo38.AAnYcst
    public Rect eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!MY3jR.eszJ2B0a.eszJ2B0a(activity)) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            Intrinsics.checkNotNull(defaultDisplay);
            Point pointEszJ2B0a = o5z56vt6.eszJ2B0a(defaultDisplay);
            int iIvfTYNl = HicDZW.ivfTYNl(activity);
            int i10 = rect.bottom;
            if (i10 + iIvfTYNl == pointEszJ2B0a.y) {
                rect.bottom = i10 + iIvfTYNl;
                return rect;
            }
            int i11 = rect.right;
            if (i11 + iIvfTYNl == pointEszJ2B0a.x) {
                rect.right = i11 + iIvfTYNl;
            }
        }
        return rect;
    }
}
