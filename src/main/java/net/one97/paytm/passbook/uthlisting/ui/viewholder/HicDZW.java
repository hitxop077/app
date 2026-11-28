package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import Hg.SecondPartyInfo;
import Mg.PaymentHistoryTransactionItems;
import Mh.TagDetails;
import Mh.TransactionGetTagResponse;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.compose.animation.BgOcqi;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.common.compose.ArqY6z;
import net.one97.paytm.passbook.common.compose.CuakH3s9;
import net.one97.paytm.passbook.common.compose.FtzTzIH2;
import net.one97.paytm.passbook.common.compose.PI2oT3rO;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW extends RecyclerView.GMtmhHQ {
    public Mg.U080F fdmP9GD;
    public final FtzTzIH2 gmzPK;
    public final ComposeView njNibPNp;
    public final NUIvmoc vo5p9AUA;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;
    public static final AAnYcst vskcqLTQ = new AAnYcst(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a(LayoutInflater layoutInflater, ViewGroup parent, NUIvmoc nUIvmoc, FtzTzIH2 swipeListState, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(swipeListState, "swipeListState");
            ComposeView txnItemComposeView = p324kh.RFQ3AA8.eLbhX59K(layoutInflater, parent, false).vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(txnItemComposeView, "txnItemComposeView");
            return new HicDZW(txnItemComposeView, nUIvmoc, swipeListState, z10, z11);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $itemId;
        final /* synthetic */ Function0<Unit> $onEducationAnimationShown;
        final /* synthetic */ List<p202gi.LNd998w> $swipeItems;
        final /* synthetic */ FtzTzIH2 $swipeListState;
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ HicDZW this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function0 {
            public final /* synthetic */ Function0 njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.SFMiYa vo5p9AUA;

            public MY3jR(Function0 function0, kotlinx.coroutines.SFMiYa sFMiYa) {
                this.njNibPNp = function0;
                this.vo5p9AUA = sFMiYa;
            }

            public final void eszJ2B0a() {
                this.njNibPNp.invoke();
                kotlinx.coroutines.SFMiYa sFMiYa = this.vo5p9AUA;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                eszJ2B0a();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(PaymentHistoryTransactionItems paymentHistoryTransactionItems, List<? extends p202gi.LNd998w> list, HicDZW hicDZW, FtzTzIH2 ftzTzIH2, String str, Function0<Unit> function0, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
            this.$swipeItems = list;
            this.this$0 = hicDZW;
            this.$swipeListState = ftzTzIH2;
            this.$itemId = str;
            this.$onEducationAnimationShown = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$transaction, this.$swipeItems, this.this$0, this.$swipeListState, this.$itemId, this.$onEducationAnimationShown, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c5, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r9) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.ui.viewholder.HicDZW.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, host.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_open)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ Function2 fdmP9GD;
        public final /* synthetic */ PaymentHistoryTransactionItems gmzPK;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ QwG7ExJ vskcqLTQ;
        public final /* synthetic */ Function0 xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        public N1vNRFSd(boolean z10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, int i10, Function0 function0, Function2 function2, QwG7ExJ qwG7ExJ) {
            this.vo5p9AUA = z10;
            this.gmzPK = paymentHistoryTransactionItems;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = function0;
            this.fdmP9GD = function2;
            this.vskcqLTQ = qwG7ExJ;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1631265592, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.ComposeTxnItemViewHolder.TxnRowContent.<anonymous>.<anonymous> (ComposeTxnItemViewHolder.kt:216)");
            }
            ArqY6z.ydGaB1bU(this.gmzPK, this.zYD7SXW6, false, HicDZW.this.zYD7SXW6, false, false, false, !this.vo5p9AUA, ANa7XE.rjljd6i(HicDZW.jdF33N(this.vskcqLTQ)), this.xINpNt2d, this.fdmP9GD, Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), sFMiYa, 24576, 48, 100);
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
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $highlightPlayed$delegate;
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PaymentHistoryTransactionItems paymentHistoryTransactionItems, FjjWA4N fjjWA4N, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
            this.$highlightPlayed$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$transaction, this.$highlightPlayed$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$transaction.isAnimate() && !HicDZW.nyeBEo(this.$highlightPlayed$delegate)) {
                    this.$transaction.setAnimate(false);
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(800L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HicDZW.wtGiK9b(this.$highlightPlayed$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function2 {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ PaymentHistoryTransactionItems njNibPNp;
        public final /* synthetic */ HicDZW vo5p9AUA;
        public final /* synthetic */ boolean zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ int gmzPK;
            public final /* synthetic */ PaymentHistoryTransactionItems njNibPNp;
            public final /* synthetic */ HicDZW vo5p9AUA;
            public final /* synthetic */ boolean zYD7SXW6;

            public MY3jR(PaymentHistoryTransactionItems paymentHistoryTransactionItems, HicDZW hicDZW, int i10, boolean z10) {
                this.njNibPNp = paymentHistoryTransactionItems;
                this.vo5p9AUA = hicDZW;
                this.gmzPK = i10;
                this.zYD7SXW6 = z10;
            }

            public static final Unit oZ7qYn(HicDZW hicDZW, p202gi.LNd998w item) {
                Intrinsics.checkNotNullParameter(item, "item");
                hicDZW.hOK23P5(item);
                return Unit.INSTANCE;
            }

            public static final Unit q1ORKN(HicDZW hicDZW, PaymentHistoryTransactionItems paymentHistoryTransactionItems, String tag, int i10) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                NUIvmoc nUIvmoc = hicDZW.vo5p9AUA;
                if (nUIvmoc != null) {
                    Long txnDate = paymentHistoryTransactionItems.getTxnDate();
                    nUIvmoc.dUI84(tag, i10, txnDate != null ? txnDate.longValue() : -1L);
                }
                return Unit.INSTANCE;
            }

            public static final Unit qLLw0g(HicDZW hicDZW, PaymentHistoryTransactionItems paymentHistoryTransactionItems, int i10) {
                NUIvmoc nUIvmoc = hicDZW.vo5p9AUA;
                if (nUIvmoc != null) {
                    nUIvmoc.ivfTYNl(paymentHistoryTransactionItems, i10);
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(HicDZW hicDZW) {
                NUIvmoc nUIvmoc = hicDZW.vo5p9AUA;
                if (nUIvmoc != null) {
                    NUIvmoc.MY3jR.aXYSYCVY(nUIvmoc, "listing_swipe_animation_shown", null, 2, null);
                }
                return Unit.INSTANCE;
            }

            public static final Unit uTIfLNK0(PaymentHistoryTransactionItems paymentHistoryTransactionItems, HicDZW hicDZW) {
                paymentHistoryTransactionItems.setStartDragAnim(false);
                NUIvmoc nUIvmoc = hicDZW.vo5p9AUA;
                if (nUIvmoc != null) {
                    NUIvmoc.MY3jR.ivfTYNl(nUIvmoc, null, 1, null);
                }
                return Unit.INSTANCE;
            }

            public static final Unit zPJpxWz(PaymentHistoryTransactionItems paymentHistoryTransactionItems, HicDZW hicDZW, List list) {
                NUIvmoc nUIvmoc;
                if ((!paymentHistoryTransactionItems.getShowTooltipAnim() || !p355lh.N1vNRFSd.eszJ2B0a.uYRSwDm(lh.N1vNRFSd.MY3jR.TxnSwipeItem)) && (nUIvmoc = hicDZW.vo5p9AUA) != null) {
                    nUIvmoc.eszJ2B0a(hicDZW.getBindingAdapterPosition(), paymentHistoryTransactionItems, hicDZW.pXVfQS(list));
                }
                return Unit.INSTANCE;
            }

            public final void dUI84(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(204259117, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.ComposeTxnItemViewHolder.bind.<anonymous>.<anonymous> (ComposeTxnItemViewHolder.kt:111)");
                }
                final PaymentHistoryTransactionItems paymentHistoryTransactionItems = this.njNibPNp;
                if (paymentHistoryTransactionItems != null) {
                    final HicDZW hicDZW = this.vo5p9AUA;
                    final int i11 = this.gmzPK;
                    boolean z10 = this.zYD7SXW6;
                    final List listDhljW = hicDZW.dhljW(paymentHistoryTransactionItems);
                    sFMiYa.rJCQt16(-1839280728);
                    boolean zANB31q = sFMiYa.aNB31q(hicDZW);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.JQAVH
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.XbU7b.MY3jR.oZ7qYn(hicDZW, (p202gi.LNd998w) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function1 function1 = (Function1) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-1839277245);
                    boolean zANB31q2 = sFMiYa.aNB31q(paymentHistoryTransactionItems) | sFMiYa.aNB31q(hicDZW) | sFMiYa.aNB31q(listDhljW);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.Lx1jI
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.XbU7b.MY3jR.zPJpxWz(paymentHistoryTransactionItems, hicDZW, listDhljW);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    Function0 function0 = (Function0) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-1839254061);
                    boolean zANB31q3 = sFMiYa.aNB31q(hicDZW) | sFMiYa.aNB31q(paymentHistoryTransactionItems) | sFMiYa.n84TFkA9(i11);
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.XbU7b.MY3jR.qLLw0g(hicDZW, paymentHistoryTransactionItems, i11);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    Function0 function2 = (Function0) objSgXstV3;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-1839251172);
                    boolean zANB31q4 = sFMiYa.aNB31q(hicDZW) | sFMiYa.aNB31q(paymentHistoryTransactionItems);
                    Object objSgXstV4 = sFMiYa.sgXstV();
                    if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function2() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.VVpVRy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.XbU7b.MY3jR.q1ORKN(hicDZW, paymentHistoryTransactionItems, (String) obj, ((Integer) obj2).intValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV4);
                    }
                    Function2 function3 = (Function2) objSgXstV4;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-1839245594);
                    boolean zANB31q5 = sFMiYa.aNB31q(paymentHistoryTransactionItems) | sFMiYa.aNB31q(hicDZW);
                    Object objSgXstV5 = sFMiYa.sgXstV();
                    if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.XbU7b.MY3jR.uTIfLNK0(paymentHistoryTransactionItems, hicDZW);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV5);
                    }
                    Function0 function4 = (Function0) objSgXstV5;
                    sFMiYa.uYRSwDm();
                    FtzTzIH2 ftzTzIH2 = hicDZW.gmzPK;
                    sFMiYa.rJCQt16(-1839237845);
                    boolean zANB31q6 = sFMiYa.aNB31q(hicDZW);
                    Object objSgXstV6 = sFMiYa.sgXstV();
                    if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.U080F
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.XbU7b.MY3jR.rjljd6i(hicDZW);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV6);
                    }
                    sFMiYa.uYRSwDm();
                    hicDZW.eTQUrp(paymentHistoryTransactionItems, i11, z10, listDhljW, function1, function0, function2, function3, function4, ftzTzIH2, (Function0) objSgXstV6, sFMiYa, 0, 0);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                dUI84((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public XbU7b(PaymentHistoryTransactionItems paymentHistoryTransactionItems, HicDZW hicDZW, int i10, boolean z10) {
            this.njNibPNp = paymentHistoryTransactionItems;
            this.vo5p9AUA = hicDZW;
            this.gmzPK = i10;
            this.zYD7SXW6 = z10;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1718793943, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.ComposeTxnItemViewHolder.bind.<anonymous> (ComposeTxnItemViewHolder.kt:110)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(204259117, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), sFMiYa, 54), sFMiYa, 6);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(ComposeView composeView, NUIvmoc nUIvmoc, FtzTzIH2 swipeListState, boolean z10, boolean z11) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(swipeListState, "swipeListState");
        this.njNibPNp = composeView;
        this.vo5p9AUA = nUIvmoc;
        this.gmzPK = swipeListState;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z11;
        composeView.setAccessibilityDelegate(new MY3jR());
    }

    public static final Unit fk0tr(HicDZW hicDZW, PaymentHistoryTransactionItems paymentHistoryTransactionItems, int i10, boolean z10, List list, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Function0 function4, FtzTzIH2 ftzTzIH2, Function0 function5, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        hicDZW.eTQUrp(paymentHistoryTransactionItems, i10, z10, list, function1, function0, function2, function3, function4, ftzTzIH2, function5, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), FOuNY.eszJ2B0a(i12));
        return Unit.INSTANCE;
    }

    public static final Unit jNLC3lHE(HicDZW hicDZW) {
        hicDZW.akPTh9t();
        return Unit.INSTANCE;
    }

    public static final long jdF33N(QwG7ExJ qwG7ExJ) {
        return ((ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }

    public static final boolean nyeBEo(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit oqgjooY(HicDZW hicDZW, PaymentHistoryTransactionItems paymentHistoryTransactionItems, Oh.MY3jR state) {
        Intrinsics.checkNotNullParameter(state, "state");
        hicDZW.gOqrBax(paymentHistoryTransactionItems.getSourceTxnId(), state);
        return Unit.INSTANCE;
    }

    public static final Unit rrOpSI() {
        return Unit.INSTANCE;
    }

    public static final Unit wZvYQ() {
        return Unit.INSTANCE;
    }

    public static final void wtGiK9b(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit yiLiUsMh() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0053  */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    public final void akPTh9t() {
        FragmentActivity containerActivity;
        String txnTag;
        String name;
        String strRjljd6i;
        NUIvmoc nUIvmoc = this.vo5p9AUA;
        if (nUIvmoc == null || (containerActivity = nUIvmoc.getContainerActivity()) == null) {
            return;
        }
        Mg.U080F u080f = this.fdmP9GD;
        Mg.JmXmcSi jmXmcSiELbhX59K = u080f != null ? u080f.eLbhX59K() : null;
        final PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
        if (paymentHistoryTransactionItems == null || (txnTag = paymentHistoryTransactionItems.getTxnTag()) == null || txnTag.length() == 0 || !kOOHmYh(containerActivity, paymentHistoryTransactionItems)) {
            return;
        }
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal == null || (strRjljd6i = uthLocal.rjljd6i()) == null) {
            SecondPartyInfo secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
            name = secondPartyInfo != null ? secondPartyInfo.getName() : null;
        } else {
            if (strRjljd6i.length() <= 0) {
                strRjljd6i = null;
            }
            if (strRjljd6i == null) {
                SecondPartyInfo secondPartyInfo2 = paymentHistoryTransactionItems.getSecondPartyInfo();
                name = secondPartyInfo2 != null ? secondPartyInfo2.getName() : null;
            } else {
                name = strRjljd6i;
            }
        }
        TxnTagBottomSheetV3.Companion companion = TxnTagBottomSheetV3.INSTANCE;
        FragmentManager supportFragmentManager = containerActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String txnId = paymentHistoryTransactionItems.getTxnId();
        String streamSource = paymentHistoryTransactionItems.getStreamSource();
        if (streamSource == null) {
            streamSource = "";
        }
        companion.eszJ2B0a(supportFragmentManager, txnId, streamSource, paymentHistoryTransactionItems.getTxnDate(), (384 & 16) != 0 ? "" : null, (384 & 32) != 0 ? "Edit Tag" : "Listing Edit Tag", (384 & 64) != 0 ? "" : "/uth_passbook_myaccounts", (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null, (384 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : null, (384 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : false, (384 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : name, new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.oqgjooY(this.njNibPNp, paymentHistoryTransactionItems, (Oh.MY3jR) obj);
            }
        });
    }

    public final List dhljW(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        ArrayList arrayList;
        List listRjljd6i;
        if (!this.xINpNt2d) {
            return CollectionsKt.emptyList();
        }
        NUIvmoc nUIvmoc = this.vo5p9AUA;
        if (nUIvmoc == null || (listRjljd6i = nUIvmoc.rjljd6i()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it2 = listRjljd6i.iterator();
            while (it2.hasNext()) {
                p202gi.LNd998w lNd998wHtsFy = htsFy((String) it2.next(), paymentHistoryTransactionItems);
                if (lNd998wHtsFy != null) {
                    arrayList.add(lNd998wHtsFy);
                }
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void eTQUrp(final PaymentHistoryTransactionItems paymentHistoryTransactionItems, final int i10, final boolean z10, final List list, final Function1 function1, final Function0 function0, final Function0 function2, final Function2 function3, final Function0 function4, final FtzTzIH2 ftzTzIH2, final Function0 function5, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        String str;
        Object obj;
        ?? r10;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1492185627);
        if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(list) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function0) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function2) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function3) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function4) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(ftzTzIH2) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (sFMiYaMK94T.aNB31q(function5) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        int i15 = i14;
        if ((i13 & 306783379) == 306783378 && (i15 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1492185627, i13, i15, "net.one97.paytm.passbook.uthlisting.ui.viewholder.ComposeTxnItemViewHolder.TxnRowContent (ComposeTxnItemViewHolder.kt:166)");
            }
            String txnId = paymentHistoryTransactionItems.getTxnId();
            if (txnId == null) {
                txnId = String.valueOf(i10);
            } else {
                if (txnId.length() <= 0) {
                    txnId = null;
                }
                if (txnId == null) {
                    txnId = String.valueOf(i10);
                }
            }
            sFMiYaMK94T.rJCQt16(1566298155);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(txnId);
            int i16 = i13;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
            long jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundPrimaryWeak, sFMiYaMK94T, 0);
            if (paymentHistoryTransactionItems.isAnimate() && !nyeBEo(fjjWA4N)) {
                jZDWsfFRp = jZDWsfFRp2;
            }
            QwG7ExJ qwG7ExJEszJ2B0a = BgOcqi.eszJ2B0a(jZDWsfFRp, androidx.compose.animation.core.JQAVH.uYRSwDm((!paymentHistoryTransactionItems.isAnimate() || nyeBEo(fjjWA4N)) ? 1500 : 800, 0, null, 6, null), "txnHighlight", null, sFMiYaMK94T, 384, 8);
            Boolean boolValueOf = Boolean.valueOf(paymentHistoryTransactionItems.isAnimate());
            sFMiYaMK94T.rJCQt16(1566315943);
            boolean zANB31q = sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems) | sFMiYaMK94T.mTWLV(fjjWA4N);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new RFQ3AA8(paymentHistoryTransactionItems, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.osx7Pl0E(boolValueOf, txnId, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            Boolean boolValueOf2 = Boolean.valueOf(paymentHistoryTransactionItems.getShowTooltipAnim());
            sFMiYaMK94T.rJCQt16(1566325371);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems) | sFMiYaMK94T.aNB31q(list) | sFMiYaMK94T.aNB31q(this) | ((i16 & 1879048192) == 536870912) | sFMiYaMK94T.mTWLV(txnId) | ((i15 & 14) == 4);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                str = txnId;
                obj = null;
                r10 = 1;
                LNd998w lNd998w = new LNd998w(paymentHistoryTransactionItems, list, this, ftzTzIH2, str, function5, null);
                sFMiYaMK94T.z3luKc(lNd998w);
                objSgXstV3 = lNd998w;
            } else {
                str = txnId;
                r10 = 1;
                obj = null;
            }
            sFMiYaMK94T.uYRSwDm();
            String str2 = str;
            CWlPQz9u.ivfTYNl(boolValueOf2, str2, list, (Function2) objSgXstV3, sFMiYaMK94T, (i16 >> 3) & 896);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, r10, obj);
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i17 = i16 >> 6;
            PI2oT3rO.zPJpxWz(str2, list, function1, ftzTzIH2, Wg91SLQ.oZ7qYn(mY3jR, 0.0f, r10, obj), function0, true, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1631265592, r10, new N1vNRFSd(z10, paymentHistoryTransactionItems, i10, function2, function3, qwG7ExJEszJ2B0a), sFMiYaMK94T, 54), sFMiYaMK94T, (i17 & 896) | (i17 & 112) | 102260736 | ((i16 >> 18) & 7168) | (i16 & 458752), 128);
            sFMiYaMK94T.rJCQt16(-47392302);
            if (paymentHistoryTransactionItems.getStartDragAnim()) {
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp(null, GTMLoader.eszJ2B0a.dhljW(), true, false, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.q1ORKN(bv3FS.zPJpxWz(mY3jR), CuakH3s9.eLbhX59K(), 0.0f, 2, null), "net.one97.paytm:id/hide-lottie-overlay"), ImageView.ScaleType.FIT_XY, null, function4, sFMiYaMK94T, 102433152, (i16 >> 24) & 14, 537);
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return HicDZW.fk0tr(this.njNibPNp, paymentHistoryTransactionItems, i10, z10, list, function1, function0, function2, function3, function4, ftzTzIH2, function5, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final void gOqrBax(String str, Oh.MY3jR mY3jR) {
        NUIvmoc nUIvmoc;
        FragmentActivity containerActivity;
        String tag;
        NUIvmoc nUIvmoc2;
        try {
            if (!(mY3jR instanceof Oh.MY3jR.AAnYcst)) {
                if (!(mY3jR instanceof Oh.MY3jR.C0144MY3jR) || (nUIvmoc = this.vo5p9AUA) == null || (containerActivity = nUIvmoc.getContainerActivity()) == null) {
                    return;
                }
                Ph.LNd998w.uTIfLNK0(containerActivity, ((Oh.MY3jR.C0144MY3jR) mY3jR).eszJ2B0a(), new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HicDZW.jNLC3lHE(this.njNibPNp);
                    }
                });
                return;
            }
            TagDetails tagDetails = (TagDetails) CollectionsKt.getOrNull(((Oh.MY3jR.AAnYcst) mY3jR).eszJ2B0a(), 0);
            if (tagDetails == null || (tag = tagDetails.getTag()) == null || (nUIvmoc2 = this.vo5p9AUA) == null) {
                return;
            }
            nUIvmoc2.eLbhX59K(str, tag);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void hOK23P5(p202gi.LNd998w lNd998w) {
        NUIvmoc nUIvmoc;
        if (lNd998w instanceof p202gi.LNd998w.C1381LNd998w) {
            Mg.U080F u080f = this.fdmP9GD;
            if (u080f != null && (nUIvmoc = this.vo5p9AUA) != null) {
                nUIvmoc.oZ7qYn(u080f, getBindingAdapterPosition(), new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HicDZW.yiLiUsMh();
                    }
                });
            }
        } else {
            m7KrVcu(lNd998w);
        }
        this.gmzPK.eLbhX59K();
    }

    public final p202gi.LNd998w htsFy(String str, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String repeatPaymentUrl;
        gi.LNd998w.AAnYcst aAnYcst = gi.LNd998w.AAnYcst.eszJ2B0a;
        if (Intrinsics.areEqual(str, aAnYcst.getName())) {
            return aAnYcst;
        }
        p202gi.LNd998w.C1381LNd998w c1381LNd998w = p202gi.LNd998w.C1381LNd998w.eszJ2B0a;
        if (Intrinsics.areEqual(str, c1381LNd998w.getName())) {
            return c1381LNd998w;
        }
        gi.LNd998w.MY3jR mY3jR = gi.LNd998w.MY3jR.eszJ2B0a;
        if (Intrinsics.areEqual(str, mY3jR.getName())) {
            String txnTag = paymentHistoryTransactionItems.getTxnTag();
            if (txnTag == null || txnTag.length() == 0) {
                return null;
            }
            return mY3jR;
        }
        Integer txnIndicator = paymentHistoryTransactionItems.getTxnIndicator();
        if (!Intrinsics.areEqual(str, new gi.LNd998w.RFQ3AA8(txnIndicator != null ? txnIndicator.intValue() : -1).getName()) || (repeatPaymentUrl = paymentHistoryTransactionItems.getRepeatPaymentUrl()) == null || repeatPaymentUrl.length() == 0) {
            return null;
        }
        Integer txnIndicator2 = paymentHistoryTransactionItems.getTxnIndicator();
        return new gi.LNd998w.RFQ3AA8(txnIndicator2 != null ? txnIndicator2.intValue() : -1);
    }

    public final boolean kOOHmYh(FragmentActivity fragmentActivity, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        long jFDw2PHn = ((long) GTMLoader.eszJ2B0a.fDw2PHn()) * BonusExtensionDefaults.MILLIS_PER_DAY;
        Long txnDate = paymentHistoryTransactionItems.getTxnDate();
        if (net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a() - (txnDate != null ? txnDate.longValue() : -1L) <= jFDw2PHn) {
            return true;
        }
        Ph.LNd998w.uTIfLNK0(fragmentActivity, new Oh.RFQ3AA8.MY3jR("", null, new TransactionGetTagResponse(0, fragmentActivity.getString(net.one97.paytm.passbook.Gyx10a.pb_edit_tag_days_limit_error), null, null, null, Boolean.FALSE, 28, null), 2, null), new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.wZvYQ();
            }
        });
        return false;
    }

    public final void m7KrVcu(p202gi.LNd998w lNd998w) {
        FragmentActivity containerActivity;
        String str;
        Long txnDate;
        NUIvmoc nUIvmoc = this.vo5p9AUA;
        if (nUIvmoc == null || (containerActivity = nUIvmoc.getContainerActivity()) == null) {
            return;
        }
        if (!net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(containerActivity)) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(containerActivity);
            return;
        }
        p355lh.N1vNRFSd.eszJ2B0a.q1ORKN(lh.N1vNRFSd.MY3jR.TxnSwipeItem);
        Mg.U080F u080f = this.fdmP9GD;
        Mg.JmXmcSi jmXmcSiELbhX59K = u080f != null ? u080f.eLbhX59K() : null;
        PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
        if (lNd998w instanceof gi.LNd998w.AAnYcst) {
            Mg.U080F u080f2 = this.fdmP9GD;
            if (u080f2 != null) {
                this.vo5p9AUA.oZ7qYn(u080f2, getBindingAdapterPosition(), new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HicDZW.rrOpSI();
                    }
                });
            }
        } else if (lNd998w instanceof gi.LNd998w.RFQ3AA8) {
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getRepeatPaymentUrl() : null, containerActivity);
        } else if (lNd998w instanceof gi.LNd998w.MY3jR) {
            akPTh9t();
        }
        String strValueOf = String.valueOf((paymentHistoryTransactionItems == null || (txnDate = paymentHistoryTransactionItems.getTxnDate()) == null) ? 0L : net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue()));
        NUIvmoc nUIvmoc2 = this.vo5p9AUA;
        String lowerCase = lNd998w.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lNd998w, gi.LNd998w.AAnYcst.eszJ2B0a)) {
            str = net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eLbhX59K() ? "direct" : SFConstants.ITEM_TYPE_INTERSTITIAL_BS;
        } else {
            str = null;
        }
        nUIvmoc2.aXYSYCVY("listing_swipe_cta_clicked", CollectionsKt.arrayListOf(lowerCase, str, strValueOf, paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getTxnTag() : null, String.valueOf(paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getAmount() : null)));
    }

    public final ArrayList pXVfQS(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String lowerCase = ((p202gi.LNd998w) it2.next()).getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        return new ArrayList(arrayList);
    }

    public final void sVizei(int i10, Mg.U080F uthBaseModel, boolean z10) {
        Intrinsics.checkNotNullParameter(uthBaseModel, "uthBaseModel");
        this.fdmP9GD = uthBaseModel;
        Mg.JmXmcSi jmXmcSiELbhX59K = uthBaseModel.eLbhX59K();
        PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
        if (paymentHistoryTransactionItems != null) {
            paymentHistoryTransactionItems.getTxnId();
        }
        net.one97.paytm.passbook.utility.BgOcqi bgOcqi = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a;
        bgOcqi.eszJ2B0a();
        this.njNibPNp.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1718793943, true, new XbU7b(paymentHistoryTransactionItems, this, i10, z10)));
        if (paymentHistoryTransactionItems != null) {
            paymentHistoryTransactionItems.getTxnId();
        }
        bgOcqi.eszJ2B0a();
    }
}
