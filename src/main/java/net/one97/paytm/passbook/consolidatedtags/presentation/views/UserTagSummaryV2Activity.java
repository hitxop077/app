package net.one97.paytm.passbook.consolidatedtags.presentation.views;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.SvaBAkIt;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.budget.presentation.views.BudgetActivity;
import net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2;
import net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J9\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062 \b\u0002\u0010\n\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\bj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u0003R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lnet/one97/paytm/passbook/consolidatedtags/presentation/views/UserTagSummaryV2Activity;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "<init>", "()V", "", "getUpiProfile", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "sendPulse", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", "index", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/LNd998w;", "row", "onCategoryClick", "(ILnet/one97/paytm/passbook/consolidatedtags/domain/usecase/LNd998w;)V", "onSetSpendLimitClick", "initOnActivityResult", "getStatusBarColor", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/UserTagSummaryViewModelV2;", "tagSummaryViewModel$delegate", "Lkotlin/Lazy;", "getTagSummaryViewModel", "()Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/UserTagSummaryViewModelV2;", "tagSummaryViewModel", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "startForResult", "Lby9d0b1/AAnYcst;", "lastBudgetRevision", "I", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class UserTagSummaryV2Activity extends Hilt_UserTagSummaryV2Activity {
    public static final String EXTRA_SELECTED_MONTH = "selectedMonth";
    public static final String EXTRA_SOURCE = "source";
    private by9d0b1.AAnYcst startForResult;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: tagSummaryViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tagSummaryViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(UserTagSummaryViewModelV2.class), new W7Cnq5(this), new XbU7b(this), new GU39Hcg(null, this));
    private int lastBudgetRevision = Ng.MY3jR.eszJ2B0a.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ UserTagSummaryV2Activity njNibPNp;

            public MY3jR(UserTagSummaryV2Activity userTagSummaryV2Activity) {
                this.njNibPNp = userTagSummaryV2Activity;
            }

            public static final Unit dUI84(UserTagSummaryV2Activity userTagSummaryV2Activity, int i10) {
                userTagSummaryV2Activity.getTagSummaryViewModel().mbqfW(i10);
                return Unit.INSTANCE;
            }

            public static final Unit oZ7qYn(UserTagSummaryV2Activity userTagSummaryV2Activity) {
                userTagSummaryV2Activity.getOnBackPressedDispatcher().q1ORKN();
                return Unit.INSTANCE;
            }

            public static final Unit qLLw0g(UserTagSummaryV2Activity userTagSummaryV2Activity) {
                userTagSummaryV2Activity.getTagSummaryViewModel().mnnFu();
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(UserTagSummaryV2Activity userTagSummaryV2Activity, int i10, net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w row) {
                Intrinsics.checkNotNullParameter(row, "row");
                userTagSummaryV2Activity.onCategoryClick(i10, row);
                return Unit.INSTANCE;
            }

            public static final Unit zPJpxWz(UserTagSummaryV2Activity userTagSummaryV2Activity) {
                userTagSummaryV2Activity.onSetSpendLimitClick();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                osx7Pl0E((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void osx7Pl0E(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(890142294, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryV2Activity.onCreate.<anonymous>.<anonymous> (UserTagSummaryV2Activity.kt:66)");
                }
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR mY3jR = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR) SvaBAkIt.aXYSYCVY(this.njNibPNp.getTagSummaryViewModel().getInstrumentFilterState(), null, sFMiYa, 0, 1).getValue();
                p020ah.MY3jR mY3jR2 = (p020ah.MY3jR) SvaBAkIt.aXYSYCVY(this.njNibPNp.getTagSummaryViewModel().getMonthListState(), null, sFMiYa, 0, 1).getValue();
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst aAnYcst = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst) SvaBAkIt.aXYSYCVY(this.njNibPNp.getTagSummaryViewModel().getSpendContentState(), null, sFMiYa, 0, 1).getValue();
                List listZDWsfFRp = mY3jR.zDWsfFRp();
                boolean zIvfTYNl = mY3jR.ivfTYNl();
                int iELbhX59K = mY3jR.eLbhX59K();
                sFMiYa.rJCQt16(1880522991);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryV2Activity userTagSummaryV2Activity = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.H8UuVVi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UserTagSummaryV2Activity.AAnYcst.MY3jR.dUI84(userTagSummaryV2Activity, ((Integer) obj).intValue());
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1880525738);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryV2Activity userTagSummaryV2Activity2 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.LksRT6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserTagSummaryV2Activity.AAnYcst.MY3jR.oZ7qYn(userTagSummaryV2Activity2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function0 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1880528396);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryV2Activity userTagSummaryV2Activity3 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.RkdvoZ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UserTagSummaryV2Activity.AAnYcst.MY3jR.rjljd6i(userTagSummaryV2Activity3, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w) obj2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function2 function2 = (Function2) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1880531257);
                boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryV2Activity userTagSummaryV2Activity4 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.IMpOqqn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserTagSummaryV2Activity.AAnYcst.MY3jR.zPJpxWz(userTagSummaryV2Activity4);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                Function0 function3 = (Function0) objSgXstV4;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1880533386);
                boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryV2Activity userTagSummaryV2Activity5 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.PGzD6265
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserTagSummaryV2Activity.AAnYcst.MY3jR.qLLw0g(userTagSummaryV2Activity5);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                sFMiYa.uYRSwDm();
                AXWzg4r.q1ORKN(mY3jR2, aAnYcst, listZDWsfFRp, zIvfTYNl, iELbhX59K, function1, function0, function2, function3, (Function0) objSgXstV5, sFMiYa, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public AAnYcst() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(811505114, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryV2Activity.onCreate.<anonymous> (UserTagSummaryV2Activity.kt:65)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(890142294, true, new MY3jR(UserTagSummaryV2Activity.this), sFMiYa, 54), sFMiYa, 6);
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
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UserTagSummaryV2Activity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UserTagSummaryV2Activity userTagSummaryV2Activity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = userTagSummaryV2Activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) this.L$0;
                if (pair == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.sendPulse((String) pair.getFirst(), (ArrayList) pair.getSecond());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Pair<String, ? extends ArrayList<String>> pair, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryV2Activity.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u pulseEvents = UserTagSummaryV2Activity.this.getTagSummaryViewModel().getPulseEvents();
                MY3jR mY3jR = new MY3jR(UserTagSummaryV2Activity.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(pulseEvents, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ UserTagSummaryV2Activity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UserTagSummaryV2Activity userTagSummaryV2Activity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = userTagSummaryV2Activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.Z$0 = ((Boolean) obj).booleanValue();
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.Z$0) {
                    this.this$0.getUpiProfile();
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryV2Activity.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u fallbackToProfile = UserTagSummaryV2Activity.this.getTagSummaryViewModel().getFallbackToProfile();
                MY3jR mY3jR = new MY3jR(UserTagSummaryV2Activity.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(fallbackToProfile, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ UserTagSummaryV2Activity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UserTagSummaryV2Activity userTagSummaryV2Activity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = userTagSummaryV2Activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.Z$0 = ((Boolean) obj).booleanValue();
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.Z$0) {
                    net.one97.paytm.passbook.utility.JQAVH.rtsRj.pVONR3(this.this$0, null, null, false, true);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryV2Activity.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u ssoTokenError = UserTagSummaryV2Activity.this.getTagSummaryViewModel().getSsoTokenError();
                MY3jR mY3jR = new MY3jR(UserTagSummaryV2Activity.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(ssoTokenError, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserTagSummaryViewModelV2 getTagSummaryViewModel() {
        return (UserTagSummaryViewModelV2) this.tagSummaryViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUpiProfile() {
        net.one97.paytm.passbook.AAnYcst.eLbhX59K().aXYSYCVY(this, "Fallback", p050bh.MY3jR.eszJ2B0a.ivfTYNl(), new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserTagSummaryV2Activity.getUpiProfile$lambda$1(this.njNibPNp, (GMtmhHQ) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiProfile$lambda$1(final UserTagSummaryV2Activity userTagSummaryV2Activity, GMtmhHQ avlResponse) {
        Intrinsics.checkNotNullParameter(avlResponse, "avlResponse");
        if ((avlResponse instanceof GMtmhHQ.AAnYcst) && ((p023ak.MY3jR) ((GMtmhHQ.AAnYcst) avlResponse).eLbhX59K()).qLLw0g()) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().eszJ2B0a(userTagSummaryV2Activity, p050bh.MY3jR.eszJ2B0a.ivfTYNl(), new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserTagSummaryV2Activity.getUpiProfile$lambda$1$lambda$0(this.njNibPNp, (GMtmhHQ) obj);
                }
            });
        } else {
            userTagSummaryV2Activity.getTagSummaryViewModel().mtvoSHYx(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiProfile$lambda$1$lambda$0(UserTagSummaryV2Activity userTagSummaryV2Activity, GMtmhHQ profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        userTagSummaryV2Activity.getTagSummaryViewModel().mtvoSHYx(profile);
        return Unit.INSTANCE;
    }

    private final void initOnActivityResult() {
        this.startForResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.JmXmcSi
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UserTagSummaryV2Activity.initOnActivityResult$lambda$5(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOnActivityResult$lambda$5(UserTagSummaryV2Activity userTagSummaryV2Activity, ActivityResult result) {
        Intent data;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1 || (data = result.getData()) == null) {
            return;
        }
        userTagSummaryV2Activity.getTagSummaryViewModel().aJzbOa5L(data.getStringExtra("selectedMonth"), data.getBooleanExtra(TagsSummaryActivity.EXTRA_TAG_UPDATED, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCategoryClick(int index, net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w row) {
        Object value = getTagSummaryViewModel().getMonthListState().getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        ah.AAnYcst.MY3jR mY3jRIvfTYNl = aAnYcst != null ? aAnYcst.ivfTYNl() : null;
        Intent intent = new Intent(this, (Class<?>) TagsSummaryActivity.class);
        intent.putExtra(TagsSummaryActivity.EXTRA_TAG_NAME, row.ivfTYNl());
        if (mY3jRIvfTYNl != null) {
            intent.putExtra("selectedMonth", mY3jRIvfTYNl.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jRIvfTYNl.osx7Pl0E());
        }
        by9d0b1.AAnYcst aAnYcst2 = this.startForResult;
        if (aAnYcst2 != null) {
            aAnYcst2.aXYSYCVY(intent);
        }
        sendPulse(p050bh.MY3jR.eszJ2B0a.zDWsfFRp(), CollectionsKt.arrayListOf(String.valueOf(index), row.ivfTYNl(), String.valueOf(row.eszJ2B0a()), String.valueOf(row.aXYSYCVY())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSetSpendLimitClick() {
        sendPulse$default(this, p050bh.MY3jR.eszJ2B0a.zPJpxWz(), null, 2, null);
        startActivity(BudgetActivity.Companion.aXYSYCVY(BudgetActivity.INSTANCE, this, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPulse(String action, ArrayList<String> labels) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, "uth_passbook", action, labels, null, p050bh.MY3jR.eszJ2B0a.ivfTYNl(), (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendPulse$default(UserTagSummaryV2Activity userTagSummaryV2Activity, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        userTagSummaryV2Activity.sendPulse(str, arrayList);
    }

    @Override // net.one97.paytm.passbook.base.BaseActivity
    public int getStatusBarColor() {
        return net.one97.paytm.passbook.Bv3FS.surface4;
    }

    @Override // net.one97.paytm.passbook.consolidatedtags.presentation.views.Hilt_UserTagSummaryV2Activity, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        UserTagSummaryViewModelV2 tagSummaryViewModel = getTagSummaryViewModel();
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("selectedMonth", -1L) : -1L;
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra = intent2.getStringExtra("source")) == null) {
            stringExtra = SDKConstants.UNKNOWN;
        }
        tagSummaryViewModel.uGNMI(longExtra, stringExtra);
        androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(811505114, true, new AAnYcst()), 1, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
        initOnActivityResult();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int iAXYSYCVY = Ng.MY3jR.eszJ2B0a.aXYSYCVY();
        if (iAXYSYCVY != this.lastBudgetRevision) {
            this.lastBudgetRevision = iAXYSYCVY;
            getTagSummaryViewModel().ahxwvx7();
        }
    }
}
