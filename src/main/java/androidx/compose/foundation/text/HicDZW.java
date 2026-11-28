package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends Lambda implements Function2 {
    final /* synthetic */ I1KGSb0S $label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(I1KGSb0S i1KGSb0S) {
        super(2);
        this.$label = i1KGSb0S;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
    }

    public final String invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1451087197);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1451087197, i10, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:98)");
        }
        String strResolvedString = this.$label.resolvedString(sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return strResolvedString;
    }
}
