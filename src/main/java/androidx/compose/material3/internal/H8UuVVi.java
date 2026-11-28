package androidx.compose.material3.internal;

import androidx.compose.animation.core.AjKBk;
import androidx.compose.animation.core.EY5bX;
import androidx.compose.animation.core.ROakya;
import easypay.manager.Constants;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi extends Lambda implements Function3 {
    public static final H8UuVVi INSTANCE = new H8UuVVi();

    public H8UuVVi() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
    }

    public final EY5bX invoke(ROakya.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-543659263);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-543659263, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:419)");
        }
        AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, null, 6, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return ajKBkUYRSwDm;
    }
}
