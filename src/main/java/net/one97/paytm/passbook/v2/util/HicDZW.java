package net.one97.paytm.passbook.v2.util;

import androidx.compose.ui.graphics.C0PPI;
import androidx.compose.ui.graphics.FsJiNjAN;
import androidx.compose.ui.graphics.Jgaqro;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.Wg91SLQ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH dashedBorder, final float f10, final float f11, final long j10) {
        Intrinsics.checkNotNullParameter(dashedBorder, "$this$dashedBorder");
        return androidx.compose.ui.draw.Lx1jI.aXYSYCVY(dashedBorder, new Function1() { // from class: net.one97.paytm.passbook.v2.util.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.eLbhX59K(f10, f11, j10, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            }
        });
    }

    public static final Unit eLbhX59K(float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.XbU7b drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Wg91SLQ wg91SLQZDWsfFRp = drawBehind.oG3PNj().zDWsfFRp();
        PEHS84h pEHS84hEszJ2B0a = FsJiNjAN.eszJ2B0a();
        pEHS84hEszJ2B0a.mK94T(drawBehind.wsnPLH(f10));
        pEHS84hEszJ2B0a.rtsRj(j10);
        pEHS84hEszJ2B0a.eImdmIyv(Jgaqro.eszJ2B0a.aXYSYCVY());
        pEHS84hEszJ2B0a.wtGiK9b(C0PPI.eszJ2B0a.eszJ2B0a(new float[]{8.0f, 8.0f}, 0.0f));
        wg91SLQZDWsfFRp.nyeBEo(drawBehind.wsnPLH(f10), drawBehind.wsnPLH(f10), fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) - drawBehind.wsnPLH(f10), fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) - drawBehind.wsnPLH(f10), drawBehind.wsnPLH(f11), drawBehind.wsnPLH(f11), pEHS84hEszJ2B0a);
        return Unit.INSTANCE;
    }
}
