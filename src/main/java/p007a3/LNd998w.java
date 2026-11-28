package p007a3;

import Uc.AAnYcst;
import android.content.Context;
import androidx.compose.material.VX4rr;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.internal.RFQ3AA8;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LNd998w {
    public static final HUx1xD eszJ2B0a = LksRT6.zDWsfFRp(null, new Function0() { // from class: a3.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(LNd998w.eLbhX59K());
        }
    }, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function2 njNibPNp;

        public MY3jR(Function2 function2) {
            this.njNibPNp = function2;
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(474476536, i10, -1, "com.paytm.android.chat.ui.theme.PaytmChatTheme.<anonymous> (Theme.kt:18)");
            }
            VX4rr.eszJ2B0a(null, N1vNRFSd.eszJ2B0a(), null, this.njNibPNp, sFMiYa, 48, 5);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final boolean eLbhX59K() {
        return false;
    }

    public static final Unit ivfTYNl(Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        zDWsfFRp(function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final HUx1xD osx7Pl0E() {
        return eszJ2B0a;
    }

    public static final void zDWsfFRp(final Function2 content, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1285315384);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1285315384, i11, -1, "com.paytm.android.chat.ui.theme.PaytmChatTheme (Theme.kt:13)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Boolean.valueOf(AAnYcst.osx7Pl0E(context));
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Boolean bool = (Boolean) objSgXstV;
            bool.booleanValue();
            sFMiYaMK94T.uYRSwDm();
            LksRT6.eszJ2B0a(eszJ2B0a.zDWsfFRp(bool), RFQ3AA8.ivfTYNl(474476536, true, new MY3jR(content), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: a3.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.ivfTYNl(content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
