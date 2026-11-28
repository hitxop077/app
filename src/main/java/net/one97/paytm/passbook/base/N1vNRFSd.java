package net.one97.paytm.passbook.base;

import androidx.compose.foundation.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function2 njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.base.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1720MY3jR implements Function2 {
            public final /* synthetic */ Function2 njNibPNp;

            public C1720MY3jR(Function2 function2) {
                this.njNibPNp = function2;
            }

            public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1316262746, i10, -1, "net.one97.paytm.passbook.base.PassbookBaseCompose.<anonymous>.<anonymous> (PassbookBaseCompose.kt:37)");
                }
                this.njNibPNp.invoke(sFMiYa, 0);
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

        public MY3jR(Function2 function2) {
            this.njNibPNp = function2;
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-421269478, i10, -1, "net.one97.paytm.passbook.base.PassbookBaseCompose.<anonymous> (PassbookBaseCompose.kt:36)");
            }
            LksRT6.eszJ2B0a(CWlPQz9u.eszJ2B0a().zDWsfFRp(AAnYcst.eszJ2B0a), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1316262746, true, new C1720MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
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

    public static final void aXYSYCVY(final Function2 content, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-966505840);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-966505840, i11, -1, "net.one97.paytm.passbook.base.PassbookBaseCompose (PassbookBaseCompose.kt:31)");
            }
            sFMiYaMK94T.rJCQt16(-920094650);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Boolean.valueOf(BgOcqi.eszJ2B0a.osx7Pl0E());
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            boolean zBooleanValue = ((Boolean) objSgXstV).booleanValue();
            sFMiYaMK94T.uYRSwDm();
            Xc.XbU7b.rjljd6i(zBooleanValue ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-421269478, true, new MY3jR(content), sFMiYaMK94T, 54), sFMiYaMK94T, 48);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.base.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N1vNRFSd.eLbhX59K(content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        aXYSYCVY(function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
