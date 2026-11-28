package net.one97.paytm.passbook.common.compose.monthlist;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.NUIvmoc;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.v2.home.ui.component.B7egvu;
import net.one97.paytm.passbook.v2.util.Jg4Z0Io9;
import net.one97.paytm.passbook.v2.util.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ AjKBk njNibPNp;

        public AAnYcst(AjKBk ajKBk) {
            this.njNibPNp = ajKBk;
        }

        public final void eszJ2B0a(List tabPositions, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1824811477, i10, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTab.<anonymous> (MonthYearTab.kt:53)");
            }
            if (N1vNRFSd.eLbhX59K(this.njNibPNp) < tabPositions.size()) {
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                jg4Z0Io9.ivfTYNl(S9Hj6Bxi.eszJ2B0a(Db8eU7XV.q1ORKN(Wg91SLQ.rjljd6i(jg4Z0Io9.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, (O5Z56VT6) tabPositions.get(N1vNRFSd.eLbhX59K(this.njNibPNp))), fxz8mb.GU39Hcg.qLLw0g(3)), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), "net.one97.paytm:id/month-tab-indicator"), 0.0f, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderPrimaryStrong, sFMiYa, 0), sFMiYa, 3072, 2);
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((List) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.passbook.v2.util.AAnYcst $items;
        final /* synthetic */ ah.AAnYcst.MY3jR $selectedMonth;
        final /* synthetic */ AjKBk $selectedTabIndex$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, ah.AAnYcst.MY3jR mY3jR, AjKBk ajKBk, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$items = aAnYcst;
            this.$selectedMonth = mY3jR;
            this.$selectedTabIndex$delegate = ajKBk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$items, this.$selectedMonth, this.$selectedTabIndex$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AjKBk ajKBk = this.$selectedTabIndex$delegate;
            net.one97.paytm.passbook.v2.util.AAnYcst<p020ah.AAnYcst> aAnYcst = this.$items;
            ah.AAnYcst.MY3jR mY3jR = this.$selectedMonth;
            int i10 = 0;
            for (p020ah.AAnYcst aAnYcst2 : aAnYcst) {
                if ((aAnYcst2 instanceof ah.AAnYcst.MY3jR) && Intrinsics.areEqual(aAnYcst2, mY3jR)) {
                    N1vNRFSd.zDWsfFRp(ajKBk, i10);
                    return Unit.INSTANCE;
                }
                i10++;
            }
            i10 = -1;
            N1vNRFSd.zDWsfFRp(ajKBk, i10);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function2 {
        public final /* synthetic */ AjKBk gmzPK;
        public final /* synthetic */ net.one97.paytm.passbook.v2.util.AAnYcst njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;
        public final /* synthetic */ ah.AAnYcst.MY3jR zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ p020ah.AAnYcst njNibPNp;
            public final /* synthetic */ ah.AAnYcst.MY3jR vo5p9AUA;

            public MY3jR(p020ah.AAnYcst aAnYcst, ah.AAnYcst.MY3jR mY3jR) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = mY3jR;
            }

            public final void eszJ2B0a(NUIvmoc PassbookCustomTab, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(PassbookCustomTab, "$this$PassbookCustomTab");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1064253532, i10, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTab.<anonymous>.<anonymous>.<anonymous> (MonthYearTab.kt:77)");
                }
                p020ah.AAnYcst aAnYcst = this.njNibPNp;
                if (aAnYcst instanceof p020ah.AAnYcst.C0273AAnYcst) {
                    sFMiYa.rJCQt16(939953926);
                    VI3TfJlk.aXYSYCVY((p020ah.AAnYcst.C0273AAnYcst) this.njNibPNp, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else {
                    if (!(aAnYcst instanceof ah.AAnYcst.MY3jR)) {
                        sFMiYa.rJCQt16(939952187);
                        sFMiYa.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYa.rJCQt16(939956133);
                    p020ah.AAnYcst aAnYcst2 = this.njNibPNp;
                    net.one97.paytm.passbook.common.compose.monthlist.RFQ3AA8.aXYSYCVY((ah.AAnYcst.MY3jR) aAnYcst2, Intrinsics.areEqual(aAnYcst2, this.vo5p9AUA), sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((NUIvmoc) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Function1 function1, AjKBk ajKBk, ah.AAnYcst.MY3jR mY3jR) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = function1;
            this.gmzPK = ajKBk;
            this.zYD7SXW6 = mY3jR;
        }

        public static final Unit eLbhX59K(p020ah.AAnYcst aAnYcst, int i10, Function1 function1, AjKBk ajKBk) {
            if (aAnYcst instanceof ah.AAnYcst.MY3jR) {
                N1vNRFSd.zDWsfFRp(ajKBk, i10);
                function1.invoke(aAnYcst);
            }
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            if ((i10 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(530947029, i10, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTab.<anonymous> (MonthYearTab.kt:66)");
            }
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst = this.njNibPNp;
            final Function1 function1 = this.vo5p9AUA;
            final AjKBk ajKBk = this.gmzPK;
            ah.AAnYcst.MY3jR mY3jR = this.zYD7SXW6;
            boolean z10 = false;
            final int i11 = 0;
            for (Object obj : aAnYcst) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final p020ah.AAnYcst aAnYcst2 = (p020ah.AAnYcst) obj;
                boolean z11 = N1vNRFSd.eLbhX59K(ajKBk) == i11 ? true : z10;
                sFMiYa2.rJCQt16(-702428744);
                boolean zANB31q = sFMiYa2.aNB31q(aAnYcst2) | sFMiYa2.n84TFkA9(i11) | sFMiYa2.mTWLV(function1);
                Object objSgXstV = sFMiYa2.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.monthlist.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return N1vNRFSd.RFQ3AA8.eLbhX59K(aAnYcst2, i11, function1, ajKBk);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV);
                }
                sFMiYa2.uYRSwDm();
                B7egvu.eLbhX59K(z11, (Function0) objSgXstV, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, z10, 3, null), "net.one97.paytm:id/month-year-tab"), false, null, 0L, 0L, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1064253532, true, new MY3jR(aAnYcst2, mY3jR), sFMiYa2, 54), sFMiYa2, 12583296, 120);
                sFMiYa2 = sFMiYa;
                i11 = i12;
                z10 = z10;
                mY3jR = mY3jR;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void aXYSYCVY(final net.one97.paytm.passbook.v2.util.AAnYcst items, final ah.AAnYcst.MY3jR mY3jR, final Function1 onMonthSelected, final androidx.compose.ui.JQAVH modifier, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1196325641);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(items) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(mY3jR) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMonthSelected) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(modifier) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1196325641, i11, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTab (MonthYearTab.kt:33)");
            }
            sFMiYaMK94T.rJCQt16(-1884839288);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = ANdw3bYe.eszJ2B0a(1);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            AjKBk ajKBk = (AjKBk) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1884836667);
            boolean z10 = ((i11 & 14) == 4) | ((i11 & 112) == 32);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(items, mY3jR, ajKBk, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(mY3jR, (Function2) objSgXstV2, sFMiYaMK94T, (i11 >> 3) & 14);
            float f10 = 0;
            sFMiYa2 = sFMiYaMK94T;
            net.one97.paytm.passbook.v2.util.U080F.aXYSYCVY(eLbhX59K(ajKBk), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(Wg91SLQ.rjljd6i(modifier, fxz8mb.GU39Hcg.qLLw0g(48)), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), LuF0Mbnr.eszJ2B0a()), "net.one97.paytm:id/month-tab-row"), fxz8mb.GU39Hcg.qLLw0g(f10), ANa7XE.aXYSYCVY.ivfTYNl(), 0L, fxz8mb.GU39Hcg.qLLw0g(f10), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1824811477, true, new AAnYcst(ajKBk), sFMiYaMK94T, 54), net.one97.paytm.passbook.common.compose.monthlist.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(530947029, true, new RFQ3AA8(items, onMonthSelected, ajKBk, mY3jR), sFMiYaMK94T, 54), sFMiYa2, 115019136, 16);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.monthlist.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return N1vNRFSd.ivfTYNl(items, mY3jR, onMonthSelected, modifier, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int eLbhX59K(AjKBk ajKBk) {
        return ajKBk.zDWsfFRp();
    }

    public static final Unit ivfTYNl(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, ah.AAnYcst.MY3jR mY3jR, Function1 function1, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aXYSYCVY(aAnYcst, mY3jR, function1, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(AjKBk ajKBk, int i10) {
        ajKBk.dUI84(i10);
    }
}
