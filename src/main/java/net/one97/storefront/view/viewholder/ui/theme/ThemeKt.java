package net.one97.storefront.view.viewholder.ui.theme;

import androidx.compose.foundation.O5Z56VT6;
import androidx.compose.material3.I1KGSb0S;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "darkTheme", "dynamicColor", "Lkotlin/Function0;", "", "content", "AndroidmodulestorefrontTheme", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;II)V", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThemeKt {
    public static final void AndroidmodulestorefrontTheme(boolean z10, boolean z11, final Function2<? super SFMiYa, ? super Integer, Unit> content, SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean zEszJ2B0a;
        boolean z12;
        boolean z13;
        final boolean z14;
        final boolean z15;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-56105396);
        if ((i11 & 4) != 0) {
            i12 = i10 | 384;
        } else if ((i10 & 384) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(content) ? 256 : 128) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 129) == 128 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            z14 = z10;
            z15 = z11;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 1) != 0) {
                    zEszJ2B0a = O5Z56VT6.eszJ2B0a(sFMiYaMK94T, 0);
                    i12 &= -15;
                } else {
                    zEszJ2B0a = z10;
                }
                if ((i11 & 2) != 0) {
                    z13 = zEszJ2B0a;
                    z12 = true;
                } else {
                    z12 = z11;
                    z13 = zEszJ2B0a;
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                z13 = z10;
                z12 = z11;
            }
            sFMiYaMK94T.egsKh();
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-56105396, i12, -1, "net.one97.storefront.view.viewholder.ui.theme.AndroidmodulestorefrontTheme (Theme.kt:11)");
            }
            I1KGSb0S.eszJ2B0a(null, null, TypeKt.getTypography(), content, sFMiYaMK94T, ((i12 << 3) & 7168) | 384, 3);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            z14 = z13;
            z15 = z12;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: vq.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.AndroidmodulestorefrontTheme$lambda$0(z14, z15, content, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AndroidmodulestorefrontTheme$lambda$0(boolean z10, boolean z11, Function2 function2, int i10, int i11, SFMiYa sFMiYa, int i12) {
        AndroidmodulestorefrontTheme(z10, z11, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
