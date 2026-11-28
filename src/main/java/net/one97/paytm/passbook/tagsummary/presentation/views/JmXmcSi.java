package net.one97.paytm.passbook.tagsummary.presentation.views;

import Mg.PaymentHistoryTransactionItems;
import android.widget.ImageView;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.AL02fFI;
import androidx.compose.ui.layout.ZnYtB8l;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.common.compose.ArqY6z;
import net.one97.paytm.passbook.common.compose.CuakH3s9;
import net.one97.paytm.passbook.common.compose.FtRxP0tp;
import net.one97.paytm.passbook.common.compose.FtzTzIH2;
import net.one97.paytm.passbook.common.compose.HUx1xD;
import net.one97.paytm.passbook.common.compose.I8loLBkM;
import net.one97.paytm.passbook.common.compose.PI2oT3rO;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $eduEvaluated$delegate;
        final /* synthetic */ int $firstTxnIndex;
        final /* synthetic */ FjjWA4N $runSwipeEducationAnimation$delegate;
        final /* synthetic */ p020ah.LNd998w $tagSummaryState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p020ah.LNd998w lNd998w, int i10, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$tagSummaryState = lNd998w;
            this.$firstTxnIndex = i10;
            this.$eduEvaluated$delegate = fjjWA4N;
            this.$runSwipeEducationAnimation$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$tagSummaryState, this.$firstTxnIndex, this.$eduEvaluated$delegate, this.$runSwipeEducationAnimation$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.$tagSummaryState instanceof ah.LNd998w.AAnYcst;
            if (!JmXmcSi.f4bPf(this.$eduEvaluated$delegate) && this.$firstTxnIndex >= 0 && !z10) {
                JmXmcSi.myMyVU(this.$eduEvaluated$delegate, true);
                Rh.AAnYcst aAnYcst = Rh.AAnYcst.eszJ2B0a;
                if (aAnYcst.osx7Pl0E()) {
                    aAnYcst.eLbhX59K();
                    JmXmcSi.jdF33N(this.$runSwipeEducationAnimation$delegate, true);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements Function1 {
        public final /* synthetic */ FjjWA4N njNibPNp;

        public Bv3FS(FjjWA4N fjjWA4N) {
            this.njNibPNp = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.ui.layout.Jg4Z0Io9 coords) {
            Intrinsics.checkNotNullParameter(coords, "coords");
            JmXmcSi.ydGaB1bU(this.njNibPNp, (int) androidx.compose.ui.layout.XR9Xco.eLbhX59K(coords).q1ORKN());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.layout.Jg4Z0Io9) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function1 {
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ Mg.JmXmcSi vo5p9AUA;

        public GU39Hcg(Function2 function2, Mg.JmXmcSi jmXmcSi) {
            this.njNibPNp = function2;
            this.vo5p9AUA = jmXmcSi;
        }

        public final void eszJ2B0a(p202gi.LNd998w swipeItem) {
            Intrinsics.checkNotNullParameter(swipeItem, "swipeItem");
            this.njNibPNp.invoke(swipeItem, this.vo5p9AUA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((p202gi.LNd998w) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Function0 {
        public final /* synthetic */ Mg.JmXmcSi gmzPK;
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public HicDZW(Function2 function2, int i10, Mg.JmXmcSi jmXmcSi) {
            this.njNibPNp = function2;
            this.vo5p9AUA = i10;
            this.gmzPK = jmXmcSi;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke(Integer.valueOf(this.vo5p9AUA), this.gmzPK);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Function2 {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ Mg.JmXmcSi njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ Function2 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function0 {
            public final /* synthetic */ Mg.JmXmcSi gmzPK;
            public final /* synthetic */ Function2 njNibPNp;
            public final /* synthetic */ int vo5p9AUA;

            public MY3jR(Function2 function2, int i10, Mg.JmXmcSi jmXmcSi) {
                this.njNibPNp = function2;
                this.vo5p9AUA = i10;
                this.gmzPK = jmXmcSi;
            }

            public final void eszJ2B0a() {
                this.njNibPNp.invoke(Integer.valueOf(this.vo5p9AUA), this.gmzPK);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                eszJ2B0a();
                return Unit.INSTANCE;
            }
        }

        public JQAVH(Mg.JmXmcSi jmXmcSi, boolean z10, int i10, Function2 function2) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = z10;
            this.gmzPK = i10;
            this.zYD7SXW6 = function2;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(436310464, i10, -1, "net.one97.paytm.passbook.tagsummary.presentation.views.TagFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TagSummaryScreen.kt:375)");
            }
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) this.njNibPNp;
            boolean z10 = !this.vo5p9AUA;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            int i11 = this.gmzPK;
            sFMiYa.rJCQt16(-594258946);
            boolean zMTWLV = sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.n84TFkA9(this.gmzPK) | sFMiYa.mTWLV(this.njNibPNp);
            Function2 function2 = this.zYD7SXW6;
            int i12 = this.gmzPK;
            Mg.JmXmcSi jmXmcSi = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(function2, i12, jmXmcSi);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            ArqY6z.ydGaB1bU(paymentHistoryTransactionItems, i11, false, false, false, false, false, z10, null, (Function0) objSgXstV, null, jqavhOZ7qYn, sFMiYa, 27648, 48, 1380);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $allowEducationTooltip$delegate;
        final /* synthetic */ boolean $isSwipeTooltipForTagDetailEnabled;
        final /* synthetic */ Function0<Unit> $onSwipeEducationInfoAnimationShown;
        final /* synthetic */ FjjWA4N $swipeEducationInfoPulseSent$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, Function0<Unit> function0, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$isSwipeTooltipForTagDetailEnabled = z10;
            this.$onSwipeEducationInfoAnimationShown = function0;
            this.$allowEducationTooltip$delegate = fjjWA4N;
            this.$swipeEducationInfoPulseSent$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$isSwipeTooltipForTagDetailEnabled, this.$onSwipeEducationInfoAnimationShown, this.$allowEducationTooltip$delegate, this.$swipeEducationInfoPulseSent$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (JmXmcSi.z3luKc(this.$allowEducationTooltip$delegate) && this.$isSwipeTooltipForTagDetailEnabled && !JmXmcSi.ceTXybVl(this.$swipeEducationInfoPulseSent$delegate)) {
                JmXmcSi.d3penA(this.$swipeEducationInfoPulseSent$delegate, true);
                this.$onSwipeEducationInfoAnimationShown.invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function0 {
        public final /* synthetic */ Mg.JmXmcSi njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public Lx1jI(Mg.JmXmcSi jmXmcSi, Function1 function1) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = function1;
        }

        public final void eszJ2B0a() {
            String txnId = ((PaymentHistoryTransactionItems) this.njNibPNp).getTxnId();
            if (txnId != null) {
                this.vo5p9AUA.invoke(txnId);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $allowEducationTooltip$delegate;
        final /* synthetic */ FjjWA4N $runSwipeEducationAnimation$delegate;
        final /* synthetic */ FjjWA4N $swipeEducationInfoPulseSent$delegate;
        final /* synthetic */ FtzTzIH2 $swipeListState;
        final /* synthetic */ p020ah.N1vNRFSd $transactionListState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(p020ah.N1vNRFSd n1vNRFSd, FtzTzIH2 ftzTzIH2, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, FjjWA4N fjjWA4N3, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$transactionListState = n1vNRFSd;
            this.$swipeListState = ftzTzIH2;
            this.$runSwipeEducationAnimation$delegate = fjjWA4N;
            this.$allowEducationTooltip$delegate = fjjWA4N2;
            this.$swipeEducationInfoPulseSent$delegate = fjjWA4N3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$transactionListState, this.$swipeListState, this.$runSwipeEducationAnimation$delegate, this.$allowEducationTooltip$delegate, this.$swipeEducationInfoPulseSent$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p020ah.N1vNRFSd n1vNRFSd = this.$transactionListState;
            if (((n1vNRFSd instanceof ah.N1vNRFSd.AAnYcst) || (n1vNRFSd instanceof ah.N1vNRFSd.MY3jR)) && JmXmcSi.wtGiK9b(this.$runSwipeEducationAnimation$delegate)) {
                JmXmcSi.jdF33N(this.$runSwipeEducationAnimation$delegate, false);
                JmXmcSi.egsKh(this.$allowEducationTooltip$delegate, false);
                JmXmcSi.d3penA(this.$swipeEducationInfoPulseSent$delegate, false);
                this.$swipeListState.eLbhX59K();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $isBottomReached;
        final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
        final /* synthetic */ p020ah.N1vNRFSd $transactionListState;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ p020ah.N1vNRFSd gmzPK;
            public final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 njNibPNp;
            public final /* synthetic */ FjjWA4N vo5p9AUA;

            public MY3jR(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, FjjWA4N fjjWA4N, p020ah.N1vNRFSd n1vNRFSd) {
                this.njNibPNp = pGzD6265;
                this.vo5p9AUA = fjjWA4N;
                this.gmzPK = n1vNRFSd;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                if (list.isEmpty() || ((androidx.compose.foundation.lazy.Bv3FS) CollectionsKt.last(list)).getIndex() != this.njNibPNp.c1pvtY().dUI84() - 1) {
                    this.vo5p9AUA.setValue(Boxing.boxBoolean(false));
                } else if (!((Boolean) this.vo5p9AUA.getValue()).booleanValue()) {
                    this.vo5p9AUA.setValue(Boxing.boxBoolean(true));
                    if (!((ah.N1vNRFSd.RFQ3AA8) this.gmzPK).osx7Pl0E()) {
                        ((ah.N1vNRFSd.RFQ3AA8) this.gmzPK).zDWsfFRp().invoke();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(p020ah.N1vNRFSd n1vNRFSd, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, FjjWA4N fjjWA4N, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$transactionListState = n1vNRFSd;
            this.$listState = pGzD6265;
            this.$isBottomReached = fjjWA4N;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List invokeSuspend$lambda$0(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
            return pGzD6265.c1pvtY().rjljd6i();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$transactionListState, this.$listState, this.$isBottomReached, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$transactionListState instanceof ah.N1vNRFSd.RFQ3AA8) {
                    final androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$listState;
                    kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.N1vNRFSd.invokeSuspend$lambda$0(pGzD6265);
                        }
                    });
                    MY3jR mY3jR = new MY3jR(this.$listState, this.$isBottomReached, this.$transactionListState);
                    this.label = 1;
                    if (hicDZWRtsRj.collect(mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $allowEducationTooltip$delegate;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $composeScope;
        final /* synthetic */ FjjWA4N $educationSwipeOpened$delegate;
        final /* synthetic */ String $firstTxnSwipeId;
        final /* synthetic */ boolean $isSwipeTooltipForTagDetailEnabled;
        final /* synthetic */ Function0<Unit> $onSwipeEducationAnimationShown;
        final /* synthetic */ FjjWA4N $runSwipeEducationAnimation$delegate;
        final /* synthetic */ FjjWA4N $swipeEducationInfoPulseSent$delegate;
        final /* synthetic */ FtzTzIH2 $swipeListState;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ FjjWA4N $runSwipeEducationAnimation$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$runSwipeEducationAnimation$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$runSwipeEducationAnimation$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long jIqeJCB = GTMLoader.eszJ2B0a.iqeJCB();
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(jIqeJCB, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JmXmcSi.jdF33N(this.$runSwipeEducationAnimation$delegate, false);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, FtzTzIH2 ftzTzIH2, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, Function0<Unit> function0, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, FjjWA4N fjjWA4N3, FjjWA4N fjjWA4N4, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$firstTxnSwipeId = str;
            this.$swipeListState = ftzTzIH2;
            this.$runSwipeEducationAnimation$delegate = fjjWA4N;
            this.$educationSwipeOpened$delegate = fjjWA4N2;
            this.$onSwipeEducationAnimationShown = function0;
            this.$isSwipeTooltipForTagDetailEnabled = z10;
            this.$composeScope = qLaNltKD;
            this.$allowEducationTooltip$delegate = fjjWA4N3;
            this.$swipeEducationInfoPulseSent$delegate = fjjWA4N4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Function0 function0, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2) {
            JmXmcSi.egsKh(fjjWA4N, true);
            function0.invoke();
            if (!z10) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(fjjWA4N2, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$firstTxnSwipeId, this.$swipeListState, this.$runSwipeEducationAnimation$delegate, this.$educationSwipeOpened$delegate, this.$onSwipeEducationAnimationShown, this.$isSwipeTooltipForTagDetailEnabled, this.$composeScope, this.$allowEducationTooltip$delegate, this.$swipeEducationInfoPulseSent$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (JmXmcSi.wtGiK9b(this.$runSwipeEducationAnimation$delegate) && this.$firstTxnSwipeId != null) {
                JmXmcSi.fk0tr(this.$educationSwipeOpened$delegate, true);
                FtzTzIH2 ftzTzIH2 = this.$swipeListState;
                String str = this.$firstTxnSwipeId;
                final Function0<Unit> function0 = this.$onSwipeEducationAnimationShown;
                final boolean z10 = this.$isSwipeTooltipForTagDetailEnabled;
                final kotlinx.coroutines.QLaNltKD qLaNltKD = this.$composeScope;
                final FjjWA4N fjjWA4N = this.$allowEducationTooltip$delegate;
                final FjjWA4N fjjWA4N2 = this.$runSwipeEducationAnimation$delegate;
                ftzTzIH2.zPJpxWz(str, new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.RFQ3AA8.invokeSuspend$lambda$0(function0, z10, qLaNltKD, fjjWA4N, fjjWA4N2);
                    }
                });
            } else if (JmXmcSi.gA0EO(this.$educationSwipeOpened$delegate) && !JmXmcSi.wtGiK9b(this.$runSwipeEducationAnimation$delegate)) {
                JmXmcSi.fk0tr(this.$educationSwipeOpened$delegate, false);
                JmXmcSi.egsKh(this.$allowEducationTooltip$delegate, false);
                JmXmcSi.d3penA(this.$swipeEducationInfoPulseSent$delegate, false);
                this.$swipeListState.eLbhX59K();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function1 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(Function2 function2, List list) {
            super(1);
            this.$key = function2;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            return this.$key.invoke(Integer.valueOf(i10), this.$items.get(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(List list) {
            super(1);
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            Mg.JmXmcSi jmXmcSi = (Mg.JmXmcSi) this.$items.get(i10);
            if (jmXmcSi instanceof PaymentHistoryTransactionItems) {
                return "txn_item";
            }
            return jmXmcSi instanceof Mg.W7Cnq5 ? "txn_header" : "txn_other";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function4 {
        final /* synthetic */ int $firstTxnIndex$inlined;
        final /* synthetic */ FjjWA4N $firstTxnTopInWindow$delegate$inlined;
        final /* synthetic */ Function1 $getSwipeItems$inlined;
        final /* synthetic */ String $hideAnimatingTxnId$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onHideAnimationFinished$inlined;
        final /* synthetic */ Function2 $onSwipeRevealedByUser$inlined;
        final /* synthetic */ Function2 $onTransactionClicked$inlined;
        final /* synthetic */ FtzTzIH2 $swipeListState$inlined;
        final /* synthetic */ p020ah.N1vNRFSd $transactionListState$inlined;
        final /* synthetic */ Function2 $wrappedOnSwipeAction$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(List list, String str, p020ah.N1vNRFSd n1vNRFSd, int i10, FjjWA4N fjjWA4N, Function1 function1, Function2 function2, FtzTzIH2 ftzTzIH2, Function2 function3, Function1 function4, Function2 function5) {
            super(4);
            this.$items = list;
            this.$hideAnimatingTxnId$inlined = str;
            this.$transactionListState$inlined = n1vNRFSd;
            this.$firstTxnIndex$inlined = i10;
            this.$firstTxnTopInWindow$delegate$inlined = fjjWA4N;
            this.$getSwipeItems$inlined = function1;
            this.$wrappedOnSwipeAction$inlined = function2;
            this.$swipeListState$inlined = ftzTzIH2;
            this.$onSwipeRevealedByUser$inlined = function3;
            this.$onHideAnimationFinished$inlined = function4;
            this.$onTransactionClicked$inlined = function5;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            if ((i11 & 6) == 0) {
                i12 = i11 | (sFMiYa2.mTWLV(rfq3aa8) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= sFMiYa2.n84TFkA9(i10) ? 32 : 16;
            }
            if ((i12 & 147) == 146 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            Mg.JmXmcSi jmXmcSi = (Mg.JmXmcSi) this.$items.get(i10);
            sFMiYa2.rJCQt16(-153456614);
            if (jmXmcSi instanceof PaymentHistoryTransactionItems) {
                sFMiYa2.rJCQt16(-153391081);
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) jmXmcSi;
                boolean zAreEqual = Intrinsics.areEqual(this.$hideAnimatingTxnId$inlined, paymentHistoryTransactionItems.getTxnId());
                boolean z10 = CollectionsKt.getOrNull(((ah.N1vNRFSd.RFQ3AA8) this.$transactionListState$inlined).ivfTYNl(), i10 + 1) instanceof Mg.W7Cnq5;
                boolean z11 = (CollectionsKt.getOrNull(((ah.N1vNRFSd.RFQ3AA8) this.$transactionListState$inlined).ivfTYNl(), i10 + (-1)) instanceof Mg.W7Cnq5) || i10 == this.$firstTxnIndex$inlined;
                sFMiYa2.rJCQt16(-1667496646);
                if (i10 == this.$firstTxnIndex$inlined) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    sFMiYa2.rJCQt16(-1667493802);
                    Object objSgXstV = sFMiYa2.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Bv3FS(this.$firstTxnTopInWindow$delegate$inlined);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    sFMiYa2.uYRSwDm();
                    jqavhEszJ2B0a = AL02fFI.eszJ2B0a(mY3jR, (Function1) objSgXstV);
                } else {
                    jqavhEszJ2B0a = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "net.one97.paytm:id/tag-txn-item").ivfTYNl(jqavhEszJ2B0a);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhIvfTYNl);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                String txnId = paymentHistoryTransactionItems.getTxnId();
                if (txnId == null) {
                    txnId = String.valueOf(i10);
                }
                List list = (List) this.$getSwipeItems$inlined.invoke(jmXmcSi);
                String str = txnId;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
                sFMiYa2.rJCQt16(-289094356);
                boolean zMTWLV = sFMiYa2.mTWLV(this.$wrappedOnSwipeAction$inlined) | sFMiYa2.mTWLV(jmXmcSi);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new GU39Hcg(this.$wrappedOnSwipeAction$inlined, jmXmcSi);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                Function1 function1 = (Function1) objSgXstV2;
                sFMiYa2.uYRSwDm();
                FtzTzIH2 ftzTzIH2 = this.$swipeListState$inlined;
                sFMiYa2.rJCQt16(-289085160);
                boolean zMTWLV2 = sFMiYa2.mTWLV(this.$onSwipeRevealedByUser$inlined) | ((((i12 & 112) ^ 48) > 32 && sFMiYa2.n84TFkA9(i10)) || (i12 & 48) == 32) | sFMiYa2.mTWLV(jmXmcSi);
                Object objSgXstV3 = sFMiYa2.sgXstV();
                if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new HicDZW(this.$onSwipeRevealedByUser$inlined, i10, jmXmcSi);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                PI2oT3rO.zPJpxWz(str, list, function1, ftzTzIH2, jqavhOZ7qYn, (Function0) objSgXstV3, true, z11, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(436310464, true, new JQAVH(jmXmcSi, z10, i10, this.$onTransactionClicked$inlined), sFMiYa2, 54), sFMiYa, 102260736, 0);
                sFMiYa2 = sFMiYa;
                sFMiYa2.rJCQt16(-289044155);
                if (zAreEqual) {
                    String strDhljW = GTMLoader.eszJ2B0a.dhljW();
                    ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(bv3FS.zPJpxWz(mY3jR2).ivfTYNl(Db8eU7XV.q1ORKN(mY3jR2, CuakH3s9.eLbhX59K(), 0.0f, 2, null)), "net.one97.paytm:id/hide-lottie-overlay");
                    sFMiYa2.rJCQt16(-289008687);
                    boolean zMTWLV3 = sFMiYa2.mTWLV(jmXmcSi) | sFMiYa2.mTWLV(this.$onHideAnimationFinished$inlined);
                    Object objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV3 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Lx1jI(jmXmcSi, this.$onHideAnimationFinished$inlined);
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp(null, strDhljW, true, false, 0, false, 0, jqavhEszJ2B0a2, scaleType, null, (Function0) objSgXstV4, sFMiYa2, 102433152, 0, 537);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else if (jmXmcSi instanceof Mg.W7Cnq5) {
                sFMiYa2.rJCQt16(-148741918);
                I8loLBkM.eLbhX59K((Mg.W7Cnq5) jmXmcSi, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), "net.one97.paytm:id/tag-txn-header"), sFMiYa2, 48, 0);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-148369081);
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements Function3 {
        public final /* synthetic */ ah.N1vNRFSd.MY3jR njNibPNp;

        public VVpVRy(ah.N1vNRFSd.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1935447896, i10, -1, "net.one97.paytm.passbook.tagsummary.presentation.views.TagFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TagSummaryScreen.kt:421)");
            }
            net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(this.njNibPNp.aXYSYCVY(), this.njNibPNp.zDWsfFRp(), this.njNibPNp.eszJ2B0a(), Integer.valueOf(this.njNibPNp.eszJ2B0a() instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.SFMiYa.no_network : net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Integer.valueOf(this.njNibPNp.eszJ2B0a() instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.Gyx10a.passbook_no_connection : net.one97.paytm.passbook.Gyx10a.pb_error_title), false, 0, 0, 192, null), null, this.njNibPNp.eLbhX59K(), sFMiYa, 0, 2);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function3 {
        public final /* synthetic */ p020ah.N1vNRFSd njNibPNp;

        public W7Cnq5(p020ah.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2111749358, i10, -1, "net.one97.paytm.passbook.tagsummary.presentation.views.TagFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TagSummaryScreen.kt:291)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Db8eU7XV.q1ORKN(mY3jR, CuakH3s9.eLbhX59K(), 0.0f, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa, 0), null, 2, null));
            p020ah.N1vNRFSd n1vNRFSd = this.njNibPNp;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhIvfTYNl);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            ah.N1vNRFSd.MY3jR mY3jR3 = (ah.N1vNRFSd.MY3jR) n1vNRFSd;
            net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(mY3jR3.aXYSYCVY(), mY3jR3.zDWsfFRp(), mY3jR3.eszJ2B0a(), Integer.valueOf(mY3jR3.eszJ2B0a() instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.SFMiYa.no_network : net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Integer.valueOf(mY3jR3.eszJ2B0a() instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.Gyx10a.passbook_no_connection : net.one97.paytm.passbook.Gyx10a.pb_error_title), true, 0, 0, 192, null), null, mY3jR3.eLbhX59K(), sFMiYa, 0, 2);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function3 {
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ p020ah.LNd998w njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public XbU7b(p020ah.LNd998w lNd998w, Function0 function0, Function0 function1) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = function0;
            this.gmzPK = function1;
        }

        public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1827606771, i10, -1, "net.one97.paytm.passbook.tagsummary.presentation.views.TagFilterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TagSummaryScreen.kt:271)");
            }
            p020ah.LNd998w lNd998w = this.njNibPNp;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            Xh.PGzD6265.zDWsfFRp(lNd998w, 0.0f, Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), this.vo5p9AUA, this.gmzPK, sFMiYa, 384, 2);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final int aNB31q(FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final Unit akPTh9t(FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, FjjWA4N fjjWA4N3) {
        jdF33N(fjjWA4N, false);
        egsKh(fjjWA4N2, false);
        d3penA(fjjWA4N3, false);
        return Unit.INSTANCE;
    }

    public static final Unit bsO5Vo(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Intrinsics.checkNotNullParameter(paymentHistoryTransactionItems, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final Unit bzHsCEa(FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 coords) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        fIz14cTt(fjjWA4N, (int) androidx.compose.ui.layout.XR9Xco.eLbhX59K(coords).q1ORKN());
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY() {
        return Unit.INSTANCE;
    }

    public static final boolean ceTXybVl(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void d3penA(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit dhljW(String str, p020ah.MY3jR mY3jR, p020ah.LNd998w lNd998w, p020ah.N1vNRFSd n1vNRFSd, Function2 function2, Function0 function0, String str2, Function1 function1, Function1 function3, Function2 function4, Function0 function5, Function0 function6, Function2 function7, FtzTzIH2 ftzTzIH2, boolean z10, Function0 function8, Function0 function9, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        oyaOvpOs(str, mY3jR, lNd998w, n1vNRFSd, function2, function0, str2, function1, function3, function4, function5, function6, function7, ftzTzIH2, z10, function8, function9, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final Unit eTQUrp(p202gi.LNd998w lNd998w, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Intrinsics.checkNotNullParameter(lNd998w, "<unused var>");
        Intrinsics.checkNotNullParameter(paymentHistoryTransactionItems, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void egsKh(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final boolean f4bPf(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void fIz14cTt(FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final void fk0tr(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final boolean gA0EO(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit gOqrBax(AjKBk ajKBk, fxz8mb.NUIvmoc nUIvmoc) {
        yiLiUsMh(ajKBk, fxz8mb.NUIvmoc.osx7Pl0E(nUIvmoc.zPJpxWz()));
        return Unit.INSTANCE;
    }

    public static final int hOK23P5(AjKBk ajKBk) {
        return ajKBk.zDWsfFRp();
    }

    public static final Unit htsFy(FjjWA4N fjjWA4N, fxz8mb.NUIvmoc nUIvmoc) {
        m7KrVcu(fjjWA4N, fxz8mb.NUIvmoc.osx7Pl0E(nUIvmoc.zPJpxWz()));
        return Unit.INSTANCE;
    }

    public static final Unit jNLC3lHE(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final void jdF33N(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit kOOHmYh(p020ah.N1vNRFSd n1vNRFSd, p020ah.LNd998w lNd998w, Function0 function0, Function0 function1, String str, int i10, FjjWA4N fjjWA4N, Function1 function2, Function2 function3, FtzTzIH2 ftzTzIH2, Function2 function4, Function1 function5, Function2 function6, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        androidx.compose.foundation.lazy.LksRT6.osx7Pl0E(LazyColumn, null, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1827606771, true, new XbU7b(lNd998w, function0, function1)), 3, null);
        if (n1vNRFSd instanceof ah.N1vNRFSd.AAnYcst) {
            androidx.compose.foundation.lazy.LksRT6.osx7Pl0E(LazyColumn, null, null, net.one97.paytm.passbook.tagsummary.presentation.views.MY3jR.eszJ2B0a.eszJ2B0a(), 3, null);
        } else if (n1vNRFSd instanceof ah.N1vNRFSd.MY3jR) {
            androidx.compose.foundation.lazy.LksRT6.osx7Pl0E(LazyColumn, null, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(2111749358, true, new W7Cnq5(n1vNRFSd)), 3, null);
        } else if (n1vNRFSd instanceof ah.N1vNRFSd.RFQ3AA8) {
            ah.N1vNRFSd.RFQ3AA8 rfq3aa8 = (ah.N1vNRFSd.RFQ3AA8) n1vNRFSd;
            ah.N1vNRFSd.MY3jR mY3jRELbhX59K = rfq3aa8.eLbhX59K();
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstIvfTYNl = rfq3aa8.ivfTYNl();
            LazyColumn.rjljd6i(aAnYcstIvfTYNl.size(), new SFMiYa(new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.wZvYQ(((Integer) obj).intValue(), (Mg.JmXmcSi) obj2);
                }
            }, aAnYcstIvfTYNl), new U080F(aAnYcstIvfTYNl), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new VI3TfJlk(aAnYcstIvfTYNl, str, n1vNRFSd, i10, fjjWA4N, function2, function3, ftzTzIH2, function4, function5, function6)));
            if (mY3jRELbhX59K != null) {
                androidx.compose.foundation.lazy.LksRT6.osx7Pl0E(LazyColumn, null, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1935447896, true, new VVpVRy(mY3jRELbhX59K)), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void m7KrVcu(FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final List mK94T(PaymentHistoryTransactionItems it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return CollectionsKt.emptyList();
    }

    public static final void myMyVU(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit n84TFkA9(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo() {
        return Unit.INSTANCE;
    }

    public static final fxz8mb.SFMiYa oqgjooY(FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, FjjWA4N fjjWA4N3, fxz8mb.LNd998w offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(0, RangesKt.coerceAtLeast(((sgXstV(fjjWA4N) - aNB31q(fjjWA4N2)) - sVizei(fjjWA4N3)) + 32, 0)));
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0162  */
    /* JADX WARN: Code duplicated, block: B:116:0x016b  */
    /* JADX WARN: Code duplicated, block: B:118:0x016f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0179  */
    /* JADX WARN: Code duplicated, block: B:121:0x017c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x018b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0192  */
    /* JADX WARN: Code duplicated, block: B:130:0x0196  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01be  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:167:0x0207  */
    /* JADX WARN: Code duplicated, block: B:171:0x0214  */
    /* JADX WARN: Code duplicated, block: B:172:0x0219  */
    /* JADX WARN: Code duplicated, block: B:174:0x021f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0225  */
    /* JADX WARN: Code duplicated, block: B:177:0x0228  */
    /* JADX WARN: Code duplicated, block: B:181:0x0232 A[PHI: r20
  0x0232: PHI (r20v8 int) = (r20v0 int), (r20v3 int), (r20v4 int) binds: [B:180:0x0230, B:188:0x0246, B:187:0x0243] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x0237  */
    /* JADX WARN: Code duplicated, block: B:185:0x023d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0243  */
    /* JADX WARN: Code duplicated, block: B:188:0x0246  */
    /* JADX WARN: Code duplicated, block: B:191:0x0255  */
    /* JADX WARN: Code duplicated, block: B:197:0x027f  */
    /* JADX WARN: Code duplicated, block: B:199:0x0286  */
    /* JADX WARN: Code duplicated, block: B:206:0x02ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:209:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:211:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:214:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:218:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:220:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:222:0x0308  */
    /* JADX WARN: Code duplicated, block: B:224:0x0316  */
    /* JADX WARN: Code duplicated, block: B:226:0x031a  */
    /* JADX WARN: Code duplicated, block: B:228:0x032c  */
    /* JADX WARN: Code duplicated, block: B:230:0x033a  */
    /* JADX WARN: Code duplicated, block: B:232:0x033e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0350  */
    /* JADX WARN: Code duplicated, block: B:236:0x035f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0363  */
    /* JADX WARN: Code duplicated, block: B:240:0x0377  */
    /* JADX WARN: Code duplicated, block: B:242:0x0386  */
    /* JADX WARN: Code duplicated, block: B:245:0x038e  */
    /* JADX WARN: Code duplicated, block: B:246:0x0396  */
    /* JADX WARN: Code duplicated, block: B:248:0x039a  */
    /* JADX WARN: Code duplicated, block: B:249:0x039c  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:254:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:256:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:258:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:260:0x03de  */
    /* JADX WARN: Code duplicated, block: B:263:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:266:0x0417  */
    /* JADX WARN: Code duplicated, block: B:267:0x0422  */
    /* JADX WARN: Code duplicated, block: B:270:0x0438  */
    /* JADX WARN: Code duplicated, block: B:273:0x045c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0473  */
    /* JADX WARN: Code duplicated, block: B:278:0x0478  */
    /* JADX WARN: Code duplicated, block: B:281:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:284:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:287:0x0501  */
    /* JADX WARN: Code duplicated, block: B:288:0x0505  */
    /* JADX WARN: Code duplicated, block: B:291:0x0526  */
    /* JADX WARN: Code duplicated, block: B:293:0x0534  */
    /* JADX WARN: Code duplicated, block: B:296:0x0557  */
    /* JADX WARN: Code duplicated, block: B:297:0x0572  */
    /* JADX WARN: Code duplicated, block: B:300:0x0598  */
    /* JADX WARN: Code duplicated, block: B:306:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:309:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:311:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:313:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:314:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:316:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:325:0x05dc A[EDGE_INSN: B:325:0x05dc->B:326:0x05dd BREAK  A[LOOP:1: B:319:0x05c8->B:324:0x05d9]] */
    /* JADX WARN: Code duplicated, block: B:329:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:335:0x0604  */
    /* JADX WARN: Code duplicated, block: B:338:0x0610  */
    /* JADX WARN: Code duplicated, block: B:340:0x0618  */
    /* JADX WARN: Code duplicated, block: B:341:0x061a  */
    /* JADX WARN: Code duplicated, block: B:342:0x061c  */
    /* JADX WARN: Code duplicated, block: B:344:0x0620  */
    /* JADX WARN: Code duplicated, block: B:345:0x0624  */
    /* JADX WARN: Code duplicated, block: B:347:0x0627  */
    /* JADX WARN: Code duplicated, block: B:350:0x0634  */
    /* JADX WARN: Code duplicated, block: B:353:0x0639  */
    /* JADX WARN: Code duplicated, block: B:354:0x063c  */
    /* JADX WARN: Code duplicated, block: B:357:0x0640  */
    /* JADX WARN: Code duplicated, block: B:359:0x0646  */
    /* JADX WARN: Code duplicated, block: B:361:0x064c  */
    /* JADX WARN: Code duplicated, block: B:362:0x064e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0652  */
    /* JADX WARN: Code duplicated, block: B:367:0x0655  */
    /* JADX WARN: Code duplicated, block: B:371:0x0674  */
    /* JADX WARN: Code duplicated, block: B:374:0x0695  */
    /* JADX WARN: Code duplicated, block: B:377:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:378:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:381:0x06da  */
    /* JADX WARN: Code duplicated, block: B:382:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:385:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:386:0x070d  */
    /* JADX WARN: Code duplicated, block: B:389:0x0724  */
    /* JADX WARN: Code duplicated, block: B:390:0x0736  */
    /* JADX WARN: Code duplicated, block: B:393:0x074d  */
    /* JADX WARN: Code duplicated, block: B:394:0x075f  */
    /* JADX WARN: Code duplicated, block: B:397:0x0776  */
    /* JADX WARN: Code duplicated, block: B:398:0x0788  */
    /* JADX WARN: Code duplicated, block: B:401:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:407:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:410:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:414:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:416:0x07c9 A[PHI: r58
  0x07c9: PHI (r58v14 androidx.compose.runtime.FjjWA4N) = (r58v3 androidx.compose.runtime.FjjWA4N), (r58v15 androidx.compose.runtime.FjjWA4N) binds: [B:415:0x07c7, B:413:0x07c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:417:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:420:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:424:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:427:0x081d  */
    /* JADX WARN: Code duplicated, block: B:433:0x082a  */
    /* JADX WARN: Code duplicated, block: B:436:0x0839  */
    /* JADX WARN: Code duplicated, block: B:440:0x0842  */
    /* JADX WARN: Code duplicated, block: B:443:0x088b  */
    /* JADX WARN: Code duplicated, block: B:447:0x0895  */
    /* JADX WARN: Code duplicated, block: B:449:0x089b A[PHI: r57
  0x089b: PHI (r57v17 net.one97.paytm.passbook.common.compose.FtzTzIH2) = (r57v8 net.one97.paytm.passbook.common.compose.FtzTzIH2), (r57v18 net.one97.paytm.passbook.common.compose.FtzTzIH2) binds: [B:448:0x0899, B:446:0x0892] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:450:0x089d  */
    /* JADX WARN: Code duplicated, block: B:453:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:454:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:457:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:461:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:464:0x091b  */
    /* JADX WARN: Code duplicated, block: B:465:0x091d  */
    /* JADX WARN: Code duplicated, block: B:468:0x0924  */
    /* JADX WARN: Code duplicated, block: B:472:0x0934  */
    /* JADX WARN: Code duplicated, block: B:475:0x0974  */
    /* JADX WARN: Code duplicated, block: B:476:0x0976  */
    /* JADX WARN: Code duplicated, block: B:479:0x097d  */
    /* JADX WARN: Code duplicated, block: B:483:0x0987  */
    /* JADX WARN: Code duplicated, block: B:486:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:487:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:490:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:493:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:499:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:506:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:508:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:511:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:514:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:520:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:523:0x0a4d A[LOOP:0: B:512:0x0a2f->B:523:0x0a4d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:524:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:530:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:531:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:534:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:540:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:543:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:545:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:548:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:551:0x0b29  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:558:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:561:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:563:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:566:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:568:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:571:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:577:0x0c03  */
    /* JADX WARN: Code duplicated, block: B:580:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:581:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:584:0x0c18  */
    /* JADX WARN: Code duplicated, block: B:585:0x0c1a  */
    /* JADX WARN: Code duplicated, block: B:588:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c2d  */
    /* JADX WARN: Code duplicated, block: B:597:0x0c36  */
    /* JADX WARN: Code duplicated, block: B:598:0x0c38  */
    /* JADX WARN: Code duplicated, block: B:601:0x0c46  */
    /* JADX WARN: Code duplicated, block: B:602:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:605:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:608:0x0c5e  */
    /* JADX WARN: Code duplicated, block: B:609:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c69 A[PHI: r8 r14
  0x0c69: PHI (r8v47 net.one97.paytm.passbook.common.compose.FtzTzIH2) = (r8v30 net.one97.paytm.passbook.common.compose.FtzTzIH2), (r8v48 net.one97.paytm.passbook.common.compose.FtzTzIH2) binds: [B:611:0x0c67, B:608:0x0c5e] A[DONT_GENERATE, DONT_INLINE]
  0x0c69: PHI (r14v69 int) = (r14v63 int), (r14v71 int) binds: [B:611:0x0c67, B:608:0x0c5e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:613:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:616:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c75  */
    /* JADX WARN: Code duplicated, block: B:620:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:621:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:624:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:625:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:628:0x0c94  */
    /* JADX WARN: Code duplicated, block: B:630:0x0c9a  */
    /* JADX WARN: Code duplicated, block: B:635:0x0d1a  */
    /* JADX WARN: Code duplicated, block: B:638:0x0d35  */
    /* JADX WARN: Code duplicated, block: B:641:0x0d7c  */
    /* JADX WARN: Code duplicated, block: B:644:0x0d88  */
    /* JADX WARN: Code duplicated, block: B:646:0x0d8e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:648:0x0d92  */
    /* JADX WARN: Code duplicated, block: B:651:0x0da3  */
    /* JADX WARN: Code duplicated, block: B:654:0x0dce  */
    /* JADX WARN: Code duplicated, block: B:655:0x0ddb  */
    /* JADX WARN: Code duplicated, block: B:658:0x0dfc  */
    /* JADX WARN: Code duplicated, block: B:662:0x0e34  */
    /* JADX WARN: Code duplicated, block: B:666:0x0e50  */
    /* JADX WARN: Code duplicated, block: B:668:0x0a29 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0a4b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:? A[RETURN, SYNTHETIC] */
    public static final void oyaOvpOs(final String tagName, final p020ah.MY3jR monthListState, final p020ah.LNd998w tagSummaryState, p020ah.N1vNRFSd n1vNRFSd, final Function2 onTransactionClicked, final Function0 onBackPressed, String str, Function1 function1, Function1 function2, Function2 function3, Function0 function0, Function0 function4, Function2 function5, FtzTzIH2 ftzTzIH2, boolean z10, Function0 function6, Function0 function7, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        int i13;
        String str2;
        Function1 function8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Function1 function9;
        Function2 function10;
        Function0 function11;
        Function0 function12;
        Function2 function13;
        FtzTzIH2 ftzTzIH2AXYSYCVY;
        boolean z11;
        Function0 function14;
        Function0 function15;
        Function0 function16;
        Function2 function17;
        Object objSgXstV;
        Object objSgXstV2;
        Object objSgXstV3;
        Object objSgXstV4;
        Object objSgXstV5;
        Object objSgXstV6;
        Object objSgXstV7;
        Object objSgXstV8;
        Object objSgXstV9;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        boolean zBooleanValue;
        Object objSgXstV10;
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        int i30;
        final String str3;
        Function2 function18;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        Function0 function19;
        Function1 function20;
        Object objSgXstV11;
        Function2 function21;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i31;
        boolean z12;
        Object objSgXstV12;
        ah.N1vNRFSd.RFQ3AA8 rfq3aa8;
        int i32;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstIvfTYNl;
        int iIntValue;
        boolean z13;
        boolean zN84TFkA9;
        Object objSgXstV13;
        ah.N1vNRFSd.RFQ3AA8 rfq3aa9;
        Mg.JmXmcSi jmXmcSi;
        PaymentHistoryTransactionItems paymentHistoryTransactionItems;
        String txnId;
        boolean z14;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstIvfTYNl2;
        String str4;
        Object objSgXstV14;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR3;
        FjjWA4N fjjWA4N;
        Object objSgXstV15;
        FjjWA4N fjjWA4N2;
        Object objSgXstV16;
        FjjWA4N fjjWA4N3;
        Object objSgXstV17;
        FjjWA4N fjjWA4N4;
        Object objSgXstV18;
        FjjWA4N fjjWA4N5;
        Object objSgXstV19;
        FjjWA4N fjjWA4N6;
        Object objSgXstV20;
        final FjjWA4N fjjWA4N7;
        Object objSgXstV21;
        FjjWA4N fjjWA4N8;
        boolean z15;
        int i33;
        FjjWA4N fjjWA4N9;
        boolean z16;
        boolean z17;
        Object objSgXstV22;
        p020ah.N1vNRFSd n1vNRFSd2;
        int i34;
        boolean z18;
        boolean zN84TFkA10;
        Object objSgXstV23;
        int i35;
        FtzTzIH2 ftzTzIH3;
        boolean z19;
        boolean z20;
        boolean zANB31q;
        Object objSgXstV24;
        Function0 function22;
        boolean z21;
        FjjWA4N fjjWA4N10;
        final FjjWA4N fjjWA4N11;
        boolean z22;
        boolean z23;
        Object objSgXstV25;
        boolean z24;
        final FjjWA4N fjjWA4N12;
        final FjjWA4N fjjWA4N13;
        boolean z25;
        Object objSgXstV26;
        final Function2 function23;
        final Function2 function24;
        final FjjWA4N fjjWA4N14;
        androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K;
        Object objSgXstV27;
        final FjjWA4N fjjWA4N15;
        FjjWA4N fjjWA4N16;
        final String strAXYSYCVY;
        Object objSgXstV28;
        int i36;
        final AjKBk ajKBk;
        boolean z26;
        Object objSgXstV29;
        FtzTzIH2 ftzTzIH4;
        boolean z27;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstIvfTYNl3;
        Iterator it2;
        Mg.JmXmcSi jmXmcSi2;
        Iterator it3;
        boolean z28;
        float fDUI84;
        boolean z29;
        boolean z30;
        boolean zMTWLV;
        Object objSgXstV30;
        androidx.compose.ui.JQAVH.MY3jR mY3jR4;
        Object objSgXstV31;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR5;
        Object objSgXstV32;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        boolean zMTWLV2;
        Object objSgXstV33;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        FtzTzIH2 ftzTzIH5;
        int i37;
        boolean z37;
        boolean z38;
        boolean z39;
        boolean z40;
        boolean z41;
        Object objSgXstV34;
        final int i38;
        final FtzTzIH2 ftzTzIH6;
        final Function0 function25;
        final Function1 function26;
        final Function2 function27;
        final Function1 function28;
        final FjjWA4N fjjWA4N17;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function29;
        final FtzTzIH2 ftzTzIH7;
        final Function2 function30;
        final Function0 function31;
        final Function1 function32;
        final Function1 function33;
        final boolean z42;
        final Function0 function34;
        final Function2 function35;
        final Function0 function36;
        final Function0 function37;
        final String str5;
        boolean z43;
        Object objSgXstV35;
        Object objSgXstV36;
        final FjjWA4N fjjWA4N18;
        Object objSgXstV37;
        OTtpwH oTtpwHNyeBEo;
        final p020ah.N1vNRFSd transactionListState = n1vNRFSd;
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(monthListState, "monthListState");
        Intrinsics.checkNotNullParameter(tagSummaryState, "tagSummaryState");
        Intrinsics.checkNotNullParameter(transactionListState, "transactionListState");
        Intrinsics.checkNotNullParameter(onTransactionClicked, "onTransactionClicked");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1990088707);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(tagName) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(monthListState) : sFMiYaMK94T.aNB31q(monthListState) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i10 & 384) == 0) {
            i13 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(tagSummaryState) : sFMiYaMK94T.aNB31q(tagSummaryState) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i13 |= (i10 & 4096) == 0 ? sFMiYaMK94T.mTWLV(transactionListState) : sFMiYaMK94T.aNB31q(transactionListState) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 16) != 0) {
            i13 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onTransactionClicked) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 32) != 0) {
            i13 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onBackPressed) ? 131072 : 65536;
        }
        int i39 = i12 & 64;
        int i40 = 1572864;
        if (i39 != 0) {
            i13 |= 1572864;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 1572864) == 0) {
                i13 |= sFMiYaMK94T.mTWLV(str2) ? 1048576 : 524288;
            }
        }
        int i41 = i12 & 128;
        if (i41 != 0) {
            i13 |= 12582912;
            function8 = function1;
        } else {
            function8 = function1;
            if ((i10 & 12582912) == 0) {
                i13 |= sFMiYaMK94T.aNB31q(function8) ? 8388608 : 4194304;
            }
        }
        int i42 = i12 & 256;
        if (i42 != 0) {
            i13 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function2) ? 67108864 : 33554432;
        }
        int i43 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i43 == 0) {
            if ((i10 & 805306368) == 0) {
                i13 |= sFMiYaMK94T.aNB31q(function3) ? 536870912 : 268435456;
            }
            i14 = i12 & RedirectTrail.MAX_SERIALIZED_LEN;
            if (i14 != 0) {
                i15 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i11 | i16;
            } else {
                i15 = i11;
            }
            i17 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i11 & 48) != 0) {
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i12 & 4096;
            if (i20 != 0) {
                i21 = i19;
                if ((i11 & 384) == 0) {
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i22 = 256;
                    } else {
                        i22 = 128;
                    }
                    i21 |= i22;
                }
                if ((i11 & 3072) != 0) {
                    i21 |= ((i12 & 8192) == 0 || !sFMiYaMK94T.mTWLV(ftzTzIH2)) ? RedirectTrail.MAX_SERIALIZED_LEN : EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i23 = i21;
                i24 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                if (i24 != 0) {
                    i25 = i23;
                    if ((i11 & 24576) == 0) {
                        i25 |= sFMiYaMK94T.rtsRj(z10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    }
                    i26 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                    if (i26 != 0) {
                        i25 |= 196608;
                    } else if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.aNB31q(function6)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i25 |= i27;
                    }
                    i28 = i12 & 65536;
                    if (i28 == 0) {
                        i25 |= i40;
                    } else if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i40 = 1048576;
                        } else {
                            i40 = 524288;
                        }
                        i25 |= i40;
                    }
                    i29 = i25;
                    if ((i13 & 306783379) != 306783378 && (599187 & i29) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        function35 = function3;
                        function30 = function5;
                        ftzTzIH7 = ftzTzIH2;
                        z42 = z10;
                        function31 = function6;
                        function37 = function7;
                        sFMiYa2 = sFMiYaMK94T;
                        str5 = str2;
                        function33 = function8;
                        function32 = function2;
                        function36 = function0;
                        function34 = function4;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i39 != 0) {
                                str2 = null;
                            }
                            if (i41 != 0) {
                                sFMiYaMK94T.rJCQt16(158838946);
                                objSgXstV8 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.AAnYcst
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JmXmcSi.n84TFkA9((String) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV8);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                function8 = (Function1) objSgXstV8;
                            }
                            if (i42 != 0) {
                                sFMiYaMK94T.rJCQt16(158841519);
                                objSgXstV7 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.AXWzg4r
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JmXmcSi.mK94T((PaymentHistoryTransactionItems) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV7);
                                }
                                function9 = (Function1) objSgXstV7;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function9 = function2;
                            }
                            if (i43 != 0) {
                                sFMiYaMK94T.rJCQt16(158844491);
                                objSgXstV6 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV6 = new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.RFQ3AA8
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return JmXmcSi.eTQUrp((p202gi.LNd998w) obj, (PaymentHistoryTransactionItems) obj2);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV6);
                                }
                                function10 = (Function2) objSgXstV6;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function10 = function3;
                            }
                            if (i14 != 0) {
                                sFMiYaMK94T.rJCQt16(158846466);
                                objSgXstV5 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.LNd998w
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JmXmcSi.nyeBEo();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV5);
                                }
                                function11 = (Function0) objSgXstV5;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function11 = function0;
                            }
                            if (i17 != 0) {
                                sFMiYaMK94T.rJCQt16(158848290);
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JmXmcSi.pXVfQS();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                function12 = (Function0) objSgXstV4;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function12 = function4;
                            }
                            if (i20 != 0) {
                                sFMiYaMK94T.rJCQt16(158851595);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV3 = new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.XbU7b
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return JmXmcSi.bsO5Vo(((Integer) obj).intValue(), (PaymentHistoryTransactionItems) obj2);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                function13 = (Function2) objSgXstV3;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function13 = function5;
                            }
                            if ((i12 & 8192) != 0) {
                                ftzTzIH2AXYSYCVY = HUx1xD.aXYSYCVY(sFMiYaMK94T, 0);
                                i29 &= -7169;
                            } else {
                                ftzTzIH2AXYSYCVY = ftzTzIH2;
                            }
                            if (i24 != 0) {
                                z11 = false;
                            } else {
                                z11 = z10;
                            }
                            i29 = i29;
                            if (i26 != 0) {
                                sFMiYaMK94T.rJCQt16(158856706);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JmXmcSi.sMxPLer();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                function14 = (Function0) objSgXstV2;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function14 = function6;
                            }
                            if (i28 != 0) {
                                sFMiYaMK94T.rJCQt16(158857826);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                Function0 function38 = function14;
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JmXmcSi.c1pvtY();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                function15 = function38;
                                function16 = (Function0) objSgXstV;
                            } else {
                                function15 = function14;
                                function16 = function7;
                            }
                            function17 = function13;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i12 & 8192) != 0) {
                                i29 &= -7169;
                            }
                            function9 = function2;
                            function10 = function3;
                            function11 = function0;
                            function12 = function4;
                            ftzTzIH2AXYSYCVY = ftzTzIH2;
                            z11 = z10;
                            function15 = function6;
                            function16 = function7;
                            function8 = function8;
                            function17 = function5;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1990088707, i13, i29, "net.one97.paytm.passbook.tagsummary.presentation.views.TagFilterScreen (TagSummaryScreen.kt:91)");
                        }
                        sFMiYaMK94T.rJCQt16(158859556);
                        objSgXstV9 = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                            objSgXstV9 = Boolean.valueOf(GTMLoader.eszJ2B0a.hLnhOuCL());
                            sFMiYaMK94T.z3luKc(objSgXstV9);
                        }
                        Boolean bool = (Boolean) objSgXstV9;
                        zBooleanValue = bool.booleanValue();
                        sFMiYaMK94T.uYRSwDm();
                        objSgXstV10 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I);
                            objSgXstV10 = aliKj1I;
                        }
                        qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV10).eszJ2B0a();
                        if (z11) {
                            i30 = net.one97.paytm.passbook.Bv3FS.surface4;
                        } else {
                            i30 = net.one97.paytm.passbook.Bv3FS.surface1;
                        }
                        str3 = str2;
                        function18 = function17;
                        long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface4, sFMiYaMK94T, 0);
                        mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        function19 = function11;
                        function20 = function8;
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i30, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(158878431);
                        objSgXstV11 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                            objSgXstV11 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.HicDZW
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JmXmcSi.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV11);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function21 = function10;
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV11, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR7.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR7.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR7.dUI84());
                        function2AXYSYCVY = mY3jR7.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR7.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        net.one97.paytm.passbook.common.compose.Db8eU7XV.zDWsfFRp(tagName, onBackPressed, sFMiYaMK94T, (i13 & 14) | ((i13 >> 12) & 112));
                        if (z11) {
                            sFMiYaMK94T.rJCQt16(-1002278363);
                            net.one97.paytm.passbook.common.compose.monthlist.JQAVH.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), sFMiYaMK94T, ((i13 >> 3) & 14) | 48, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1002115737);
                            net.one97.paytm.passbook.common.compose.monthlist.GU39Hcg.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), sFMiYaMK94T, ((i13 >> 3) & 14) | 48, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.rJCQt16(1214605877);
                        i31 = i13 & 7168;
                        if (i31 != 2048 || ((i13 & 4096) != 0 && sFMiYaMK94T.mTWLV(transactionListState))) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objSgXstV12 = sFMiYaMK94T.sgXstV();
                        if (z12 || objSgXstV12 == mY3jR.eszJ2B0a()) {
                            if (transactionListState instanceof ah.N1vNRFSd.RFQ3AA8) {
                                rfq3aa8 = (ah.N1vNRFSd.RFQ3AA8) transactionListState;
                            } else {
                                rfq3aa8 = null;
                            }
                            if (rfq3aa8 == null && (aAnYcstIvfTYNl = rfq3aa8.ivfTYNl()) != null) {
                                Iterator it4 = aAnYcstIvfTYNl.iterator();
                                i32 = 0;
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i32 = -1;
                                        break;
                                    } else if (((Mg.JmXmcSi) it4.next()) instanceof PaymentHistoryTransactionItems) {
                                        break;
                                    } else {
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = -1;
                                break;
                            }
                            objSgXstV12 = Integer.valueOf(i32);
                            sFMiYaMK94T.z3luKc(objSgXstV12);
                        }
                        iIntValue = ((Number) objSgXstV12).intValue();
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214615188);
                        if (i31 != 2048 || ((i13 & 4096) != 0 && sFMiYaMK94T.mTWLV(transactionListState))) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zN84TFkA9 = z13 | sFMiYaMK94T.n84TFkA9(iIntValue);
                        objSgXstV13 = sFMiYaMK94T.sgXstV();
                        if (zN84TFkA9 || objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            if (iIntValue >= 0) {
                                if (transactionListState instanceof ah.N1vNRFSd.RFQ3AA8) {
                                    rfq3aa9 = (ah.N1vNRFSd.RFQ3AA8) transactionListState;
                                } else {
                                    rfq3aa9 = null;
                                }
                                if (rfq3aa9 != null || (aAnYcstIvfTYNl2 = rfq3aa9.ivfTYNl()) == null) {
                                    jmXmcSi = null;
                                } else {
                                    jmXmcSi = (Mg.JmXmcSi) CollectionsKt.getOrNull(aAnYcstIvfTYNl2, iIntValue);
                                }
                                if (jmXmcSi instanceof PaymentHistoryTransactionItems) {
                                    paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) jmXmcSi;
                                } else {
                                    paymentHistoryTransactionItems = null;
                                }
                                if (paymentHistoryTransactionItems == null) {
                                    txnId = null;
                                } else {
                                    txnId = paymentHistoryTransactionItems.getTxnId();
                                    if (txnId == null) {
                                        txnId = String.valueOf(iIntValue);
                                    } else {
                                        if (txnId.length() > 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (!z14) {
                                            txnId = null;
                                        }
                                        if (txnId == null) {
                                            txnId = String.valueOf(iIntValue);
                                        }
                                    }
                                }
                            } else {
                                txnId = null;
                            }
                            sFMiYaMK94T.z3luKc(txnId);
                            objSgXstV13 = txnId;
                        }
                        str4 = (String) objSgXstV13;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214632225);
                        objSgXstV14 = sFMiYaMK94T.sgXstV();
                        mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV14 == mY3jR3.eszJ2B0a()) {
                            FjjWA4N fjjWA4NIvfTYNl = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                            objSgXstV14 = fjjWA4NIvfTYNl;
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV14;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214634497);
                        objSgXstV15 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV15 == mY3jR3.eszJ2B0a()) {
                            objSgXstV15 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV15);
                        }
                        fjjWA4N2 = (FjjWA4N) objSgXstV15;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214639809);
                        objSgXstV16 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV16 == mY3jR3.eszJ2B0a()) {
                            objSgXstV16 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV16);
                        }
                        fjjWA4N3 = (FjjWA4N) objSgXstV16;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214642305);
                        objSgXstV17 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV17 == mY3jR3.eszJ2B0a()) {
                            objSgXstV17 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV17);
                        }
                        fjjWA4N4 = (FjjWA4N) objSgXstV17;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214644321);
                        objSgXstV18 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV18 == mY3jR3.eszJ2B0a()) {
                            objSgXstV18 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV18);
                        }
                        fjjWA4N5 = (FjjWA4N) objSgXstV18;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214646557);
                        objSgXstV19 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV19 == mY3jR3.eszJ2B0a()) {
                            objSgXstV19 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV19);
                        }
                        fjjWA4N6 = (FjjWA4N) objSgXstV19;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214648637);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR3.eszJ2B0a()) {
                            objSgXstV20 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        fjjWA4N7 = (FjjWA4N) objSgXstV20;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1214650621);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == mY3jR3.eszJ2B0a()) {
                            objSgXstV21 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        fjjWA4N8 = (FjjWA4N) objSgXstV21;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf = Boolean.valueOf(wtGiK9b(fjjWA4N));
                        sFMiYaMK94T.rJCQt16(1214654417);
                        if (i31 != 2048 || ((i13 & 4096) != 0 && sFMiYaMK94T.aNB31q(transactionListState))) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        i33 = (i29 & 7168) ^ 3072;
                        boolean z44 = z15;
                        if (i33 > 2048 || !sFMiYaMK94T.mTWLV(ftzTzIH2AXYSYCVY)) {
                            fjjWA4N9 = fjjWA4N;
                            if ((i29 & 3072) != 2048) {
                                z16 = false;
                            }
                            z17 = z44 | z16;
                            objSgXstV22 = sFMiYaMK94T.sgXstV();
                            if (!z17 || objSgXstV22 == mY3jR3.eszJ2B0a()) {
                                objSgXstV22 = new MY3jR(n1vNRFSd, ftzTzIH2AXYSYCVY, fjjWA4N9, fjjWA4N3, fjjWA4N4, null);
                                n1vNRFSd2 = n1vNRFSd;
                                sFMiYaMK94T.z3luKc(objSgXstV22);
                            } else {
                                n1vNRFSd2 = n1vNRFSd;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(n1vNRFSd2, boolValueOf, (Function2) objSgXstV22, sFMiYaMK94T, (i13 >> 9) & 14);
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            sFMiYaMK94T.rJCQt16(1214671802);
                            i34 = i13 & 896;
                            if (i34 != 256 || ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(tagSummaryState))) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zN84TFkA10 = z18 | sFMiYaMK94T.n84TFkA9(iIntValue);
                            objSgXstV23 = sFMiYaMK94T.sgXstV();
                            if (!zN84TFkA10 || objSgXstV23 == mY3jR3.eszJ2B0a()) {
                                objSgXstV23 = new AAnYcst(tagSummaryState, iIntValue, fjjWA4N5, fjjWA4N9, null);
                                i35 = iIntValue;
                                sFMiYaMK94T.z3luKc(objSgXstV23);
                            } else {
                                i35 = iIntValue;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.runtime.CWlPQz9u.ivfTYNl(numValueOf, tagSummaryState, n1vNRFSd2, (Function2) objSgXstV23, sFMiYaMK94T, (i13 >> 3) & 1008);
                            Boolean boolValueOf2 = Boolean.valueOf(wtGiK9b(fjjWA4N9));
                            sFMiYaMK94T.rJCQt16(1214687740);
                            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(str4);
                            if (i33 > 2048 || !sFMiYaMK94T.mTWLV(ftzTzIH2AXYSYCVY)) {
                                ftzTzIH3 = ftzTzIH2AXYSYCVY;
                                if ((i29 & 3072) != 2048) {
                                    z19 = false;
                                }
                                boolean z45 = z19 | zMTWLV3;
                                if ((i29 & 14) == 4) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                zANB31q = z45 | z20 | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                                objSgXstV24 = sFMiYaMK94T.sgXstV();
                                if (!zANB31q || objSgXstV24 == mY3jR3.eszJ2B0a()) {
                                    FjjWA4N fjjWA4N19 = fjjWA4N9;
                                    objSgXstV24 = new RFQ3AA8(str4, ftzTzIH3, fjjWA4N19, fjjWA4N2, function19, zBooleanValue, qLaNltKDEszJ2B0a, fjjWA4N3, fjjWA4N4, null);
                                    function22 = function19;
                                    z21 = zBooleanValue;
                                    fjjWA4N10 = fjjWA4N3;
                                    fjjWA4N11 = fjjWA4N19;
                                    sFMiYaMK94T.z3luKc(objSgXstV24);
                                } else {
                                    z21 = zBooleanValue;
                                    fjjWA4N10 = fjjWA4N3;
                                    fjjWA4N11 = fjjWA4N9;
                                    function22 = function19;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                z22 = z21;
                                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf2, str4, (Function2) objSgXstV24, sFMiYaMK94T, 0);
                                Boolean boolValueOf3 = Boolean.valueOf(z3luKc(fjjWA4N10));
                                Boolean boolValueOf4 = Boolean.valueOf(ceTXybVl(fjjWA4N4));
                                sFMiYaMK94T.rJCQt16(1214722796);
                                if ((i29 & 112) == 32) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                objSgXstV25 = sFMiYaMK94T.sgXstV();
                                if (!z23 || objSgXstV25 == mY3jR3.eszJ2B0a()) {
                                    FjjWA4N fjjWA4N20 = fjjWA4N10;
                                    objSgXstV25 = new LNd998w(z22, function12, fjjWA4N20, fjjWA4N4, null);
                                    z24 = z22;
                                    fjjWA4N12 = fjjWA4N20;
                                    fjjWA4N13 = fjjWA4N4;
                                    sFMiYaMK94T.z3luKc(objSgXstV25);
                                } else {
                                    fjjWA4N12 = fjjWA4N10;
                                    fjjWA4N13 = fjjWA4N4;
                                    z24 = z22;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.runtime.CWlPQz9u.ivfTYNl(boolValueOf3, bool, boolValueOf4, (Function2) objSgXstV25, sFMiYaMK94T, 48);
                                sFMiYaMK94T.rJCQt16(1214735770);
                                if ((1879048192 & i13) == 536870912) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                objSgXstV26 = sFMiYaMK94T.sgXstV();
                                if (!z25 || objSgXstV26 == mY3jR3.eszJ2B0a()) {
                                    function23 = function21;
                                    objSgXstV26 = new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.JQAVH
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return JmXmcSi.rrOpSI(function23, fjjWA4N11, fjjWA4N12, fjjWA4N13, (p202gi.LNd998w) obj, (PaymentHistoryTransactionItems) obj2);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV26);
                                } else {
                                    function23 = function21;
                                }
                                function24 = (Function2) objSgXstV26;
                                sFMiYaMK94T.uYRSwDm();
                                fjjWA4N14 = fjjWA4N13;
                                Function2 function39 = function23;
                                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                                sFMiYaMK94T.rJCQt16(1214747137);
                                objSgXstV27 = sFMiYaMK94T.sgXstV();
                                fjjWA4N15 = fjjWA4N12;
                                if (objSgXstV27 == mY3jR3.eszJ2B0a()) {
                                    objSgXstV27 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV27);
                                }
                                fjjWA4N16 = (FjjWA4N) objSgXstV27;
                                sFMiYaMK94T.uYRSwDm();
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_list, sFMiYaMK94T, 0);
                                sFMiYaMK94T.rJCQt16(1214751872);
                                objSgXstV28 = sFMiYaMK94T.sgXstV();
                                i36 = i29;
                                if (objSgXstV28 == mY3jR3.eszJ2B0a()) {
                                    objSgXstV28 = ANdw3bYe.eszJ2B0a(0);
                                    sFMiYaMK94T.z3luKc(objSgXstV28);
                                }
                                ajKBk = (AjKBk) objSgXstV28;
                                sFMiYaMK94T.uYRSwDm();
                                sFMiYaMK94T.rJCQt16(1214754660);
                                if (i31 != 2048 || ((i13 & 4096) != 0 && sFMiYaMK94T.mTWLV(n1vNRFSd2))) {
                                    z26 = true;
                                } else {
                                    z26 = false;
                                }
                                objSgXstV29 = sFMiYaMK94T.sgXstV();
                                ftzTzIH4 = ftzTzIH3;
                                if (z26 || objSgXstV29 == mY3jR3.eszJ2B0a()) {
                                    if (n1vNRFSd2 instanceof ah.N1vNRFSd.RFQ3AA8) {
                                        aAnYcstIvfTYNl3 = ((ah.N1vNRFSd.RFQ3AA8) n1vNRFSd2).ivfTYNl();
                                        if (aAnYcstIvfTYNl3 != null || !aAnYcstIvfTYNl3.isEmpty()) {
                                            it2 = aAnYcstIvfTYNl3.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    jmXmcSi2 = (Mg.JmXmcSi) it2.next();
                                                    it3 = it2;
                                                    if (!(jmXmcSi2 instanceof PaymentHistoryTransactionItems) || (jmXmcSi2 instanceof Mg.W7Cnq5)) {
                                                        z28 = true;
                                                    } else {
                                                        z28 = false;
                                                    }
                                                    if (z28) {
                                                        z27 = true;
                                                    } else {
                                                        it2 = it3;
                                                    }
                                                }
                                            }
                                        }
                                        z27 = false;
                                    } else if (n1vNRFSd2 instanceof ah.N1vNRFSd.MY3jR) {
                                        z27 = true;
                                    } else {
                                        z27 = false;
                                    }
                                    objSgXstV29 = Boolean.valueOf(z27);
                                    sFMiYaMK94T.z3luKc(objSgXstV29);
                                }
                                boolean zBooleanValue2 = ((Boolean) objSgXstV29).booleanValue();
                                sFMiYaMK94T.uYRSwDm();
                                fDUI84 = FtRxP0tp.dUI84(pGzD6265ELbhX59K, hOK23P5(ajKBk), zBooleanValue2, sFMiYaMK94T, 0);
                                if (fxz8mb.GU39Hcg.zPJpxWz(fDUI84, fxz8mb.GU39Hcg.qLLw0g(0)) > 0) {
                                    z29 = true;
                                } else {
                                    z29 = false;
                                }
                                sFMiYaMK94T.rJCQt16(1214785293);
                                if (i31 != 2048 || ((i13 & 4096) != 0 && sFMiYaMK94T.aNB31q(n1vNRFSd2))) {
                                    z30 = true;
                                } else {
                                    z30 = false;
                                }
                                zMTWLV = z30 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                                objSgXstV30 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV || objSgXstV30 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV30 = new N1vNRFSd(n1vNRFSd2, pGzD6265ELbhX59K, fjjWA4N16, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV30);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, n1vNRFSd2, (Function2) objSgXstV30, sFMiYaMK94T, (i13 >> 6) & 112);
                                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, mY3jR4, 1.0f, false, 2, null), 0.0f, 1, null), jZDWsfFRp, null, 2, null);
                                sFMiYaMK94T.rJCQt16(1214818335);
                                objSgXstV31 = sFMiYaMK94T.sgXstV();
                                mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                                if (objSgXstV31 == mY3jR5.eszJ2B0a()) {
                                    objSgXstV31 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JmXmcSi.gOqrBax(ajKBk, (fxz8mb.NUIvmoc) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV31);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhEszJ2B0a = ZnYtB8l.eszJ2B0a(jqavhZDWsfFRp3, (Function1) objSgXstV31);
                                sFMiYaMK94T.rJCQt16(1214820681);
                                objSgXstV32 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV32 == mY3jR5.eszJ2B0a()) {
                                    objSgXstV32 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.VVpVRy
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JmXmcSi.bzHsCEa(fjjWA4N7, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV32);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = AL02fFI.eszJ2B0a(jqavhEszJ2B0a, (Function1) objSgXstV32);
                                mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.yxejkub(), false);
                                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
                                if (sFMiYaMK94T.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYaMK94T.rjljd6i();
                                if (sFMiYaMK94T.eImdmIyv()) {
                                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                                } else {
                                    sFMiYaMK94T.ivfTYNl();
                                }
                                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR8.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR8.dUI84());
                                function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
                                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR8.osx7Pl0E());
                                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null);
                                sFMiYaMK94T.rJCQt16(1116712874);
                                zMTWLV2 = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                                objSgXstV33 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV2 || objSgXstV33 == mY3jR5.eszJ2B0a()) {
                                    objSgXstV33 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.SFMiYa
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JmXmcSi.jNLC3lHE(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV33);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOsx7Pl0E3, false, (Function1) objSgXstV33, 1, null), "net.one97.paytm:id/tag-txn-list");
                                sFMiYaMK94T.rJCQt16(1116727152);
                                if (i34 != 256 || ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(tagSummaryState))) {
                                    z31 = true;
                                } else {
                                    z31 = false;
                                }
                                if ((i36 & 458752) == 131072) {
                                    z32 = true;
                                } else {
                                    z32 = false;
                                }
                                boolean z46 = z31 | z32;
                                if ((i36 & 3670016) == 1048576) {
                                    z33 = true;
                                } else {
                                    z33 = false;
                                }
                                boolean z47 = z46 | z33;
                                if (i31 != 2048 || ((i13 & 4096) != 0 && sFMiYaMK94T.aNB31q(n1vNRFSd2))) {
                                    z34 = true;
                                } else {
                                    z34 = false;
                                }
                                boolean z48 = z47 | z34;
                                if ((3670016 & i13) == 1048576) {
                                    z35 = true;
                                } else {
                                    z35 = false;
                                }
                                boolean zN84TFkA11 = z48 | z35 | sFMiYaMK94T.n84TFkA9(i35);
                                if ((234881024 & i13) == 67108864) {
                                    z36 = true;
                                } else {
                                    z36 = false;
                                }
                                boolean zMTWLV4 = zN84TFkA11 | z36 | sFMiYaMK94T.mTWLV(function24);
                                if (i33 > 2048) {
                                    ftzTzIH5 = ftzTzIH4;
                                    if (sFMiYaMK94T.mTWLV(ftzTzIH5)) {
                                        i37 = i36;
                                    }
                                    z37 = true;
                                    boolean z49 = z37 | zMTWLV4;
                                    if ((i37 & 896) == 256) {
                                        z38 = true;
                                    } else {
                                        z38 = false;
                                    }
                                    boolean z50 = z49 | z38;
                                    if ((57344 & i13) == 16384) {
                                        z39 = true;
                                    } else {
                                        z39 = false;
                                    }
                                    boolean z51 = z50 | z39;
                                    if ((29360128 & i13) == 8388608) {
                                        z40 = true;
                                    } else {
                                        z40 = false;
                                    }
                                    z41 = z51 | z40;
                                    objSgXstV34 = sFMiYaMK94T.sgXstV();
                                    if (!z41 || objSgXstV34 == mY3jR5.eszJ2B0a()) {
                                        i38 = i35;
                                        transactionListState = n1vNRFSd2;
                                        ftzTzIH6 = ftzTzIH5;
                                        function25 = function15;
                                        function26 = function9;
                                        function27 = function18;
                                        function28 = function20;
                                        fjjWA4N17 = fjjWA4N6;
                                        sFMiYa2 = sFMiYaMK94T;
                                        function29 = function16;
                                        Function1 function40 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.U080F
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return JmXmcSi.kOOHmYh(transactionListState, tagSummaryState, function25, function29, str3, i38, fjjWA4N17, function26, function24, ftzTzIH6, function27, function28, onTransactionClicked, (androidx.compose.foundation.lazy.LksRT6) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(function40);
                                        objSgXstV34 = function40;
                                    } else {
                                        transactionListState = n1vNRFSd2;
                                        ftzTzIH6 = ftzTzIH5;
                                        sFMiYa2 = sFMiYaMK94T;
                                        function25 = function15;
                                        function29 = function16;
                                        function26 = function9;
                                        function27 = function18;
                                        function28 = function20;
                                        fjjWA4N17 = fjjWA4N6;
                                        i38 = i35;
                                    }
                                    sFMiYa2.uYRSwDm();
                                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhEszJ2B0a3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV34, sFMiYa2, 0, 252);
                                    sFMiYa2.rJCQt16(1117045787);
                                    if (z29) {
                                        FtRxP0tp.eLbhX59K(fDUI84, bv3FS.dUI84(mY3jR4, mY3jR6.aXYSYCVY()), sFMiYa2, 0, 0);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    sFMiYa2.rJCQt16(1117053575);
                                    if (!(transactionListState instanceof ah.N1vNRFSd.RFQ3AA8) && ((ah.N1vNRFSd.RFQ3AA8) transactionListState).osx7Pl0E()) {
                                        net.one97.paytm.passbook.common.compose.GMtmhHQ.zDWsfFRp(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.oZ7qYn(Wg91SLQ.rjljd6i(bv3FS.dUI84(
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0d78: INVOKE 
                                              (wrap androidx.compose.ui.JQAVH:0x0d74: INVOKE 
                                              (wrap androidx.compose.ui.JQAVH:0x0d6e: INVOKE 
                                              (wrap androidx.compose.ui.JQAVH:0x0d54: INVOKE 
                                              (wrap androidx.compose.ui.JQAVH:0x0d4d: INVOKE 
                                              (wrap androidx.compose.ui.JQAVH:0x0d42: INVOKE 
                                              (r4v21 'bv3FS' androidx.compose.foundation.layout.Bv3FS)
                                              (r7v25 ?? I:??[OBJECT, ARRAY])
                                              (wrap androidx.compose.ui.RFQ3AA8:0x0d3e: INVOKE (r33v0 'mY3jR6' androidx.compose.ui.RFQ3AA8$MY3jR) VIRTUAL call: androidx.compose.ui.RFQ3AA8.MY3jR.aXYSYCVY():androidx.compose.ui.RFQ3AA8 A[MD:():androidx.compose.ui.RFQ3AA8 (m), WRAPPED] (LINE:284))
                                             INTERFACE call: androidx.compose.foundation.layout.Lx1jI.dUI84(androidx.compose.ui.JQAVH, androidx.compose.ui.RFQ3AA8):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, androidx.compose.ui.RFQ3AA8):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:284))
                                              (wrap float:0x0d49: INVOKE (24 int) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:285))
                                             STATIC call: androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH, float):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:286))
                                              (0.0f float)
                                              (1 int)
                                              (null java.lang.Object)
                                             STATIC call: androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:287))
                                              (wrap long:0x0d5b: INVOKE 
                                              (wrap int:0x0d58: SGET  A[WRAPPED] (LINE:288) Kc.AAnYcst.surface1 int)
                                              (r2v16 'sFMiYa2' androidx.compose.runtime.SFMiYa)
                                              (0 int)
                                             STATIC call: net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(int, androidx.compose.runtime.SFMiYa, int):long A[MD:(int, androidx.compose.runtime.SFMiYa, int):long (m), WRAPPED] (LINE:288))
                                              (null androidx.compose.ui.graphics.H2DWl)
                                              (2 int)
                                              (null java.lang.Object)
                                             STATIC call: androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.JQAVH, long, androidx.compose.ui.graphics.H2DWl, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, long, androidx.compose.ui.graphics.H2DWl, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:288))
                                              ("net.one97.paytm:id/txn-bottom-loader")
                                             STATIC call: androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH, java.lang.String):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, java.lang.String):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:289))
                                              (r2v16 'sFMiYa2' androidx.compose.runtime.SFMiYa)
                                              (0 int)
                                              (0 int)
                                             STATIC call: net.one97.paytm.passbook.common.compose.GMtmhHQ.zDWsfFRp(androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, int, int):void A[MD:(androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, int, int):void (m)] (LINE:290) in method: net.one97.paytm.passbook.tagsummary.presentation.views.JmXmcSi.oyaOvpOs(java.lang.String, ah.MY3jR, ah.LNd998w, ah.N1vNRFSd, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, net.one97.paytm.passbook.common.compose.FtzTzIH2, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int, int, int):void, file: classes10.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v25 ??
                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 3694
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tagsummary.presentation.views.JmXmcSi.oyaOvpOs(java.lang.String, ah.MY3jR, ah.LNd998w, ah.N1vNRFSd, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, net.one97.paytm.passbook.common.compose.FtzTzIH2, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int, int, int):void");
                                    }

                                    public static final Unit pXVfQS() {
                                        return Unit.INSTANCE;
                                    }

                                    public static final Unit rrOpSI(Function2 function2, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, FjjWA4N fjjWA4N3, p202gi.LNd998w swipeItem, PaymentHistoryTransactionItems txn) {
                                        Intrinsics.checkNotNullParameter(swipeItem, "swipeItem");
                                        Intrinsics.checkNotNullParameter(txn, "txn");
                                        Rh.AAnYcst.eszJ2B0a.zDWsfFRp();
                                        jdF33N(fjjWA4N, false);
                                        egsKh(fjjWA4N2, false);
                                        d3penA(fjjWA4N3, false);
                                        function2.invoke(swipeItem, txn);
                                        return Unit.INSTANCE;
                                    }

                                    public static final Unit sMxPLer() {
                                        return Unit.INSTANCE;
                                    }

                                    public static final int sVizei(FjjWA4N fjjWA4N) {
                                        return ((Number) fjjWA4N.getValue()).intValue();
                                    }

                                    public static final int sgXstV(FjjWA4N fjjWA4N) {
                                        return ((Number) fjjWA4N.getValue()).intValue();
                                    }

                                    public static final Object wZvYQ(int i10, Mg.JmXmcSi item) {
                                        Intrinsics.checkNotNullParameter(item, "item");
                                        if (!(item instanceof PaymentHistoryTransactionItems)) {
                                            if (!(item instanceof Mg.W7Cnq5)) {
                                                return "row_" + i10;
                                            }
                                            Mg.W7Cnq5 w7Cnq5 = (Mg.W7Cnq5) item;
                                            return "hdr_" + w7Cnq5.getTxnTimemillis() + "_" + w7Cnq5.getTxnDate();
                                        }
                                        PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) item;
                                        String sourceTxnId = paymentHistoryTransactionItems.getSourceTxnId();
                                        String str = null;
                                        if (sourceTxnId.length() <= 0) {
                                            sourceTxnId = null;
                                        }
                                        if (sourceTxnId == null) {
                                            String txnId = paymentHistoryTransactionItems.getTxnId();
                                            if (txnId.length() > 0) {
                                                str = txnId;
                                            }
                                        } else {
                                            str = sourceTxnId;
                                        }
                                        if (str == null || str.length() == 0) {
                                            return "txn_fallback_" + i10;
                                        }
                                        return "txn_" + str;
                                    }

                                    public static final boolean wtGiK9b(FjjWA4N fjjWA4N) {
                                        return ((Boolean) fjjWA4N.getValue()).booleanValue();
                                    }

                                    public static final void ydGaB1bU(FjjWA4N fjjWA4N, int i10) {
                                        fjjWA4N.setValue(Integer.valueOf(i10));
                                    }

                                    public static final void yiLiUsMh(AjKBk ajKBk, int i10) {
                                        ajKBk.dUI84(i10);
                                    }

                                    public static final boolean z3luKc(FjjWA4N fjjWA4N) {
                                        return ((Boolean) fjjWA4N.getValue()).booleanValue();
                                    }
                                }
