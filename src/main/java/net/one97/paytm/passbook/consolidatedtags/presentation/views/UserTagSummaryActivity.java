package net.one97.paytm.passbook.consolidatedtags.presentation.views;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel;
import net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import p106dd.ECK8f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042 \b\u0002\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0006j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010-\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lnet/one97/paytm/passbook/consolidatedtags/presentation/views/UserTagSummaryActivity;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "<init>", "()V", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "", "sendPulse", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", "index", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/RFQ3AA8;", "tagData", "Lah/AAnYcst$MY3jR;", "month", "onTagSelected", "(ILnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/RFQ3AA8;Lah/AAnYcst$MY3jR;)V", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/LNd998w$MY3jR;", AddMoneyConstants.THIRD_PARTY_ERROR, "showDialog", "(Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/LNd998w$MY3jR;)V", "initOnActivityResult", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/UserTagSummaryViewModel;", "tagSummaryViewModel$delegate", "Lkotlin/Lazy;", "getTagSummaryViewModel", "()Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/UserTagSummaryViewModel;", "tagSummaryViewModel", "Ldd/ECK8f;", "mErrorAlertDialog", "Ldd/ECK8f;", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "startForResult", "Lby9d0b1/AAnYcst;", "bannerUrl$delegate", "getBannerUrl", "()Ljava/lang/String;", "bannerUrl", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class UserTagSummaryActivity extends Hilt_UserTagSummaryActivity {
    public static final String EXTRA_SELECTED_MONTH = "selectedMonth";
    public static final String EXTRA_SOURCE = "source";
    private ECK8f mErrorAlertDialog;
    private by9d0b1.AAnYcst startForResult;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: tagSummaryViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tagSummaryViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(UserTagSummaryViewModel.class), new XbU7b(this), new N1vNRFSd(this), new W7Cnq5(null, this));

    /* JADX INFO: renamed from: bannerUrl$delegate, reason: from kotlin metadata */
    private final Lazy bannerUrl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UserTagSummaryActivity.bannerUrl_delegate$lambda$0();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ UserTagSummaryActivity njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1745MY3jR implements Function2 {
                public final /* synthetic */ UserTagSummaryActivity njNibPNp;

                public C1745MY3jR(UserTagSummaryActivity userTagSummaryActivity) {
                    this.njNibPNp = userTagSummaryActivity;
                }

                public static final Unit ivfTYNl(UserTagSummaryActivity userTagSummaryActivity, RecyclerView rv) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    net.one97.paytm.passbook.MY3jR.C1718MY3jR.aXYSYCVY(net.one97.paytm.passbook.AAnYcst.aXYSYCVY(), userTagSummaryActivity, userTagSummaryActivity.getBannerUrl(), new WeakReference(rv), userTagSummaryActivity, null, null, 32, null);
                    return Unit.INSTANCE;
                }

                public static final RecyclerView zDWsfFRp(UserTagSummaryActivity userTagSummaryActivity, Context it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return new RecyclerView(userTagSummaryActivity);
                }

                public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(958511080, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (UserTagSummaryActivity.kt:76)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    sFMiYa.rJCQt16(158936884);
                    boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                    final UserTagSummaryActivity userTagSummaryActivity = this.njNibPNp;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return UserTagSummaryActivity.AAnYcst.MY3jR.C1745MY3jR.zDWsfFRp(userTagSummaryActivity, (Context) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function1 function1 = (Function1) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(158941467);
                    boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                    final UserTagSummaryActivity userTagSummaryActivity2 = this.njNibPNp;
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return UserTagSummaryActivity.AAnYcst.MY3jR.C1745MY3jR.ivfTYNl(userTagSummaryActivity2, (RecyclerView) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhOZ7qYn, (Function1) objSgXstV2, sFMiYa, 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            public MY3jR(UserTagSummaryActivity userTagSummaryActivity) {
                this.njNibPNp = userTagSummaryActivity;
            }

            public static final Unit ivfTYNl(UserTagSummaryActivity userTagSummaryActivity, int i10, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8 tagData, ah.AAnYcst.MY3jR month) {
                Intrinsics.checkNotNullParameter(tagData, "tagData");
                Intrinsics.checkNotNullParameter(month, "month");
                userTagSummaryActivity.onTagSelected(i10, tagData, month);
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(UserTagSummaryActivity userTagSummaryActivity) {
                userTagSummaryActivity.getOnBackPressedDispatcher().q1ORKN();
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-970722730, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity.onCreate.<anonymous>.<anonymous> (UserTagSummaryActivity.kt:58)");
                }
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = null;
                p020ah.MY3jR mY3jR = (p020ah.MY3jR) SvaBAkIt.aXYSYCVY(this.njNibPNp.getTagSummaryViewModel().getMonthListState(), null, sFMiYa, 0, 1).getValue();
                p020ah.LNd998w lNd998w = (p020ah.LNd998w) SvaBAkIt.aXYSYCVY(this.njNibPNp.getTagSummaryViewModel().getTagSummaryState(), null, sFMiYa, 0, 1).getValue();
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w lNd998w2 = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w) SvaBAkIt.aXYSYCVY(this.njNibPNp.getTagSummaryViewModel().getTagListState(), null, sFMiYa, 0, 1).getValue();
                sFMiYa.rJCQt16(-1914984462);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryActivity userTagSummaryActivity = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserTagSummaryActivity.AAnYcst.MY3jR.zDWsfFRp(userTagSummaryActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1914980440);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final UserTagSummaryActivity userTagSummaryActivity2 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function3() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return UserTagSummaryActivity.AAnYcst.MY3jR.ivfTYNl(userTagSummaryActivity2, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8) obj2, (ah.AAnYcst.MY3jR) obj3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function3 function3 = (Function3) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1914974802);
                String bannerUrl = this.njNibPNp.getBannerUrl();
                if (bannerUrl != null && bannerUrl.length() != 0 && p497q7.Lx1jI.yFlnvGrD(this.njNibPNp.getBannerUrl())) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(958511080, true, new C1745MY3jR(this.njNibPNp), sFMiYa, 54);
                }
                sFMiYa.uYRSwDm();
                Bv3FS.zDWsfFRp(mY3jR, lNd998w, lNd998w2, function0, function3, mY3jRIvfTYNl, sFMiYa, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(152333274, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity.onCreate.<anonymous> (UserTagSummaryActivity.kt:57)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-970722730, true, new MY3jR(UserTagSummaryActivity.this), sFMiYa, 54), sFMiYa, 6);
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
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UserTagSummaryActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UserTagSummaryActivity userTagSummaryActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = userTagSummaryActivity;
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
            return UserTagSummaryActivity.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u pulseEvents = UserTagSummaryActivity.this.getTagSummaryViewModel().getPulseEvents();
                MY3jR mY3jR = new MY3jR(UserTagSummaryActivity.this, null);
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
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ UserTagSummaryActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UserTagSummaryActivity userTagSummaryActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = userTagSummaryActivity;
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
            return UserTagSummaryActivity.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u ssoTokenError = UserTagSummaryActivity.this.getTagSummaryViewModel().getSsoTokenError();
                MY3jR mY3jR = new MY3jR(UserTagSummaryActivity.this, null);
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
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Function0 function0, ComponentActivity componentActivity) {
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
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bannerUrl_delegate$lambda$0() {
        return GTMLoader.eszJ2B0a.jQ1un5PA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBannerUrl() {
        return (String) this.bannerUrl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserTagSummaryViewModel getTagSummaryViewModel() {
        return (UserTagSummaryViewModel) this.tagSummaryViewModel.getValue();
    }

    private final void initOnActivityResult() {
        this.startForResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.AAnYcst
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UserTagSummaryActivity.initOnActivityResult$lambda$5(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOnActivityResult$lambda$5(UserTagSummaryActivity userTagSummaryActivity, ActivityResult result) {
        Intent data;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1 || (data = result.getData()) == null) {
            return;
        }
        userTagSummaryActivity.getTagSummaryViewModel().lJEvO(data.getStringExtra("selectedMonth"), data.getBooleanExtra(TagsSummaryActivity.EXTRA_TAG_UPDATED, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTagSelected(int index, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8 tagData, ah.AAnYcst.MY3jR month) {
        Intent intent = new Intent(this, (Class<?>) TagsSummaryActivity.class);
        intent.putExtra(TagsSummaryActivity.EXTRA_TAG_NAME, tagData.aXYSYCVY());
        intent.putExtra("selectedMonth", month.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + month.osx7Pl0E());
        Double dELbhX59K = tagData.eLbhX59K();
        if (dELbhX59K != null) {
            intent.putExtra(TagsSummaryActivity.EXTRA_TAG_AMOUNT, dELbhX59K.doubleValue());
            intent.putExtra(TagsSummaryActivity.EXTRA_HAS_TAG_AMOUNT, true);
        }
        by9d0b1.AAnYcst aAnYcst = this.startForResult;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY(intent);
        }
        sendPulse(p050bh.MY3jR.eszJ2B0a.zDWsfFRp(), CollectionsKt.arrayListOf(String.valueOf(index), tagData.aXYSYCVY(), String.valueOf(tagData.eLbhX59K()), String.valueOf(tagData.zDWsfFRp())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPulse(String action, ArrayList<String> labels) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, "uth_passbook", action, labels, null, p050bh.MY3jR.eszJ2B0a.ivfTYNl(), (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendPulse$default(UserTagSummaryActivity userTagSummaryActivity, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        userTagSummaryActivity.sendPulse(str, arrayList);
    }

    private final void showDialog(final net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.MY3jR error) {
        String string;
        ECK8f eCK8f = this.mErrorAlertDialog;
        if (eCK8f != null) {
            eCK8f.dismiss();
        }
        this.mErrorAlertDialog = null;
        final boolean zZDWsfFRp = error != null ? error.zDWsfFRp() : false;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserTagSummaryActivity.showDialog$lambda$3(this.njNibPNp, zZDWsfFRp, error, view);
            }
        };
        String string2 = zZDWsfFRp ? getString(net.one97.paytm.passbook.Gyx10a.passbook_try_again_btn_txt) : getString(net.one97.paytm.passbook.Gyx10a.passbook_ok);
        Intrinsics.checkNotNull(string2);
        String string3 = getString(net.one97.paytm.passbook.Gyx10a.passbook_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (error == null || (string = error.aXYSYCVY()) == null) {
            string = getString(net.one97.paytm.passbook.Gyx10a.pb_tag_generic_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        String str = string;
        net.one97.paytm.passbook.utility.JQAVH jqavh = net.one97.paytm.passbook.utility.JQAVH.rtsRj;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.mErrorAlertDialog = jqavh.quq9gmL(supportFragmentManager, string3, str, string2, null, true, onClickListener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialog$lambda$3(UserTagSummaryActivity userTagSummaryActivity, boolean z10, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.MY3jR mY3jR, View view) {
        Function0 function0ELbhX59K;
        ECK8f eCK8f = userTagSummaryActivity.mErrorAlertDialog;
        if (eCK8f != null) {
            eCK8f.dismiss();
        }
        if (!z10 || mY3jR == null || (function0ELbhX59K = mY3jR.eLbhX59K()) == null) {
            return;
        }
        function0ELbhX59K.invoke();
    }

    @Override // net.one97.paytm.passbook.consolidatedtags.presentation.views.Hilt_UserTagSummaryActivity, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        UserTagSummaryViewModel tagSummaryViewModel = getTagSummaryViewModel();
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("selectedMonth", -1L) : -1L;
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra = intent2.getStringExtra("source")) == null) {
            stringExtra = SDKConstants.UNKNOWN;
        }
        tagSummaryViewModel.hOufK(longExtra, stringExtra);
        androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(152333274, true, new AAnYcst()), 1, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
        initOnActivityResult();
    }
}
