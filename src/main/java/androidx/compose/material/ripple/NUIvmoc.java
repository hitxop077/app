package androidx.compose.material.ripple;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.graphics.IDClkQ0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NUIvmoc {
    public static final boolean eszJ2B0a = Intrinsics.areEqual(Build.DEVICE, "layoutlib");

    public static final RippleContainer eLbhX59K(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof RippleContainer) {
                return (RippleContainer) childAt;
            }
        }
        RippleContainer rippleContainer = new RippleContainer(viewGroup.getContext());
        viewGroup.addView(rippleContainer);
        return rippleContainer;
    }

    public static final ViewGroup ivfTYNl(View view) {
        Object obj = view;
        while (!(obj instanceof ViewGroup)) {
            ViewParent parent = ((View) obj).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            obj = parent;
        }
        return (ViewGroup) obj;
    }

    public static final androidx.compose.ui.node.JQAVH zDWsfFRp(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0) {
        return eszJ2B0a ? new RFQ3AA8(lx1jI, z10, f10, iDClkQ0, function0, null) : new AAnYcst(lx1jI, z10, f10, iDClkQ0, function0, null);
    }
}
