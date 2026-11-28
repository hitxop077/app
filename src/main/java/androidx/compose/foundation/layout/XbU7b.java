package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ boolean $matchHeightConstraintsFirst$inlined;
        final /* synthetic */ float $ratio$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, boolean z10) {
            super(1);
            this.$ratio$inlined = f10;
            this.$matchHeightConstraintsFirst$inlined = z10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return eszJ2B0a(jqavh, f10, z10);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, boolean z10) {
        return jqavh.ivfTYNl(new AspectRatioElement(f10, z10, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new MY3jR(f10, z10) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a()));
    }
}
