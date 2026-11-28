package androidx.compose.material.ripple;

import androidx.compose.foundation.YcaGN;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy implements YcaGN {
    public final boolean njNibPNp;
    public final O5Z56VT6 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ QwG7ExJ $rippleAlpha;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(QwG7ExJ qwG7ExJ) {
            super(0);
            this.$rippleAlpha = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function0
        public final W7Cnq5 invoke() {
            return (W7Cnq5) this.$rippleAlpha.getValue();
        }
    }

    public VVpVRy(boolean z10, QwG7ExJ qwG7ExJ) {
        this.njNibPNp = z10;
        this.vo5p9AUA = new O5Z56VT6(z10, new MY3jR(qwG7ExJ));
    }

    public abstract void aXYSYCVY(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, QLaNltKD qLaNltKD);

    public final void eLbhX59K(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, long j10) {
        this.vo5p9AUA.aXYSYCVY(xbU7b, Float.isNaN(f10) ? HicDZW.eszJ2B0a(xbU7b, this.njNibPNp, xbU7b.eszJ2B0a()) : xbU7b.wsnPLH(f10), j10);
    }

    public final void ivfTYNl(androidx.compose.foundation.interaction.JQAVH jqavh, QLaNltKD qLaNltKD) {
        this.vo5p9AUA.eLbhX59K(jqavh, qLaNltKD);
    }

    public abstract void zDWsfFRp(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst);
}
