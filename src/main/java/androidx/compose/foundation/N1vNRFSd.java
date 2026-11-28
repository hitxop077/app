package androidx.compose.foundation;

import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ long $color$inlined;
        final /* synthetic */ H2DWl $shape$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(long j10, H2DWl h2DWl) {
            super(1);
            this.$color$inlined = j10;
            this.$shape$inlined = h2DWl;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ float $alpha$inlined;
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $brush$inlined;
        final /* synthetic */ H2DWl $shape$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl) {
            super(1);
            this.$alpha$inlined = f10;
            this.$brush$inlined = bcXKTU;
            this.$shape$inlined = h2DWl;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            h2DWl = LuF0Mbnr.eszJ2B0a();
        }
        if ((i10 & 4) != 0) {
            f10 = 1.0f;
        }
        return eszJ2B0a(jqavh, bcXKTU, h2DWl, f10);
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, long j10, H2DWl h2DWl) {
        return jqavh.ivfTYNl(new BackgroundElement(j10, null, 1.0f, h2DWl, Ctz0A.aXYSYCVY() ? new AAnYcst(j10, h2DWl) : Ctz0A.eszJ2B0a(), 2, null));
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl, float f10) {
        return jqavh.ivfTYNl(new BackgroundElement(0L, bcXKTU, f10, h2DWl, Ctz0A.aXYSYCVY() ? new MY3jR(f10, bcXKTU, h2DWl) : Ctz0A.eszJ2B0a(), 1, null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, long j10, H2DWl h2DWl, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            h2DWl = LuF0Mbnr.eszJ2B0a();
        }
        return eLbhX59K(jqavh, j10, h2DWl);
    }
}
