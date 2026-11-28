package net.one97.paytm.passbook.budget.presentation.ui.screens;

import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.NUIvmoc;
import androidx.compose.foundation.layout.PI2oT3rO;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.focus.LksRT6;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.Lx1jI;
import androidx.compose.ui.text.style.U080F;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.budget.presentation.ui.components.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Wg.LNd998w njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public AAnYcst(Wg.LNd998w lNd998w, Function0 function0) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = function0;
        }

        public static final Unit eLbhX59K(Wg.LNd998w lNd998w, Function0 function0) {
            if (!StringsKt.isBlank(lNd998w.eLbhX59K())) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1232806834, i10, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetSetupScreen.<anonymous> (BudgetSetupScreen.kt:64)");
            }
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_proceed, sFMiYa, 0);
            boolean zOZ7qYn = this.njNibPNp.oZ7qYn();
            sFMiYa.rJCQt16(-2007350036);
            boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp) | sFMiYa.mTWLV(this.vo5p9AUA);
            final Wg.LNd998w lNd998w = this.njNibPNp;
            final Function0 function0 = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.AAnYcst.eLbhX59K(lNd998w, function0);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            AfGFIA.mK94T(strAXYSYCVY, true, zOZ7qYn, (Function0) objSgXstV, null, sFMiYa, 48, 16);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ LksRT6 $focusRequester;
        final /* synthetic */ Wg.LNd998w $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Wg.LNd998w lNd998w, LksRT6 lksRT6, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$state = lNd998w;
            this.$focusRequester = lksRT6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$state, this.$focusRequester, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$state.ivfTYNl()) {
                this.$focusRequester.dUI84();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ LksRT6 gmzPK;
        public final /* synthetic */ Wg.LNd998w njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;
        public final /* synthetic */ androidx.compose.ui.text.LNd998w zYD7SXW6;

        public RFQ3AA8(Wg.LNd998w lNd998w, Function1 function1, LksRT6 lksRT6, androidx.compose.ui.text.LNd998w lNd998w2) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = function1;
            this.gmzPK = lksRT6;
            this.zYD7SXW6 = lNd998w2;
        }

        public final void eszJ2B0a(NUIvmoc BudgetScreenScaffold, SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(BudgetScreenScaffold, "$this$BudgetScreenScaffold");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-725820477, i10, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetSetupScreen.<anonymous> (BudgetSetupScreen.kt:75)");
            }
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(52)), sFMiYa, 6);
            AfGFIA.gA0EO(this.njNibPNp.eLbhX59K(), this.vo5p9AUA, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_setup_spend_limit_label, sFMiYa, 0), null, this.gmzPK, this.zYD7SXW6, fxz8mb.GU39Hcg.qLLw0g(8), sFMiYa, 1597440, 8);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((NUIvmoc) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void aXYSYCVY(final Wg.LNd998w state, final Function1 onAmountChanged, final Function0 onProceed, final Function0 onBackPressed, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onAmountChanged, "onAmountChanged");
        Intrinsics.checkNotNullParameter(onProceed, "onProceed");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2108197382);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onAmountChanged) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onProceed) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onBackPressed) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-2108197382, i11, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetSetupScreen (BudgetSetupScreen.kt:31)");
            }
            sFMiYaMK94T.rJCQt16(47061271);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            LksRT6 lksRT6 = (LksRT6) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf = Boolean.valueOf(state.ivfTYNl());
            sFMiYaMK94T.rJCQt16(47069567);
            boolean z10 = (i11 & 14) == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = null;
            if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(state, lksRT6, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(47077839);
            if (!state.dUI84() && state.osx7Pl0E() && state.zDWsfFRp() != null) {
                String strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(MathKt.roundToLong(state.zDWsfFRp().doubleValue()));
                if (strOsx7Pl0E == null) {
                    strOsx7Pl0E = "";
                }
                String str = "₹" + strOsx7Pl0E;
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_setup_avg_spend_caption, sFMiYaMK94T, 0);
                androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR2.zPJpxWz(StringsKt.substringBefore$default(strAXYSYCVY, "%1$s", (String) null, 2, (Object) null));
                int iMTWLV = mY3jR2.mTWLV(new EY5bX(0L, 0L, ZKBAd.vo5p9AUA.aXYSYCVY(), (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null));
                try {
                    mY3jR2.zPJpxWz(str);
                    Unit unit = Unit.INSTANCE;
                    mY3jR2.uTIfLNK0(iMTWLV);
                    mY3jR2.zPJpxWz(StringsKt.substringAfter$default(strAXYSYCVY, "%1$s", (String) null, 2, (Object) null));
                    lNd998wRJCQt16 = mY3jR2.rJCQt16();
                } catch (Throwable th2) {
                    mY3jR2.uTIfLNK0(iMTWLV);
                    throw th2;
                }
            }
            sFMiYaMK94T.uYRSwDm();
            AfGFIA.aNB31q(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_setup_title, sFMiYaMK94T, 0), onBackPressed, PI2oT3rO.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a), 0L, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1232806834, true, new AAnYcst(state, onProceed), sFMiYaMK94T, 54), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-725820477, true, new RFQ3AA8(state, onAmountChanged, lksRT6, lNd998wRJCQt16), sFMiYaMK94T, 54), sFMiYaMK94T, ((i11 >> 6) & 112) | 221184, 8);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.eLbhX59K(state, onAmountChanged, onProceed, onBackPressed, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(Wg.LNd998w lNd998w, Function1 function1, Function0 function0, Function0 function2, int i10, SFMiYa sFMiYa, int i11) {
        aXYSYCVY(lNd998w, function1, function0, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
