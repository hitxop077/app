package G4;

import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.W7Cnq5;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import fxz8mb.GU39Hcg;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends RecyclerView.GMtmhHQ {
    public static final int gmzPK = ComposeView.gmzPK;
    public final ComposeView njNibPNp;
    public final com.paytm.android.receivemoney.MY3jR vo5p9AUA;

    /* JADX INFO: renamed from: G4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0056MY3jR implements Function2 {
        public final /* synthetic */ boolean vo5p9AUA;

        public C0056MY3jR(boolean z10) {
            this.vo5p9AUA = z10;
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1062993618, i10, -1, "com.paytm.android.receivemoney.viewholders.ProfileDataViewHolder.bindView.<anonymous> (ProfileDataViewHolder.kt:18)");
            }
            float f10 = 12;
            JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.wtGiK9b(JQAVH.eszJ2B0a, null, false, 3, null), GU39Hcg.qLLw0g(f10), 0.0f, GU39Hcg.qLLw0g(f10), GU39Hcg.qLLw0g(f10), 2, null);
            MY3jR mY3jR = MY3jR.this;
            boolean z10 = this.vo5p9AUA;
            UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYa, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhUYRSwDm);
            W7Cnq5.MY3jR mY3jR2 = W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            mY3jR.vo5p9AUA.osx7Pl0E(z10, sFMiYa, 0);
            sFMiYa.dUI84();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(ComposeView composeView, com.paytm.android.receivemoney.MY3jR receiveMoneyManager) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(receiveMoneyManager, "receiveMoneyManager");
        this.njNibPNp = composeView;
        this.vo5p9AUA = receiveMoneyManager;
    }

    public final void bsO5Vo(boolean z10) {
        this.njNibPNp.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1062993618, true, new C0056MY3jR(z10)));
    }
}
