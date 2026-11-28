package coil.compose;

import android.content.Context;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final coil.N1vNRFSd invoke() {
            return null;
        }
    }

    public static /* synthetic */ HUx1xD aXYSYCVY(HUx1xD hUx1xD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            hUx1xD = LksRT6.osx7Pl0E(MY3jR.INSTANCE);
        }
        return eszJ2B0a(hUx1xD);
    }

    public static final coil.N1vNRFSd eLbhX59K(HUx1xD hUx1xD, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-617597678, i10, -1, "coil.compose.ImageLoaderProvidableCompositionLocal.<get-current> (LocalImageLoader.kt:49)");
        }
        coil.N1vNRFSd n1vNRFSdEszJ2B0a = (coil.N1vNRFSd) sFMiYa.gA0EO(hUx1xD);
        if (n1vNRFSdEszJ2B0a == null) {
            n1vNRFSdEszJ2B0a = coil.MY3jR.eszJ2B0a((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()));
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return n1vNRFSdEszJ2B0a;
    }

    public static HUx1xD eszJ2B0a(HUx1xD hUx1xD) {
        return hUx1xD;
    }
}
