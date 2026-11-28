package net.one97.paytm.passbook.v2.home.ui.cardlist;

import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.material.HTDmd;
import androidx.compose.ui.platform.S9Hj6Bxi;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static Function3 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(902421641, false, MY3jR.njNibPNp);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final void eszJ2B0a(CPitRVD Button, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(902421641, i10, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.ComposableSingletons$PBAccountsErrorKt.lambda-1.<anonymous> (PBAccountsError.kt:61)");
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "net.one97.paytm:id/account-error-btn-text");
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.passbook_retry, sFMiYa, 0), jqavhEszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa, 48, 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((CPitRVD) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3 eszJ2B0a() {
        return aXYSYCVY;
    }
}
