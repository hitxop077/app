package androidx.compose.material3.internal;

import androidx.compose.animation.core.EY5bX;
import androidx.compose.animation.core.ROakya;
import androidx.compose.animation.core.ZKBAd;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn extends Lambda implements Function3 {
    public static final IMpOqqn INSTANCE = new IMpOqqn();

    public IMpOqqn() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
    }

    public final EY5bX invoke(ROakya.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        EY5bX eY5bXUTIfLNK0;
        sFMiYa.rJCQt16(-1154662212);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1154662212, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:367)");
        }
        VVpVRy vVpVRy = VVpVRy.Focused;
        VVpVRy vVpVRy2 = VVpVRy.UnfocusedEmpty;
        if (aAnYcst.eszJ2B0a(vVpVRy, vVpVRy2)) {
            eY5bXUTIfLNK0 = androidx.compose.animation.core.JQAVH.uYRSwDm(67, 0, ZKBAd.ivfTYNl(), 2, null);
        } else {
            eY5bXUTIfLNK0 = (aAnYcst.eszJ2B0a(vVpVRy2, vVpVRy) || aAnYcst.eszJ2B0a(VVpVRy.UnfocusedNotEmpty, vVpVRy2)) ? androidx.compose.animation.core.JQAVH.uTIfLNK0(83, 67, ZKBAd.ivfTYNl()) : androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return eY5bXUTIfLNK0;
    }
}
