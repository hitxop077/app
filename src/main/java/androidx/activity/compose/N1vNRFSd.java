package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.RNKsLmd;
import androidx.activity.UvR31Td;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final int eLbhX59K = 0;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final HUx1xD aXYSYCVY = LksRT6.zDWsfFRp(null, MY3jR.INSTANCE, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final RNKsLmd invoke() {
            return null;
        }
    }

    public final HTDmd aXYSYCVY(RNKsLmd rNKsLmd) {
        return aXYSYCVY.zDWsfFRp(rNKsLmd);
    }

    public final RNKsLmd eszJ2B0a(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-2068013981, i10, -1, "androidx.activity.compose.LocalOnBackPressedDispatcherOwner.<get-current> (BackHandler.kt:50)");
        }
        RNKsLmd rNKsLmdEszJ2B0a = (RNKsLmd) sFMiYa.gA0EO(aXYSYCVY);
        if (rNKsLmdEszJ2B0a == null) {
            sFMiYa.rJCQt16(544166745);
            rNKsLmdEszJ2B0a = UvR31Td.eszJ2B0a((View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g()));
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(544164296);
            sFMiYa.uYRSwDm();
        }
        if (rNKsLmdEszJ2B0a == null) {
            sFMiYa.rJCQt16(544168748);
            Object baseContext = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof RNKsLmd) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            rNKsLmdEszJ2B0a = (RNKsLmd) baseContext;
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(544164377);
            sFMiYa.uYRSwDm();
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return rNKsLmdEszJ2B0a;
    }
}
