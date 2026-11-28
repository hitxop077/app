package androidx.compose.runtime;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TPlO3 implements B7jyquGm {
    public kotlinx.coroutines.IDClkQ0 gmzPK;
    public final Function2 njNibPNp;
    public final kotlinx.coroutines.QLaNltKD vo5p9AUA;

    public TPlO3(CoroutineContext coroutineContext, Function2 function2) {
        this.njNibPNp = function2;
        this.vo5p9AUA = kotlinx.coroutines.YcaGN.eszJ2B0a(coroutineContext);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.gmzPK;
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(new CuakH3s9());
        }
        this.gmzPK = null;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.gmzPK;
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(new CuakH3s9());
        }
        this.gmzPK = null;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.gmzPK;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.HUx1xD.osx7Pl0E(iDClkQ0, "Old job was still running!", null, 2, null);
        }
        this.gmzPK = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, this.njNibPNp, 3, null);
    }
}
