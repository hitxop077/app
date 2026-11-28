package com.paytm.sprint.sdk.sdui.actions;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "getFragmentActivityFromContext", "(Landroidx/compose/runtime/SFMiYa;I)Ljava/lang/Object;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlatformContext_androidKt {
    public static final Object getFragmentActivityFromContext(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-929737061);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-929737061, i10, -1, "com.paytm.sprint.sdk.sdui.actions.getFragmentActivityFromContext (PlatformContext.android.kt:12)");
        }
        Object objGA0EO = sFMiYa.gA0EO(PlatformContextKt.getLocalFragmentActivity());
        FragmentActivity fragmentActivity = null;
        if (objGA0EO != null) {
            fragmentActivity = objGA0EO instanceof FragmentActivity ? (FragmentActivity) objGA0EO : null;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return fragmentActivity;
        }
        Context baseContext = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        if (baseContext instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) baseContext;
        } else if (!(baseContext instanceof Activity)) {
            while (baseContext != null) {
                if (baseContext instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity2 = (FragmentActivity) baseContext;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    sFMiYa.uYRSwDm();
                    return fragmentActivity2;
                }
                baseContext = baseContext instanceof ContextWrapper ? ((ContextWrapper) baseContext).getBaseContext() : null;
            }
        } else if (baseContext instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) baseContext;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return fragmentActivity;
    }
}
