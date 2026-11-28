package com.paytm.sprint.sdk.sdui.engine;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "isReducedMotionEnabled", "(Landroidx/compose/runtime/SFMiYa;I)Z", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AnimationEngine_androidKt {
    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    /* JADX WARN: Code duplicated, block: B:12:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final boolean isReducedMotionEnabled(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Object objM429constructorimpl;
        Boolean bool;
        boolean z10;
        Object obj;
        sFMiYa.rJCQt16(-1215962275);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1215962275, i10, -1, "com.paytm.sprint.sdk.sdui.engine.isReducedMotionEnabled (AnimationEngine.android.kt:13)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        sFMiYa.rJCQt16(-2089689307);
        boolean zMTWLV = sFMiYa.mTWLV(context);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV) {
            Result.Companion companion = Result.INSTANCE;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) < 0.01f) {
                z10 = true;
            } else {
                z10 = false;
            }
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
            bool = Boolean.FALSE;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = bool;
            }
            Boolean bool2 = (Boolean) objM429constructorimpl;
            bool2.booleanValue();
            sFMiYa.z3luKc(bool2);
            obj = bool2;
        } else {
            obj = objSgXstV;
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) < 0.01f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                bool = Boolean.FALSE;
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = bool;
                }
                Boolean bool3 = (Boolean) objM429constructorimpl;
                bool3.booleanValue();
                sFMiYa.z3luKc(bool3);
                obj = bool3;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zBooleanValue;
    }
}
