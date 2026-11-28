package M3;

import androidx.compose.material.HUwff;
import androidx.compose.material.OhhnIqrf;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public QLaNltKD aXYSYCVY;
    public final FjjWA4N eLbhX59K = AWBQ0Hz.ivfTYNl(W7Cnq5.INFO, null, 2, null);
    public HUwff eszJ2B0a;

    public XbU7b(HUwff hUwff, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = hUwff;
        this.aXYSYCVY = qLaNltKD;
    }

    public static /* synthetic */ Object zDWsfFRp(XbU7b xbU7b, W7Cnq5 w7Cnq5, String str, String str2, OhhnIqrf ohhnIqrf, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i10 & 8) != 0) {
            ohhnIqrf = OhhnIqrf.Short;
        }
        return xbU7b.eLbhX59K(w7Cnq5, str, str3, ohhnIqrf, continuation);
    }

    public final void aXYSYCVY(W7Cnq5 w7Cnq5) {
        this.eLbhX59K.setValue(w7Cnq5);
    }

    public final Object eLbhX59K(W7Cnq5 w7Cnq5, String str, String str2, OhhnIqrf ohhnIqrf, Continuation continuation) {
        aXYSYCVY(w7Cnq5);
        HUwff hUwff = this.eszJ2B0a;
        if (hUwff == null) {
            return Unit.INSTANCE;
        }
        Object objZDWsfFRp = hUwff.zDWsfFRp(str, str2, ohhnIqrf, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final W7Cnq5 eszJ2B0a() {
        return (W7Cnq5) this.eLbhX59K.getValue();
    }
}
