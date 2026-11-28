package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EmRtIy {
    public static final ViewGroup.LayoutParams eszJ2B0a = new ViewGroup.LayoutParams(-2, -2);

    public static final androidx.compose.runtime.NUIvmoc aXYSYCVY(AndroidComposeView androidComposeView, androidx.compose.runtime.O5Z56VT6 o5z56vt6, Function2 function2) {
        if (Ctz0A.aXYSYCVY()) {
            int i10 = androidx.compose.ui.SFMiYa.inspection_slot_table_set;
            if (androidComposeView.getTag(i10) == null) {
                androidComposeView.setTag(i10, Collections.newSetFromMap(new WeakHashMap()));
            }
        }
        androidx.compose.runtime.NUIvmoc nUIvmocEszJ2B0a = androidx.compose.runtime.Jg4Z0Io9.eszJ2B0a(new androidx.compose.ui.node.PI2oT3rO(androidComposeView.getRoot()), o5z56vt6);
        View view = androidComposeView.getView();
        int i11 = androidx.compose.ui.SFMiYa.wrapped_composition_tag;
        Object tag = view.getTag(i11);
        XHtY1tQ xHtY1tQ = tag instanceof XHtY1tQ ? (XHtY1tQ) tag : null;
        if (xHtY1tQ == null) {
            xHtY1tQ = new XHtY1tQ(androidComposeView, nUIvmocEszJ2B0a);
            androidComposeView.getView().setTag(i11, xHtY1tQ);
        }
        xHtY1tQ.aXYSYCVY(function2);
        if (!Intrinsics.areEqual(androidComposeView.getCoroutineContext(), o5z56vt6.oZ7qYn())) {
            androidComposeView.setCoroutineContext(o5z56vt6.oZ7qYn());
        }
        return xHtY1tQ;
    }

    public static final androidx.compose.runtime.NUIvmoc eLbhX59K(AbstractComposeView abstractComposeView, androidx.compose.runtime.O5Z56VT6 o5z56vt6, Function2 function2) {
        CPitRVD.eszJ2B0a.aXYSYCVY();
        AndroidComposeView androidComposeView = null;
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            abstractComposeView.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), o5z56vt6.oZ7qYn());
            abstractComposeView.addView(androidComposeView.getView(), eszJ2B0a);
        }
        return aXYSYCVY(androidComposeView, o5z56vt6, function2);
    }

    public static final androidx.compose.runtime.Wl27nX2 eszJ2B0a(androidx.compose.ui.node.EY5bX eY5bX, androidx.compose.runtime.O5Z56VT6 o5z56vt6) {
        return androidx.compose.runtime.Jg4Z0Io9.aXYSYCVY(new androidx.compose.ui.node.PI2oT3rO(eY5bX), o5z56vt6);
    }
}
