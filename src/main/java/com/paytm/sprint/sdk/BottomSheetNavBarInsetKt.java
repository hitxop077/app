package com.paytm.sprint.sdk;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0000\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\tH\u0000\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\tH\u0000¨\u0006\r"}, d2 = {"sheetNavBarOverlapPx", "", "sdkInt", "navigationBarsBottomPx", "sheetBottomOnScreenPx", "displayBottomPx", "applySheetNavBarPadding", "", SFConstants.VIEW, "Landroid/view/View;", "overlapPx", "bottomOnScreenPx", "windowBottomPx", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BottomSheetNavBarInsetKt {
    public static final void applySheetNavBarPadding(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getPaddingBottom() == i10) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    public static final int bottomOnScreenPx(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getHeight() <= 0) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[1] + view.getHeight();
    }

    public static final int sheetNavBarOverlapPx(int i10, int i11, int i12, int i13) {
        if (i10 >= 35 && i11 > 0 && i12 > 0 && i13 > 0) {
            return RangesKt.coerceIn(i12 - (i13 - i11), 0, i11);
        }
        return 0;
    }

    public static final int windowBottomPx(View view) {
        Context context;
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (Build.VERSION.SDK_INT < 30 || (context = view.getContext()) == null || (windowManager = (WindowManager) context.getSystemService(WindowManager.class)) == null) {
            return 0;
        }
        return windowManager.getMaximumWindowMetrics().getBounds().bottom;
    }
}
