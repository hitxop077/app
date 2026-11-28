package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.layout.PI2oT3rO;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.SprintFragment;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.SprintScreenHostApi;
import com.paytm.sprint.sdk.SprintScreenKt;
import com.paytm.sprint.sdk.SprintScreenUiState;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.dependencies.SprintScreenDependencies;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.sprint.login.layout.CuakH3s9;
import net.one97.paytm.oauth.sprint.login.layout.Db8eU7XV;
import net.one97.paytm.oauth.sprint.login.layout.IvVqPzQ;
import net.one97.paytm.oauth.sprint.login.layout.TPlO3;
import net.one97.paytm.oauth.sprint.login.layout.ZIAa4n;
import net.one97.paytm.oauth.sprint.login.viewmodel.LoginMobileViewModel;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\b2\b\b\u0002\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J+\u00102\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010B\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0018\u0010E\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010=R\u0016\u0010I\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010=R\u0016\u0010K\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010=R\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006\\²\u0006\u000e\u0010V\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010W\u001a\u0004\u0018\u00010*8\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010[\u001a\u0010\u0012\u0004\u0012\u00020Y\u0012\u0006\u0012\u0004\u0018\u00010Z0X8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/oauth/sprint/login/host/PGzD6265;", "Lcom/paytm/sprint/sdk/SprintFragment;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "parcel", "SprintFragmentBody", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;Landroidx/compose/runtime/SFMiYa;I)V", "", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "qCGxj", "(ILandroid/content/Intent;)V", "Lnet/one97/paytm/oauth/sprint/login/viewmodel/LoginMobileViewModel;", "mobileViewModel", "", "yCg4C59z", "(Lnet/one97/paytm/oauth/sprint/login/viewmodel/LoginMobileViewModel;)Z", "allowRepeat", "vpxfL5", "(Z)V", "Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "api", "bnJzqfq", "(Lcom/paytm/sprint/sdk/SprintScreenHostApi;)V", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "stateProvider", "Landroidx/fragment/app/FragmentActivity;", "hostActivity", "jMuFaJ", "(Lnet/one97/paytm/oauth/sprint/login/viewmodel/LoginMobileViewModel;Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;Landroidx/fragment/app/FragmentActivity;)V", "nXpFZpm", "(Lnet/one97/paytm/oauth/sprint/login/viewmodel/LoginMobileViewModel;)V", "njNibPNp", "Lnet/one97/paytm/oauth/sprint/login/viewmodel/LoginMobileViewModel;", "mobileViewModelRef", "vo5p9AUA", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "stateProviderRef", "gmzPK", "Z", "autoProceedAfterHint", "zYD7SXW6", "phoneHintLaunchAttempted", "xINpNt2d", "initialPhoneHintScheduled", "fdmP9GD", "Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "sprintHostApi", "vskcqLTQ", "pendingMobileFieldFocus", "pz7TsV", "mobileFieldAutoFocusDone", "dNE3s", "loginScreenLoadedAnalyticsFired", "Ltg/XR9Xco;", "i2VlO", "Ltg/XR9Xco;", "phoneHintLauncher", "Lnet/one97/paytm/oauth/sprint/login/handoff/MY3jR;", "zigsCJW", "Lnet/one97/paytm/oauth/sprint/login/handoff/MY3jR;", "h5Warmup", "ca3iT", "MY3jR", "localeRefreshEpoch", "sprintHostApiState", "", "", "", "sprintState", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGzD6265 extends SprintFragment {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean loginScreenLoadedAnalyticsFired;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public SprintScreenHostApi sprintHostApi;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean autoProceedAfterHint;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p596tg.XR9Xco phoneHintLauncher;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LoginMobileViewModel mobileViewModelRef;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean mobileFieldAutoFocusDone;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public DefaultStateProvider stateProviderRef;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean pendingMobileFieldFocus;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean initialPhoneHintScheduled;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean phoneHintLaunchAttempted;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final net.one97.paytm.oauth.sprint.login.handoff.MY3jR h5Warmup = new net.one97.paytm.oauth.sprint.login.handoff.MY3jR();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int bBHqyf = 8;
    public static final net.one97.paytm.oauth.sprint.login.layout.VVpVRy xnFvJEz = new net.one97.paytm.oauth.sprint.login.layout.Lx1jI();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p535rg.AAnYcst.dUI84("sprint_compose_body", null, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements androidx.compose.runtime.UvR31Td {
        public final /* synthetic */ androidx.lifecycle.XR9Xco aXYSYCVY;
        public final /* synthetic */ androidx.lifecycle.RkdvoZ eszJ2B0a;

        public Bv3FS(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.XR9Xco xR9Xco) {
            this.eszJ2B0a = rkdvoZ;
            this.aXYSYCVY = xR9Xco;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            this.eszJ2B0a.getLifecycle().zDWsfFRp(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ LoginMobileViewModel $mobileViewModel;
        final /* synthetic */ DefaultStateProvider $stateProvider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(LoginMobileViewModel loginMobileViewModel, DefaultStateProvider defaultStateProvider, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$mobileViewModel = loginMobileViewModel;
            this.$stateProvider = defaultStateProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new GU39Hcg(this.$mobileViewModel, this.$stateProvider, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PGzD6265.this.mobileViewModelRef = this.$mobileViewModel;
            PGzD6265.this.stateProviderRef = this.$stateProvider;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ LoginMobileViewModel $mobileViewModel;
        final /* synthetic */ FjjWA4N $sprintHostApiState$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return p596tg.N1vNRFSd.eszJ2B0a.eLbhX59K();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p596tg.W7Cnq5>> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(SprintScreenUiState sprintScreenUiState, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(sprintScreenUiState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this.L$0;
                return Boxing.boxBoolean((sprintScreenUiState.isLoading() || sprintScreenUiState.getComponent() == null) ? false : true);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ LoginMobileViewModel $mobileViewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(LoginMobileViewModel loginMobileViewModel, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$mobileViewModel = loginMobileViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$mobileViewModel, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws IOException {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mobileViewModel.m8rcW6();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(LoginMobileViewModel loginMobileViewModel, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$mobileViewModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p596tg.N1vNRFSd.eszJ2B0a.osx7Pl0E();
                    MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                    MY3jR mY3jR = new MY3jR(this.$mobileViewModel, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(LoginMobileViewModel loginMobileViewModel, FjjWA4N fjjWA4N, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$mobileViewModel = loginMobileViewModel;
            this.$sprintHostApiState$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = new HicDZW(this.$mobileViewModel, this.$sprintHostApiState$delegate, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            kotlinx.coroutines.QLaNltKD qLaNltKD2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                SprintScreenHostApi sprintScreenHostApiDtqdTx = PGzD6265.dtqdTx(this.$sprintHostApiState$delegate);
                if (sprintScreenHostApiDtqdTx == null) {
                    return Unit.INSTANCE;
                }
                kotlinx.coroutines.flow.CWlPQz9u uiState = sprintScreenHostApiDtqdTx.getUiState();
                MY3jR mY3jR = new MY3jR(null);
                this.L$0 = qLaNltKD;
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.eTQUrp(uiState, mY3jR, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                kotlinx.coroutines.QLaNltKD qLaNltKD3 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                qLaNltKD = qLaNltKD3;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlinx.coroutines.QLaNltKD qLaNltKD4 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                qLaNltKD2 = qLaNltKD4;
            }
            this.$mobileViewModel.ueK9oLv();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, Q5YIo.aXYSYCVY(), null, new RFQ3AA8(this.$mobileViewModel, null), 2, null);
            return Unit.INSTANCE;
            kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            AAnYcst aAnYcst = new AAnYcst(null);
            this.L$0 = qLaNltKD;
            this.label = 2;
            if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, aAnYcst, this) != coroutine_suspended) {
                qLaNltKD2 = qLaNltKD;
                this.$mobileViewModel.ueK9oLv();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, Q5YIo.aXYSYCVY(), null, new RFQ3AA8(this.$mobileViewModel, null), 2, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ LoginMobileViewModel $mobileViewModel;
        final /* synthetic */ DefaultStateProvider $stateProvider;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$JQAVH$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1708MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1708MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1708MY3jR c1708MY3jR;
                    if (continuation instanceof C1708MY3jR) {
                        c1708MY3jR = (C1708MY3jR) continuation;
                        int i10 = c1708MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1708MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1708MY3jR = new C1708MY3jR(continuation);
                        }
                    } else {
                        c1708MY3jR = new C1708MY3jR(continuation);
                    }
                    Object obj2 = c1708MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1708MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        Object obj3 = ((Map) obj).get("countryIso");
                        String string = obj3 != null ? obj3.toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        c1708MY3jR.label = 1;
                        if (jqavh.emit(string, c1708MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ LoginMobileViewModel njNibPNp;

            public MY3jR(LoginMobileViewModel loginMobileViewModel) {
                this.njNibPNp = loginMobileViewModel;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation continuation) {
                this.njNibPNp.eGN7m5();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(DefaultStateProvider defaultStateProvider, LoginMobileViewModel loginMobileViewModel, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$stateProvider = defaultStateProvider;
            this.$mobileViewModel = loginMobileViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$stateProvider, this.$mobileViewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWRJCQt16 = kotlinx.coroutines.flow.Lx1jI.rJCQt16(new AAnYcst(this.$stateProvider.getStateFlow()));
                MY3jR mY3jR = new MY3jR(this.$mobileViewModel);
                this.label = 1;
                if (hicDZWRJCQt16.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $sprintHostApiState$delegate;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(SprintScreenUiState sprintScreenUiState, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(sprintScreenUiState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this.L$0;
                return Boxing.boxBoolean((sprintScreenUiState.isLoading() || sprintScreenUiState.getComponent() == null) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(FjjWA4N fjjWA4N, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sprintHostApiState$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new LNd998w(this.$sprintHostApiState$delegate, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
        
            if (net.one97.paytm.oauth.sprint.login.handoff.MY3jR.dUI84(r4, r5, 0, r11, 2, null) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r12)
                goto L60
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1b:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L3f
            L1f:
                kotlin.ResultKt.throwOnFailure(r12)
                androidx.compose.runtime.FjjWA4N r12 = r11.$sprintHostApiState$delegate
                com.paytm.sprint.sdk.SprintScreenHostApi r12 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.b2Rm3GCi(r12)
                if (r12 != 0) goto L2d
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            L2d:
                kotlinx.coroutines.flow.CWlPQz9u r12 = r12.getUiState()
                net.one97.paytm.oauth.sprint.login.host.PGzD6265$LNd998w$MY3jR r1 = new net.one97.paytm.oauth.sprint.login.host.PGzD6265$LNd998w$MY3jR
                r1.<init>(r2)
                r11.label = r4
                java.lang.Object r12 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r12, r1, r11)
                if (r12 != r0) goto L3f
                goto L5f
            L3f:
                net.one97.paytm.oauth.sprint.login.host.PGzD6265 r12 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.this
                androidx.fragment.app.FragmentActivity r12 = r12.getActivity()
                if (r12 == 0) goto L49
                r5 = r12
                goto L4a
            L49:
                r5 = r2
            L4a:
                if (r5 == 0) goto L60
                net.one97.paytm.oauth.sprint.login.host.PGzD6265 r12 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.this
                net.one97.paytm.oauth.sprint.login.handoff.MY3jR r4 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.zqnm7T(r12)
                r11.label = r3
                r6 = 0
                r9 = 2
                r10 = 0
                r8 = r11
                java.lang.Object r12 = net.one97.paytm.oauth.sprint.login.handoff.MY3jR.dUI84(r4, r5, r6, r8, r9, r10)
                if (r12 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.host.PGzD6265.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements androidx.compose.runtime.UvR31Td {
        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            UjGBKKw.eszJ2B0a.oZ7qYn(null);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            final /* synthetic */ DefaultStateProvider $stateProvider;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(DefaultStateProvider defaultStateProvider, Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
                this.$stateProvider = defaultStateProvider;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new AAnYcst(this.$stateProvider, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p656vg.LNd998w lNd998w = p656vg.LNd998w.eszJ2B0a;
                lNd998w.eLbhX59K(lNd998w.eszJ2B0a(this.$stateProvider));
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$Bv3FS */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Bv3FS extends SuspendLambda implements Function3 {
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Bv3FS(Function0<? extends FragmentActivity> function0, LoginMobileViewModel loginMobileViewModel, Continuation<? super Bv3FS> continuation) {
                super(3, continuation);
                this.$hostActivity = function0;
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new Bv3FS(this.$hostActivity, this.$mobileViewModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a.dUI84(this.$hostActivity.invoke(), this.$mobileViewModel);
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$GU39Hcg */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends SuspendLambda implements Function3 {
            int label;

            public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new GU39Hcg(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a.uTIfLNK0();
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$HicDZW */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends SuspendLambda implements Function3 {
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HicDZW(LoginMobileViewModel loginMobileViewModel, Continuation<? super HicDZW> continuation) {
                super(3, continuation);
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new HicDZW(this.$mobileViewModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$mobileViewModel.lRish();
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$JQAVH */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH extends SuspendLambda implements Function3 {
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public JQAVH(Function0<? extends FragmentActivity> function0, Continuation<? super JQAVH> continuation) {
                super(3, continuation);
                this.$hostActivity = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new JQAVH(this.$hostActivity, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a.oZ7qYn(this.$hostActivity.invoke());
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$LNd998w */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function3 {
            int label;

            public LNd998w(Continuation<? super LNd998w> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new LNd998w(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a.zPJpxWz();
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$Lx1jI */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI extends SuspendLambda implements Function3 {
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Lx1jI(Function0<? extends FragmentActivity> function0, Continuation<? super Lx1jI> continuation) {
                super(3, continuation);
                this.$hostActivity = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new Lx1jI(this.$hostActivity, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a.zPJpxWz(this.$hostActivity.invoke());
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1709MY3jR extends SuspendLambda implements Function3 {
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1709MY3jR(LoginMobileViewModel loginMobileViewModel, Continuation<? super C1709MY3jR> continuation) {
                super(3, continuation);
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                C1709MY3jR c1709MY3jR = new C1709MY3jR(this.$mobileViewModel, continuation);
                c1709MY3jR.L$0 = map;
                return c1709MY3jR.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Map map = (Map) this.L$0;
                net.one97.paytm.oauth.sprint.login.action.JQAVH jqavh = net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a;
                LoginMobileViewModel loginMobileViewModel = this.$mobileViewModel;
                String str = (String) map.get("code");
                if (str == null) {
                    str = "";
                }
                jqavh.rjljd6i(loginMobileViewModel, str);
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$N1vNRFSd */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function3 {
            final /* synthetic */ PGzD6265 $fragment;
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            final /* synthetic */ DefaultStateProvider $stateProvider;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public N1vNRFSd(PGzD6265 pGzD6265, LoginMobileViewModel loginMobileViewModel, DefaultStateProvider defaultStateProvider, Function0<? extends FragmentActivity> function0, Continuation<? super N1vNRFSd> continuation) {
                super(3, continuation);
                this.$fragment = pGzD6265;
                this.$mobileViewModel = loginMobileViewModel;
                this.$stateProvider = defaultStateProvider;
                this.$hostActivity = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new N1vNRFSd(this.$fragment, this.$mobileViewModel, this.$stateProvider, this.$hostActivity, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                OAuthUtils.sMxPLer(this.$fragment);
                this.$mobileViewModel.pYrsb();
                p596tg.U080F u080fMbqfW = this.$mobileViewModel.mbqfW();
                if (u080fMbqfW instanceof tg.U080F.AAnYcst) {
                    this.$fragment.jMuFaJ(this.$mobileViewModel, this.$stateProvider, this.$hostActivity.invoke());
                    return ResponseResult.INSTANCE.success(null);
                }
                if (!(u080fMbqfW instanceof tg.U080F.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                tg.U080F.MY3jR mY3jR = (tg.U080F.MY3jR) u080fMbqfW;
                this.$mobileViewModel.jcL6PiUV(mY3jR);
                net.one97.paytm.oauth.sprint.login.action.N1vNRFSd n1vNRFSd = net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a;
                n1vNRFSd.bsO5Vo(n1vNRFSd.oZ7qYn(this.$stateProvider), mY3jR.eszJ2B0a());
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
            int label;

            public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new RFQ3AA8(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a.qLLw0g();
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$SFMiYa */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class SFMiYa extends SuspendLambda implements Function3 {
            final /* synthetic */ PGzD6265 $fragment;
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            final /* synthetic */ DefaultStateProvider $stateProvider;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public SFMiYa(Function0<? extends FragmentActivity> function0, LoginMobileViewModel loginMobileViewModel, PGzD6265 pGzD6265, DefaultStateProvider defaultStateProvider, Continuation<? super SFMiYa> continuation) {
                super(3, continuation);
                this.$hostActivity = function0;
                this.$mobileViewModel = loginMobileViewModel;
                this.$fragment = pGzD6265;
                this.$stateProvider = defaultStateProvider;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(LoginMobileViewModel loginMobileViewModel, PGzD6265 pGzD6265, DefaultStateProvider defaultStateProvider, Function0 function0) throws IOException {
                p596tg.U080F u080fMbqfW = loginMobileViewModel.mbqfW();
                if (u080fMbqfW instanceof tg.U080F.AAnYcst) {
                    pGzD6265.jMuFaJ(loginMobileViewModel, defaultStateProvider, (FragmentActivity) function0.invoke());
                } else {
                    if (!(u080fMbqfW instanceof tg.U080F.MY3jR)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    loginMobileViewModel.jcL6PiUV((tg.U080F.MY3jR) u080fMbqfW);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new SFMiYa(this.$hostActivity, this.$mobileViewModel, this.$fragment, this.$stateProvider, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.JQAVH jqavh = net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a;
                FragmentActivity fragmentActivityInvoke = this.$hostActivity.invoke();
                final LoginMobileViewModel loginMobileViewModel = this.$mobileViewModel;
                final PGzD6265 pGzD6265 = this.$fragment;
                final DefaultStateProvider defaultStateProvider = this.$stateProvider;
                final Function0<FragmentActivity> function0 = this.$hostActivity;
                jqavh.ivfTYNl(fragmentActivityInvoke, loginMobileViewModel, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.AliKj1I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PGzD6265.Companion.SFMiYa.invokeSuspend$lambda$0(loginMobileViewModel, pGzD6265, defaultStateProvider, function0);
                    }
                });
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$VVpVRy */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class VVpVRy extends SuspendLambda implements Function3 {
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public VVpVRy(Function0<? extends FragmentActivity> function0, LoginMobileViewModel loginMobileViewModel, Continuation<? super VVpVRy> continuation) {
                super(3, continuation);
                this.$hostActivity = function0;
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                return new VVpVRy(this.$hostActivity, this.$mobileViewModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a.osx7Pl0E(this.$hostActivity.invoke(), this.$mobileViewModel);
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$W7Cnq5 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends SuspendLambda implements Function3 {
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W7Cnq5(LoginMobileViewModel loginMobileViewModel, Continuation<? super W7Cnq5> continuation) {
                super(3, continuation);
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                W7Cnq5 w7Cnq5 = new W7Cnq5(this.$mobileViewModel, continuation);
                w7Cnq5.L$0 = map;
                return w7Cnq5.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str = (String) ((Map) this.L$0).get("iso");
                if (str == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    LoginMobileViewModel.rOicYIrx(this.$mobileViewModel, str, false, 2, null);
                }
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.host.PGzD6265$MY3jR$XbU7b */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function3 {
            final /* synthetic */ LoginMobileViewModel $mobileViewModel;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(LoginMobileViewModel loginMobileViewModel, Continuation<? super XbU7b> continuation) {
                super(3, continuation);
                this.$mobileViewModel = loginMobileViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult> continuation) {
                XbU7b xbU7b = new XbU7b(this.$mobileViewModel, continuation);
                xbU7b.L$0 = map;
                return xbU7b.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Map map = (Map) this.L$0;
                this.$mobileViewModel.rGuJugJ(LoginMobileViewModel.INSTANCE.aXYSYCVY(map), Intrinsics.areEqual(map.get("fromKeyBoard"), "true"));
                return ResponseResult.INSTANCE.success(null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map aXYSYCVY(PGzD6265 pGzD6265, LoginMobileViewModel loginMobileViewModel, Function0 function0, DefaultStateProvider defaultStateProvider) {
            return MapsKt.mapOf(TuplesKt.to("mobileChanged", new XbU7b(loginMobileViewModel, null)), TuplesKt.to("countrySelected", new W7Cnq5(loginMobileViewModel, null)), TuplesKt.to("countryPickerOpened", new GU39Hcg(null)), TuplesKt.to("countryPickerClosed", new HicDZW(loginMobileViewModel, null)), TuplesKt.to("countryPickerNeedHelp", new JQAVH(function0, null)), TuplesKt.to("skip", new Lx1jI(function0, null)), TuplesKt.to(SDKConstants.CTA_ID_NEED_HELP, new Bv3FS(function0, loginMobileViewModel, null)), TuplesKt.to("changeLanguage", new VVpVRy(function0, loginMobileViewModel, null)), TuplesKt.to("addReferralCode", new SFMiYa(function0, loginMobileViewModel, pGzD6265, defaultStateProvider, null)), TuplesKt.to("referralReturned", new C1709MY3jR(loginMobileViewModel, null)), TuplesKt.to("consentChanged", new AAnYcst(defaultStateProvider, null)), TuplesKt.to("consentUpsExpand", new RFQ3AA8(null)), TuplesKt.to("consentUpsCollapse", new LNd998w(null)), TuplesKt.to(p497q7.SFMiYa.PUSH_GOLD_PROCEED, new N1vNRFSd(pGzD6265, loginMobileViewModel, defaultStateProvider, function0, null)));
        }

        public final PGzD6265 eLbhX59K(net.one97.paytm.oauth.sprint.login.layout.EY5bX source, p656vg.AAnYcst params) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(params, "params");
            TPlO3.eszJ2B0a.eszJ2B0a();
            Objects.toString(source);
            PGzD6265 pGzD6265 = new PGzD6265();
            Bundle bundleAXYSYCVY = params.aXYSYCVY();
            bundleAXYSYCVY.putParcelable(SprintFragment.ARG_MODEL, SprintModelParcelable.INSTANCE.fromSprintModel(source.aXYSYCVY()));
            pGzD6265.setArguments(bundleAXYSYCVY);
            return pGzD6265;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ FjjWA4N dNE3s;
        public final /* synthetic */ List fdmP9GD;
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ SprintModel njNibPNp;
        public final /* synthetic */ Function0 pz7TsV;
        public final /* synthetic */ PGzD6265 vo5p9AUA;
        public final /* synthetic */ Map vskcqLTQ;
        public final /* synthetic */ DefaultStateProvider xINpNt2d;
        public final /* synthetic */ SprintScreenDependencies zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ FjjWA4N dNE3s;
            public final /* synthetic */ List fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ SprintModel njNibPNp;
            public final /* synthetic */ Function0 pz7TsV;
            public final /* synthetic */ PGzD6265 vo5p9AUA;
            public final /* synthetic */ Map vskcqLTQ;
            public final /* synthetic */ DefaultStateProvider xINpNt2d;
            public final /* synthetic */ SprintScreenDependencies zYD7SXW6;

            public MY3jR(SprintModel sprintModel, PGzD6265 pGzD6265, boolean z10, SprintScreenDependencies sprintScreenDependencies, DefaultStateProvider defaultStateProvider, List list, Map map, Function0 function0, FjjWA4N fjjWA4N) {
                this.njNibPNp = sprintModel;
                this.vo5p9AUA = pGzD6265;
                this.gmzPK = z10;
                this.zYD7SXW6 = sprintScreenDependencies;
                this.xINpNt2d = defaultStateProvider;
                this.fdmP9GD = list;
                this.vskcqLTQ = map;
                this.pz7TsV = function0;
                this.dNE3s = fjjWA4N;
            }

            public static final Unit ivfTYNl(PGzD6265 pGzD6265, FjjWA4N fjjWA4N, SprintScreenHostApi api) {
                Intrinsics.checkNotNullParameter(api, "api");
                p535rg.AAnYcst.dUI84("sprint_host_ready", null, 2, null);
                pGzD6265.sprintHostApi = api;
                PGzD6265.aDAs2Wj(fjjWA4N, api);
                if (pGzD6265.pendingMobileFieldFocus) {
                    pGzD6265.vpxfL5(true);
                }
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(Function0 function0, PGzD6265 pGzD6265, boolean z10) {
                net.one97.paytm.oauth.sprint.login.host.RFQ3AA8 rfq3aa8 = net.one97.paytm.oauth.sprint.login.host.RFQ3AA8.eszJ2B0a;
                FragmentActivity fragmentActivity = (FragmentActivity) function0.invoke();
                FragmentManager parentFragmentManager = pGzD6265.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
                rfq3aa8.eszJ2B0a(fragmentActivity, parentFragmentManager, z10);
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-857581057, i10, -1, "net.one97.paytm.oauth.sprint.login.host.LoginSprintFragment.SprintFragmentBody.<anonymous>.<anonymous> (LoginSprintFragment.kt:585)");
                }
                sFMiYa.rJCQt16(-1813125825);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = QChIE25g.eszJ2B0a.eLbhX59K() ? PI2oT3rO.zDWsfFRp(Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null)) : Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                SprintModel sprintModel = this.njNibPNp;
                final PGzD6265 pGzD6265 = this.vo5p9AUA;
                final boolean z10 = this.gmzPK;
                SprintScreenDependencies sprintScreenDependencies = this.zYD7SXW6;
                DefaultStateProvider defaultStateProvider = this.xINpNt2d;
                List list = this.fdmP9GD;
                Map map = this.vskcqLTQ;
                final Function0 function0 = this.pz7TsV;
                final FjjWA4N fjjWA4N = this.dNE3s;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, (androidx.compose.ui.JQAVH) objSgXstV);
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
                sFMiYa.rJCQt16(1133920128);
                boolean zANB31q = sFMiYa.aNB31q(pGzD6265) | sFMiYa.rtsRj(z10);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.ItX6BnZf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PGzD6265.N1vNRFSd.MY3jR.zDWsfFRp(function0, pGzD6265, z10);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function1 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1133942351);
                boolean zANB31q2 = sFMiYa.aNB31q(pGzD6265);
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.GMtmhHQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PGzD6265.N1vNRFSd.MY3jR.ivfTYNl(pGzD6265, fjjWA4N, (SprintScreenHostApi) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                SprintScreenKt.SprintScreen(sprintModel, null, function1, null, null, sprintScreenDependencies, defaultStateProvider, (Function1) objSgXstV3, null, null, list, map, net.one97.paytm.oauth.sprint.login.host.MY3jR.eszJ2B0a.eszJ2B0a(), sFMiYa, SprintModel.$stable | (SprintScreenDependencies.$stable << 15) | (DefaultStateProvider.$stable << 18), 384, 794);
                sFMiYa.dUI84();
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

        public N1vNRFSd(SprintModel sprintModel, PGzD6265 pGzD6265, boolean z10, SprintScreenDependencies sprintScreenDependencies, DefaultStateProvider defaultStateProvider, List list, Map map, Function0 function0, FjjWA4N fjjWA4N) {
            this.njNibPNp = sprintModel;
            this.vo5p9AUA = pGzD6265;
            this.gmzPK = z10;
            this.zYD7SXW6 = sprintScreenDependencies;
            this.xINpNt2d = defaultStateProvider;
            this.fdmP9GD = list;
            this.vskcqLTQ = map;
            this.pz7TsV = function0;
            this.dNE3s = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-340156336, i10, -1, "net.one97.paytm.oauth.sprint.login.host.LoginSprintFragment.SprintFragmentBody.<anonymous> (LoginSprintFragment.kt:584)");
            }
            p714xg.GU39Hcg.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-857581057, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s), sFMiYa, 54), sFMiYa, 6);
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
        final /* synthetic */ LoginMobileViewModel $mobileViewModel;
        final /* synthetic */ FjjWA4N $sprintHostApiState$delegate;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(SprintScreenUiState sprintScreenUiState, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(sprintScreenUiState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this.L$0;
                return Boxing.boxBoolean((sprintScreenUiState.isLoading() || sprintScreenUiState.getComponent() == null) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(LoginMobileViewModel loginMobileViewModel, FjjWA4N fjjWA4N, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$mobileViewModel = loginMobileViewModel;
            this.$sprintHostApiState$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new RFQ3AA8(this.$mobileViewModel, this.$sprintHostApiState$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenHostApi sprintScreenHostApiDtqdTx = PGzD6265.dtqdTx(this.$sprintHostApiState$delegate);
                if (sprintScreenHostApiDtqdTx == null) {
                    return Unit.INSTANCE;
                }
                if (PGzD6265.this.initialPhoneHintScheduled) {
                    return Unit.INSTANCE;
                }
                kotlinx.coroutines.flow.CWlPQz9u uiState = sprintScreenHostApiDtqdTx.getUiState();
                MY3jR mY3jR = new MY3jR(null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.eTQUrp(uiState, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PGzD6265.this.nXpFZpm(this.$mobileViewModel);
            PGzD6265.this.initialPhoneHintScheduled = true;
            if (!PGzD6265.this.yCg4C59z(this.$mobileViewModel)) {
                PGzD6265.ydWkWRd(PGzD6265.this, false, 1, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements androidx.compose.runtime.UvR31Td {
        public final /* synthetic */ Observer eszJ2B0a;

        public SFMiYa(Observer observer) {
            this.eszJ2B0a = observer;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            net.one97.paytm.oauth.h5.Qq2TyU2J.ivfTYNl().deleteObserver(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ SprintScreenHostApi $api;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(SprintScreenHostApi sprintScreenHostApi, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$api = sprintScreenHostApi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new U080F(this.$api, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(120, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3e
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                r6.label = r3
                r4 = 48
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L2c
                goto L3d
            L2c:
                net.one97.paytm.oauth.sprint.login.host.PGzD6265 r7 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.this
                com.paytm.sprint.sdk.SprintScreenHostApi r1 = r6.$api
                net.one97.paytm.oauth.sprint.login.host.PGzD6265.nixfT0(r7, r1)
                r6.label = r2
                r1 = 120(0x78, double:5.93E-322)
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r6)
                if (r7 != r0) goto L3e
            L3d:
                return r0
            L3e:
                net.one97.paytm.oauth.sprint.login.host.PGzD6265 r7 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.this
                com.paytm.sprint.sdk.SprintScreenHostApi r0 = r6.$api
                net.one97.paytm.oauth.sprint.login.host.PGzD6265.nixfT0(r7, r0)
                net.one97.paytm.oauth.sprint.login.host.PGzD6265 r7 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.this
                net.one97.paytm.oauth.sprint.login.host.PGzD6265.o5jRF(r7, r3)
                net.one97.paytm.oauth.sprint.login.host.PGzD6265 r7 = net.one97.paytm.oauth.sprint.login.host.PGzD6265.this
                r0 = 0
                net.one97.paytm.oauth.sprint.login.host.PGzD6265.hTBFqFPh(r7, r0)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.host.PGzD6265.U080F.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements androidx.compose.runtime.UvR31Td {
        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            EY5bX.eszJ2B0a.eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $sprintHostApiState$delegate;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(SprintScreenUiState sprintScreenUiState, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(sprintScreenUiState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this.L$0;
                return Boxing.boxBoolean((sprintScreenUiState.isLoading() || sprintScreenUiState.getComponent() == null) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(FjjWA4N fjjWA4N, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$sprintHostApiState$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new W7Cnq5(this.$sprintHostApiState$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenHostApi sprintScreenHostApiDtqdTx = PGzD6265.dtqdTx(this.$sprintHostApiState$delegate);
                if (sprintScreenHostApiDtqdTx == null) {
                    return Unit.INSTANCE;
                }
                p535rg.AAnYcst.dUI84("sprint_bind_wait_start", null, 2, null);
                kotlinx.coroutines.flow.CWlPQz9u uiState = sprintScreenHostApiDtqdTx.getUiState();
                MY3jR mY3jR = new MY3jR(null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.eTQUrp(uiState, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p535rg.AAnYcst.dUI84("sprint_bind_complete", null, 2, null);
            FragmentActivity activity = PGzD6265.this.getActivity();
            if (activity == null) {
                activity = null;
            }
            if (activity != null) {
                p535rg.LNd998w.eszJ2B0a.eszJ2B0a(activity);
                p535rg.AAnYcst.dUI84("loaders_finished", null, 2, null);
                p261ig.LNd998w lNd998wBsO5Vo = p261ig.LNd998w.bsO5Vo();
                p535rg.AAnYcst.eLbhX59K(activity, net.one97.paytm.oauth.sprint.login.layout.EY5bX.eszJ2B0a.aXYSYCVY(lNd998wBsO5Vo.gOqrBax(), lNd998wBsO5Vo.yiLiUsMh()) instanceof net.one97.paytm.oauth.sprint.login.layout.EY5bX.MY3jR);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ AjKBk $localeRefreshEpoch$delegate;
        final /* synthetic */ LoginMobileViewModel $mobileViewModel;
        final /* synthetic */ SprintModelParcelable $parcel;
        final /* synthetic */ FjjWA4N $sprintHostApiState$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(LoginMobileViewModel loginMobileViewModel, SprintModelParcelable sprintModelParcelable, Context context, FjjWA4N fjjWA4N, AjKBk ajKBk, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$mobileViewModel = loginMobileViewModel;
            this.$parcel = sprintModelParcelable;
            this.$appContext = context;
            this.$sprintHostApiState$delegate = fjjWA4N;
            this.$localeRefreshEpoch$delegate = ajKBk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$mobileViewModel, this.$parcel, this.$appContext, this.$sprintHostApiState$delegate, this.$localeRefreshEpoch$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SprintScreenHostApi sprintScreenHostApiDtqdTx = PGzD6265.dtqdTx(this.$sprintHostApiState$delegate);
            if (sprintScreenHostApiDtqdTx == null) {
                return Unit.INSTANCE;
            }
            this.$mobileViewModel.kwniG();
            p565sg.LNd998w lNd998w = p565sg.LNd998w.eszJ2B0a;
            SprintModelParcelable sprintModelParcelable = this.$parcel;
            Context context = this.$appContext;
            Intrinsics.checkNotNull(context);
            lNd998w.aXYSYCVY(sprintScreenHostApiDtqdTx, sprintModelParcelable, context, PGzD6265.y2LsG(this.$localeRefreshEpoch$delegate));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aDAs2Wj(FjjWA4N fjjWA4N, SprintScreenHostApi sprintScreenHostApi) {
        fjjWA4N.setValue(sprintScreenHostApi);
    }

    public static final void bPMWP(AjKBk ajKBk, int i10) {
        ajKBk.dUI84(i10);
    }

    public static final Unit bglEEIR(PGzD6265 pGzD6265) {
        pGzD6265.phoneHintLaunchAttempted = false;
        pGzD6265.autoProceedAfterHint = false;
        pGzD6265.vpxfL5(true);
        return Unit.INSTANCE;
    }

    public static final FragmentActivity cHqesYC(PGzD6265 pGzD6265) {
        FragmentActivity activity = pGzD6265.getActivity();
        if (activity != null) {
            return activity;
        }
        return null;
    }

    public static final SprintScreenHostApi dtqdTx(FjjWA4N fjjWA4N) {
        return (SprintScreenHostApi) fjjWA4N.getValue();
    }

    public static final Unit eLTtT(FragmentActivity fragmentActivity, PGzD6265 pGzD6265, boolean z10) {
        net.one97.paytm.oauth.sprint.login.host.RFQ3AA8 rfq3aa8 = net.one97.paytm.oauth.sprint.login.host.RFQ3AA8.eszJ2B0a;
        FragmentManager parentFragmentManager = pGzD6265.getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        rfq3aa8.eszJ2B0a(fragmentActivity, parentFragmentManager, z10);
        return Unit.INSTANCE;
    }

    public static final Map egPsQi(QwG7ExJ qwG7ExJ) {
        return (Map) qwG7ExJ.getValue();
    }

    public static final Activity hYBrF(PGzD6265 pGzD6265) {
        return pGzD6265.getActivity();
    }

    public static final Unit hmKWj3(LoginMobileViewModel loginMobileViewModel) {
        loginMobileViewModel.lLajV96G();
        return Unit.INSTANCE;
    }

    public static final androidx.compose.runtime.UvR31Td iQdQxA(Map map, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        EY5bX.eszJ2B0a.eszJ2B0a(map);
        return new VVpVRy();
    }

    public static final androidx.compose.runtime.UvR31Td ii763sXT(final LoginMobileViewModel loginMobileViewModel, final PGzD6265 pGzD6265, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Observer observer = new Observer() { // from class: net.one97.paytm.oauth.sprint.login.host.U080F
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) throws IOException {
                PGzD6265.ujRx4Hw0(loginMobileViewModel, pGzD6265, observable, obj);
            }
        };
        net.one97.paytm.oauth.h5.Qq2TyU2J.ivfTYNl().addObserver(observer);
        return new SFMiYa(observer);
    }

    public static final androidx.compose.runtime.UvR31Td k5jtefQd(PGzD6265 pGzD6265, final DefaultStateProvider defaultStateProvider, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        UjGBKKw ujGBKKw = UjGBKKw.eszJ2B0a;
        ujGBKKw.oZ7qYn(new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PGzD6265.oTNo2(defaultStateProvider, ((Boolean) obj).booleanValue());
            }
        });
        View view = pGzD6265.getView();
        if (view != null) {
            ujGBKKw.rjljd6i(view, pGzD6265.getActivity());
        }
        return new Lx1jI();
    }

    public static final Unit l67YuttP(Function0 function0) {
        Object objInvoke = function0.invoke();
        net.one97.paytm.oauth.sprint.login.host.LNd998w lNd998w = objInvoke instanceof net.one97.paytm.oauth.sprint.login.host.LNd998w ? (net.one97.paytm.oauth.sprint.login.host.LNd998w) objInvoke : null;
        if (lNd998w != null) {
            lNd998w.htsFy();
        }
        return Unit.INSTANCE;
    }

    public static final Unit lJbmTkk(LoginMobileViewModel loginMobileViewModel) {
        loginMobileViewModel.kYt7w();
        return Unit.INSTANCE;
    }

    public static final Unit oTNo2(DefaultStateProvider defaultStateProvider, boolean z10) {
        defaultStateProvider.setValue("showLoginFooter", z10 ? "true" : SDKConstants.FALSE);
        return Unit.INSTANCE;
    }

    public static final Unit qi41xwp(PGzD6265 pGzD6265, int i10, Intent intent) throws IOException {
        pGzD6265.qCGxj(i10, intent);
        return Unit.INSTANCE;
    }

    public static final Activity rVUZ0kT(Function0 function0) {
        return (Activity) function0.invoke();
    }

    public static final void ujRx4Hw0(LoginMobileViewModel loginMobileViewModel, PGzD6265 pGzD6265, Observable observable, Object obj) throws IOException {
        Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("redirectionType", "");
        if (Intrinsics.areEqual(string, "h5_login_failure")) {
            loginMobileViewModel.gUh8W();
            loginMobileViewModel.kYt7w();
        } else if (Intrinsics.areEqual(string, "reload_login_page")) {
            pGzD6265.phoneHintLaunchAttempted = true;
            String string2 = bundle.getString("login_mobile");
            loginMobileViewModel.i8UtiT(string2 != null ? string2 : "");
            pGzD6265.vpxfL5(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    public static final void wfoNLtWI(Context context, Ref.ObjectRef objectRef, LoginMobileViewModel loginMobileViewModel, AjKBk ajKBk, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) throws IOException {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME) {
            p565sg.LNd998w lNd998w = p565sg.LNd998w.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            ?? EszJ2B0a = lNd998w.eszJ2B0a(context);
            if (Intrinsics.areEqual((Object) EszJ2B0a, objectRef.element)) {
                loginMobileViewModel.kwniG();
                return;
            }
            objectRef.element = EszJ2B0a;
            loginMobileViewModel.kwniG();
            bPMWP(ajKBk, y2LsG(ajKBk) + 1);
        }
    }

    public static final int y2LsG(AjKBk ajKBk) {
        return ajKBk.zDWsfFRp();
    }

    public static /* synthetic */ void ydWkWRd(PGzD6265 pGzD6265, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        pGzD6265.vpxfL5(z10);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public static final androidx.compose.runtime.UvR31Td zHXKq7(final Context context, androidx.lifecycle.RkdvoZ rkdvoZ, final LoginMobileViewModel loginMobileViewModel, final AjKBk ajKBk, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        p565sg.LNd998w lNd998w = p565sg.LNd998w.eszJ2B0a;
        Intrinsics.checkNotNull(context);
        objectRef.element = lNd998w.eszJ2B0a(context);
        androidx.lifecycle.XR9Xco xR9Xco = new androidx.lifecycle.XR9Xco() { // from class: net.one97.paytm.oauth.sprint.login.host.NUIvmoc
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ2, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) throws IOException {
                PGzD6265.wfoNLtWI(context, objectRef, loginMobileViewModel, ajKBk, rkdvoZ2, mY3jR);
            }
        };
        rkdvoZ.getLifecycle().eszJ2B0a(xR9Xco);
        return new Bv3FS(rkdvoZ, xR9Xco);
    }

    /* JADX WARN: Code duplicated, block: B:180:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x02fe  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.paytm.sprint.sdk.SprintFragment
    public void SprintFragmentBody(SprintModelParcelable parcel, androidx.compose.runtime.SFMiYa sFMiYa, int i10) throws IOException {
        SprintModel sprintModel;
        Intent intent;
        String stringExtra;
        Object obj;
        LoginMobileViewModel loginMobileViewModel;
        Object obj2;
        Object xbU7b;
        LoginMobileViewModel loginMobileViewModel2;
        FjjWA4N fjjWA4N;
        net.one97.paytm.oauth.sprint.login.host.LNd998w lNd998w;
        boolean z10;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        sFMiYa.rJCQt16(-1446700144);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1446700144, i10, -1, "net.one97.paytm.oauth.sprint.login.host.LoginSprintFragment.SprintFragmentBody (LoginSprintFragment.kt:331)");
        }
        Unit unit = Unit.INSTANCE;
        sFMiYa.rJCQt16(387014658);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new AAnYcst(null);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV, sFMiYa, 6);
        sFMiYa.rJCQt16(387017903);
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387034849);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.O5Z56VT6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PGzD6265.cHqesYC(this.njNibPNp);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        final Function0 function0 = (Function0) objSgXstV2;
        sFMiYa.uYRSwDm();
        Object activity = getActivity();
        sFMiYa.rJCQt16(387037635);
        int i11 = (i10 & 14) ^ 6;
        boolean zMTWLV = sFMiYa.mTWLV(activity) | ((i11 > 4 && sFMiYa.mTWLV(parcel)) || (i10 & 6) == 4);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
            SprintModel sprintModel2 = parcel.toSprintModel();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                sprintModel2 = net.one97.paytm.oauth.sprint.login.host.JQAVH.eszJ2B0a.eszJ2B0a(sprintModel2, activity2);
            }
            objSgXstV3 = sprintModel2;
            sFMiYa.z3luKc(objSgXstV3);
        }
        SprintModel sprintModel3 = (SprintModel) objSgXstV3;
        sFMiYa.uYRSwDm();
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        final Context applicationContext = context.getApplicationContext();
        sFMiYa.rJCQt16(387051252);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
            objSgXstV4 = ANdw3bYe.eszJ2B0a(0);
            sFMiYa.z3luKc(objSgXstV4);
        }
        final AjKBk ajKBk = (AjKBk) objSgXstV4;
        sFMiYa.uYRSwDm();
        int iY2LsG = y2LsG(ajKBk);
        sFMiYa.rJCQt16(387053583);
        boolean zN84TFkA9 = sFMiYa.n84TFkA9(iY2LsG);
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (zN84TFkA9 || objSgXstV5 == mY3jR.eszJ2B0a()) {
            p565sg.N1vNRFSd n1vNRFSd = p565sg.N1vNRFSd.eszJ2B0a;
            Intrinsics.checkNotNull(applicationContext);
            objSgXstV5 = n1vNRFSd.eszJ2B0a(applicationContext, y2LsG(ajKBk));
            sFMiYa.z3luKc(objSgXstV5);
        }
        String str = (String) objSgXstV5;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387058557);
        Object objSgXstV6 = sFMiYa.sgXstV();
        if (objSgXstV6 == mY3jR.eszJ2B0a()) {
            Db8eU7XV db8eU7XV = Db8eU7XV.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            objSgXstV6 = Db8eU7XV.oZ7qYn(db8eU7XV, contextRequireContext, null, 2, null);
            sFMiYa.z3luKc(objSgXstV6);
        }
        Function1 function1 = (Function1) objSgXstV6;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387061915);
        Object objSgXstV7 = sFMiYa.sgXstV();
        if (objSgXstV7 == mY3jR.eszJ2B0a()) {
            Db8eU7XV db8eU7XV2 = Db8eU7XV.eszJ2B0a;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            objSgXstV7 = Db8eU7XV.osx7Pl0E(db8eU7XV2, contextRequireContext2, null, 2, null);
            sFMiYa.z3luKc(objSgXstV7);
        }
        Function1 function2 = (Function1) objSgXstV7;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387066000);
        boolean zMTWLV2 = sFMiYa.mTWLV(sprintModel3) | sFMiYa.mTWLV(context);
        Object objSgXstV8 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV8 == mY3jR.eszJ2B0a()) {
            Db8eU7XV db8eU7XV3 = Db8eU7XV.eszJ2B0a;
            sprintModel = sprintModel3;
            objSgXstV8 = Db8eU7XV.zPJpxWz(db8eU7XV3, sprintModel, Db8eU7XV.q1ORKN(db8eU7XV3, context, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.AXWzg4r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PGzD6265.rVUZ0kT(function0);
                }
            }, null, 4, null), xnFvJEz, function1, function2, null, null, 96, null);
            sFMiYa.z3luKc(objSgXstV8);
        } else {
            sprintModel = sprintModel3;
        }
        SprintScreenDependencies sprintScreenDependencies = (SprintScreenDependencies) objSgXstV8;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387084764);
        Object objSgXstV9 = sFMiYa.sgXstV();
        if (objSgXstV9 == mY3jR.eszJ2B0a()) {
            p596tg.LNd998w lNd998w2 = p596tg.LNd998w.eszJ2B0a;
            Intrinsics.checkNotNull(applicationContext);
            objSgXstV9 = lNd998w2.eLbhX59K(applicationContext);
            sFMiYa.z3luKc(objSgXstV9);
        }
        tg.LNd998w.MY3jR mY3jR2 = (tg.LNd998w.MY3jR) objSgXstV9;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387087975);
        Object objSgXstV10 = sFMiYa.sgXstV();
        if (objSgXstV10 == mY3jR.eszJ2B0a()) {
            objSgXstV10 = p656vg.AAnYcst.zDWsfFRp.eszJ2B0a(getArguments());
            sFMiYa.z3luKc(objSgXstV10);
        }
        p656vg.AAnYcst aAnYcst = (p656vg.AAnYcst) objSgXstV10;
        sFMiYa.uYRSwDm();
        Object activity3 = getActivity();
        sFMiYa.rJCQt16(387091030);
        boolean zMTWLV3 = sFMiYa.mTWLV(activity3);
        Object objSgXstV11 = sFMiYa.sgXstV();
        if (zMTWLV3 || objSgXstV11 == mY3jR.eszJ2B0a()) {
            FragmentActivity activity4 = getActivity();
            Object string = (activity4 == null || (intent = activity4.getIntent()) == null || (stringExtra = intent.getStringExtra("login_mobile")) == null) ? null : StringsKt.trim((CharSequence) stringExtra).toString();
            if (string == null) {
                string = "";
            }
            objSgXstV11 = string;
            sFMiYa.z3luKc(objSgXstV11);
        }
        String str2 = (String) objSgXstV11;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387097876);
        boolean zMTWLV4 = sFMiYa.mTWLV(mY3jR2);
        Object objSgXstV12 = sFMiYa.sgXstV();
        if (zMTWLV4 || objSgXstV12 == mY3jR.eszJ2B0a()) {
            DefaultStateProvider defaultStateProvider = new DefaultStateProvider();
            defaultStateProvider.setAll(p656vg.XbU7b.eszJ2B0a.aXYSYCVY(mY3jR2.eszJ2B0a(), mY3jR2.eLbhX59K(), p656vg.MY3jR.eszJ2B0a.eszJ2B0a(applicationContext)));
            sFMiYa.z3luKc(defaultStateProvider);
            obj = defaultStateProvider;
        } else {
            obj = objSgXstV12;
        }
        final DefaultStateProvider defaultStateProvider2 = (DefaultStateProvider) obj;
        sFMiYa.uYRSwDm();
        View view = getView();
        sFMiYa.rJCQt16(387114762);
        boolean zANB31q = sFMiYa.aNB31q(defaultStateProvider2) | sFMiYa.aNB31q(this);
        Object objSgXstV13 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV13 == mY3jR.eszJ2B0a()) {
            objSgXstV13 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return PGzD6265.k5jtefQd(this.njNibPNp, defaultStateProvider2, (androidx.compose.runtime.O0DWnU) obj3);
                }
            };
            sFMiYa.z3luKc(objSgXstV13);
        }
        sFMiYa.uYRSwDm();
        int i12 = DefaultStateProvider.$stable;
        androidx.compose.runtime.CWlPQz9u.aXYSYCVY(defaultStateProvider2, view, (Function1) objSgXstV13, sFMiYa, i12);
        sFMiYa.rJCQt16(387131574);
        boolean zMTWLV5 = sFMiYa.mTWLV(defaultStateProvider2) | sFMiYa.mTWLV(mY3jR2) | sFMiYa.mTWLV(str2);
        Object objSgXstV14 = sFMiYa.sgXstV();
        if (zMTWLV5) {
            Intrinsics.checkNotNull(applicationContext);
            loginMobileViewModel = new LoginMobileViewModel(applicationContext, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PGzD6265.verQq(defaultStateProvider2);
                }
            });
            loginMobileViewModel.o8XBpFs(new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.XR9Xco
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PGzD6265.l67YuttP(function0);
                }
            });
            loginMobileViewModel.eeGvX4e(mY3jR2);
            loginMobileViewModel.vZ7b2(aAnYcst.eszJ2B0a());
            if (str2.length() > 0) {
                loginMobileViewModel.wsnPLH(str2);
            } else if (mY3jR2.aXYSYCVY() != null) {
                loginMobileViewModel.q621agW(mY3jR2.aXYSYCVY());
            }
            sFMiYa.z3luKc(loginMobileViewModel);
            obj2 = loginMobileViewModel;
        } else {
            obj2 = objSgXstV14;
            if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                Intrinsics.checkNotNull(applicationContext);
                loginMobileViewModel = new LoginMobileViewModel(applicationContext, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PGzD6265.verQq(defaultStateProvider2);
                    }
                });
                loginMobileViewModel.o8XBpFs(new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.XR9Xco
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PGzD6265.l67YuttP(function0);
                    }
                });
                loginMobileViewModel.eeGvX4e(mY3jR2);
                loginMobileViewModel.vZ7b2(aAnYcst.eszJ2B0a());
                if (str2.length() > 0) {
                    loginMobileViewModel.wsnPLH(str2);
                } else if (mY3jR2.aXYSYCVY() != null) {
                    loginMobileViewModel.q621agW(mY3jR2.aXYSYCVY());
                }
                sFMiYa.z3luKc(loginMobileViewModel);
                obj2 = loginMobileViewModel;
            }
        }
        LoginMobileViewModel loginMobileViewModel3 = (LoginMobileViewModel) obj2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387158634);
        Object objSgXstV15 = sFMiYa.sgXstV();
        if (objSgXstV15 == mY3jR.eszJ2B0a()) {
            objSgXstV15 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
            sFMiYa.z3luKc(objSgXstV15);
        }
        FjjWA4N fjjWA4N2 = (FjjWA4N) objSgXstV15;
        sFMiYa.uYRSwDm();
        Integer numValueOf = Integer.valueOf(y2LsG(ajKBk));
        SprintScreenHostApi sprintScreenHostApiDtqdTx = dtqdTx(fjjWA4N2);
        sFMiYa.rJCQt16(387163167);
        boolean zANB31q2 = sFMiYa.aNB31q(loginMobileViewModel3) | ((i11 > 4 && sFMiYa.aNB31q(parcel)) || (i10 & 6) == 4) | sFMiYa.aNB31q(applicationContext);
        Object objSgXstV16 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV16 == mY3jR.eszJ2B0a()) {
            loginMobileViewModel2 = loginMobileViewModel3;
            fjjWA4N = fjjWA4N2;
            xbU7b = new XbU7b(loginMobileViewModel2, parcel, applicationContext, fjjWA4N, ajKBk, null);
            sFMiYa.z3luKc(xbU7b);
        } else {
            xbU7b = objSgXstV16;
            loginMobileViewModel2 = loginMobileViewModel3;
            fjjWA4N = fjjWA4N2;
        }
        sFMiYa.uYRSwDm();
        final LoginMobileViewModel loginMobileViewModel4 = loginMobileViewModel2;
        FjjWA4N fjjWA4N3 = fjjWA4N;
        androidx.compose.runtime.CWlPQz9u.ivfTYNl(numValueOf, sprintScreenHostApiDtqdTx, loginMobileViewModel4, (Function2) xbU7b, sFMiYa, 0);
        SprintScreenHostApi sprintScreenHostApiDtqdTx2 = dtqdTx(fjjWA4N3);
        sFMiYa.rJCQt16(387172826);
        boolean zANB31q3 = sFMiYa.aNB31q(this);
        Object objSgXstV17 = sFMiYa.sgXstV();
        if (zANB31q3 || objSgXstV17 == mY3jR.eszJ2B0a()) {
            objSgXstV17 = new W7Cnq5(fjjWA4N3, null);
            sFMiYa.z3luKc(objSgXstV17);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(sprintScreenHostApiDtqdTx2, (Function2) objSgXstV17, sFMiYa, 0);
        sFMiYa.rJCQt16(387203708);
        boolean zANB31q4 = sFMiYa.aNB31q(this) | sFMiYa.aNB31q(loginMobileViewModel4) | sFMiYa.aNB31q(defaultStateProvider2);
        Object objSgXstV18 = sFMiYa.sgXstV();
        if (zANB31q4 || objSgXstV18 == mY3jR.eszJ2B0a()) {
            objSgXstV18 = new GU39Hcg(loginMobileViewModel4, defaultStateProvider2, null);
            sFMiYa.z3luKc(objSgXstV18);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.osx7Pl0E(loginMobileViewModel4, defaultStateProvider2, (Function2) objSgXstV18, sFMiYa, i12 << 3);
        SprintScreenHostApi sprintScreenHostApiDtqdTx3 = dtqdTx(fjjWA4N3);
        sFMiYa.rJCQt16(387209493);
        boolean zANB31q5 = sFMiYa.aNB31q(loginMobileViewModel4);
        Object objSgXstV19 = sFMiYa.sgXstV();
        if (zANB31q5 || objSgXstV19 == mY3jR.eszJ2B0a()) {
            objSgXstV19 = new HicDZW(loginMobileViewModel4, fjjWA4N3, null);
            sFMiYa.z3luKc(objSgXstV19);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.osx7Pl0E(loginMobileViewModel4, sprintScreenHostApiDtqdTx3, (Function2) objSgXstV19, sFMiYa, 0);
        sFMiYa.rJCQt16(387229533);
        boolean zANB31q6 = sFMiYa.aNB31q(defaultStateProvider2) | sFMiYa.aNB31q(loginMobileViewModel4);
        Object objSgXstV20 = sFMiYa.sgXstV();
        if (zANB31q6 || objSgXstV20 == mY3jR.eszJ2B0a()) {
            objSgXstV20 = new JQAVH(defaultStateProvider2, loginMobileViewModel4, null);
            sFMiYa.z3luKc(objSgXstV20);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.osx7Pl0E(defaultStateProvider2, loginMobileViewModel4, (Function2) objSgXstV20, sFMiYa, i12);
        final androidx.lifecycle.RkdvoZ rkdvoZ = (androidx.lifecycle.RkdvoZ) sFMiYa.gA0EO(androidx.lifecycle.compose.RFQ3AA8.eLbhX59K());
        sFMiYa.rJCQt16(387244726);
        boolean zANB31q7 = sFMiYa.aNB31q(applicationContext) | sFMiYa.aNB31q(loginMobileViewModel4) | sFMiYa.aNB31q(rkdvoZ);
        Object objSgXstV21 = sFMiYa.sgXstV();
        if (zANB31q7 || objSgXstV21 == mY3jR.eszJ2B0a()) {
            objSgXstV21 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.H8UuVVi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return PGzD6265.zHXKq7(applicationContext, rkdvoZ, loginMobileViewModel4, ajKBk, (androidx.compose.runtime.O0DWnU) obj3);
                }
            };
            sFMiYa.z3luKc(objSgXstV21);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.eszJ2B0a(rkdvoZ, loginMobileViewModel4, applicationContext, (Function1) objSgXstV21, sFMiYa, 0);
        sFMiYa.rJCQt16(387272683);
        Object objSgXstV22 = sFMiYa.sgXstV();
        if (objSgXstV22 == mY3jR.eszJ2B0a()) {
            objSgXstV22 = IvVqPzQ.eszJ2B0a.eszJ2B0a();
            sFMiYa.z3luKc(objSgXstV22);
        }
        Map map = (Map) objSgXstV22;
        sFMiYa.uYRSwDm();
        SprintScreenHostApi sprintScreenHostApiDtqdTx4 = dtqdTx(fjjWA4N3);
        sFMiYa.rJCQt16(387276870);
        boolean zANB31q8 = sFMiYa.aNB31q(this) | sFMiYa.aNB31q(loginMobileViewModel4);
        Object objSgXstV23 = sFMiYa.sgXstV();
        if (zANB31q8 || objSgXstV23 == mY3jR.eszJ2B0a()) {
            objSgXstV23 = new RFQ3AA8(loginMobileViewModel4, fjjWA4N3, null);
            sFMiYa.z3luKc(objSgXstV23);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.osx7Pl0E(sprintScreenHostApiDtqdTx4, loginMobileViewModel4, (Function2) objSgXstV23, sFMiYa, 0);
        SprintScreenHostApi sprintScreenHostApiDtqdTx5 = dtqdTx(fjjWA4N3);
        sFMiYa.rJCQt16(387293996);
        boolean zANB31q9 = sFMiYa.aNB31q(this);
        Object objSgXstV24 = sFMiYa.sgXstV();
        if (zANB31q9 || objSgXstV24 == mY3jR.eszJ2B0a()) {
            lNd998w = null;
            objSgXstV24 = new LNd998w(fjjWA4N3, null);
            sFMiYa.z3luKc(objSgXstV24);
        } else {
            lNd998w = null;
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(sprintScreenHostApiDtqdTx5, (Function2) objSgXstV24, sFMiYa, 0);
        sFMiYa.rJCQt16(387303353);
        boolean zMTWLV6 = sFMiYa.mTWLV(loginMobileViewModel4) | sFMiYa.mTWLV(defaultStateProvider2);
        Object objSgXstV25 = sFMiYa.sgXstV();
        if (zMTWLV6 || objSgXstV25 == mY3jR.eszJ2B0a()) {
            objSgXstV25 = INSTANCE.aXYSYCVY(this, loginMobileViewModel4, function0, defaultStateProvider2);
            sFMiYa.z3luKc(objSgXstV25);
        }
        final Map map2 = (Map) objSgXstV25;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387314001);
        boolean zMTWLV7 = sFMiYa.mTWLV(map2);
        Object objSgXstV26 = sFMiYa.sgXstV();
        if (zMTWLV7 || objSgXstV26 == mY3jR.eszJ2B0a()) {
            objSgXstV26 = CollectionsKt.listOf(new net.one97.paytm.oauth.sprint.login.action.LNd998w(function0, map2));
            sFMiYa.z3luKc(objSgXstV26);
        }
        List list = (List) objSgXstV26;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(387324342);
        boolean zANB31q10 = sFMiYa.aNB31q(map2);
        Object objSgXstV27 = sFMiYa.sgXstV();
        if (zANB31q10 || objSgXstV27 == mY3jR.eszJ2B0a()) {
            objSgXstV27 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.LksRT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return PGzD6265.iQdQxA(map2, (androidx.compose.runtime.O0DWnU) obj3);
                }
            };
            sFMiYa.z3luKc(objSgXstV27);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(map2, (Function1) objSgXstV27, sFMiYa, 0);
        sFMiYa.rJCQt16(387331421);
        boolean zANB31q11 = sFMiYa.aNB31q(loginMobileViewModel4) | sFMiYa.aNB31q(this);
        Object objSgXstV28 = sFMiYa.sgXstV();
        if (zANB31q11 || objSgXstV28 == mY3jR.eszJ2B0a()) {
            objSgXstV28 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.host.RkdvoZ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return PGzD6265.ii763sXT(loginMobileViewModel4, this, (androidx.compose.runtime.O0DWnU) obj3);
                }
            };
            sFMiYa.z3luKc(objSgXstV28);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.aXYSYCVY(loginMobileViewModel4, defaultStateProvider2, (Function1) objSgXstV28, sFMiYa, i12 << 3);
        final boolean zAreEqual = Intrinsics.areEqual(egPsQi(SvaBAkIt.eszJ2B0a(defaultStateProvider2.getStateFlow(), MapsKt.emptyMap(), null, sFMiYa, 48, 2)).get("blockSystemBack"), "true");
        final FragmentActivity fragmentActivity = (FragmentActivity) function0.invoke();
        if (zAreEqual) {
            z10 = false;
        } else {
            net.one97.paytm.oauth.sprint.login.host.LNd998w lNd998w3 = fragmentActivity instanceof net.one97.paytm.oauth.sprint.login.host.LNd998w ? (net.one97.paytm.oauth.sprint.login.host.LNd998w) fragmentActivity : lNd998w;
            if (lNd998w3 == null || lNd998w3.u4hrVG5i()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        sFMiYa.rJCQt16(387385785);
        boolean zANB31q12 = sFMiYa.aNB31q(fragmentActivity) | sFMiYa.aNB31q(this) | sFMiYa.rtsRj(zAreEqual);
        Object objSgXstV29 = sFMiYa.sgXstV();
        if (zANB31q12 || objSgXstV29 == mY3jR.eszJ2B0a()) {
            objSgXstV29 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.IMpOqqn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PGzD6265.eLTtT(fragmentActivity, this, zAreEqual);
                }
            };
            sFMiYa.z3luKc(objSgXstV29);
        }
        sFMiYa.uYRSwDm();
        androidx.activity.compose.MY3jR.eszJ2B0a(z10, (Function0) objSgXstV29, sFMiYa, 0, 0);
        androidx.compose.runtime.LksRT6.aXYSYCVY(new HTDmd[]{CuakH3s9.eLbhX59K().zDWsfFRp(defaultStateProvider2), p565sg.AAnYcst.eLbhX59K().zDWsfFRp(str), ZIAa4n.eLbhX59K().zDWsfFRp(this.h5Warmup)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-340156336, true, new N1vNRFSd(sprintModel, this, zAreEqual, sprintScreenDependencies, defaultStateProvider2, list, map, function0, fjjWA4N3), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final void bnJzqfq(SprintScreenHostApi api) {
        api.dispatchAction("{\"type\":\"requestFocus\",\"componentId\":\"oauth_login_mobile\"}");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void jMuFaJ(final LoginMobileViewModel mobileViewModel, DefaultStateProvider stateProvider, FragmentActivity hostActivity) {
        if (mobileViewModel.mnnFu()) {
            mobileViewModel.pYrsb();
            LoginMobileViewModel.p5ixf7A(mobileViewModel, 0L, 1, null);
            p656vg.LNd998w lNd998w = p656vg.LNd998w.eszJ2B0a;
            p656vg.N1vNRFSd n1vNRFSdEszJ2B0a = lNd998w.eszJ2B0a(stateProvider);
            lNd998w.eLbhX59K(n1vNRFSdEszJ2B0a);
            net.one97.paytm.oauth.sprint.login.handoff.LNd998w lNd998wELbhX59K = net.one97.paytm.oauth.sprint.login.handoff.RFQ3AA8.eszJ2B0a.eLbhX59K(mobileViewModel, n1vNRFSdEszJ2B0a, mobileViewModel.getHandoffMobileSource(), mobileViewModel.getHandoffMobileFieldState());
            net.one97.paytm.oauth.sprint.login.host.N1vNRFSd n1vNRFSd = hostActivity instanceof net.one97.paytm.oauth.sprint.login.host.N1vNRFSd ? (net.one97.paytm.oauth.sprint.login.host.N1vNRFSd) hostActivity : null;
            if (n1vNRFSd == null || !n1vNRFSd.qCP0O(lNd998wELbhX59K)) {
                mobileViewModel.gUh8W();
                mobileViewModel.kYt7w();
            } else {
                net.one97.paytm.oauth.sprint.login.action.N1vNRFSd n1vNRFSd2 = net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a;
                net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.n84TFkA9(n1vNRFSd2, mobileViewModel.getHandoffMobileSource(), n1vNRFSd2.oZ7qYn(stateProvider), null, null, null, 28, null);
                p354lg.GU39Hcg.njNibPNp.eLbhX59K(new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PGzD6265.lJbmTkk(mobileViewModel);
                    }
                });
            }
        }
    }

    public final void nXpFZpm(LoginMobileViewModel mobileViewModel) {
        Intent intent;
        if (this.loginScreenLoadedAnalyticsFired) {
            return;
        }
        this.loginScreenLoadedAnalyticsFired = true;
        p354lg.Lx1jI.njNibPNp.osx7Pl0E();
        p685wg.AAnYcst aAnYcst = p685wg.AAnYcst.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        aAnYcst.eszJ2B0a(contextRequireContext);
        FragmentActivity activity = getActivity();
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("previous_screen");
        if (stringExtra == null) {
            stringExtra = "";
        }
        net.one97.paytm.oauth.sprint.login.action.N1vNRFSd n1vNRFSd = net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        n1vNRFSd.rJCQt16(contextRequireContext2, stringExtra, mobileViewModel.getHandoffMobileFieldState());
        n1vNRFSd.q1ORKN(mobileViewModel.getRawDigits());
        LoginMobileViewModel.Companion companion = LoginMobileViewModel.INSTANCE;
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        if (companion.eszJ2B0a(contextRequireContext3)) {
            n1vNRFSd.jAM6dcNA(mobileViewModel.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String().zDWsfFRp(), "sim_or_stash");
        }
    }

    @Override // com.paytm.sprint.sdk.SprintFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            QChIE25g.eszJ2B0a.aXYSYCVY(activity);
        }
        if (SprintSDK.INSTANCE.isInitialized()) {
            return;
        }
        fc6oya3h.XbU7b activity2 = getActivity();
        net.one97.paytm.oauth.sprint.login.host.XbU7b xbU7b = activity2 instanceof net.one97.paytm.oauth.sprint.login.host.XbU7b ? (net.one97.paytm.oauth.sprint.login.host.XbU7b) activity2 : null;
        if (xbU7b != null) {
            xbU7b.bYzRfh("sprint_not_initialized");
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            UvR31Td.eszJ2B0a.eszJ2B0a(activity);
        }
    }

    @Override // com.paytm.sprint.sdk.SprintFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Qq2TyU2J.eszJ2B0a.eszJ2B0a(getArguments(), activity);
        }
        super.onCreate(savedInstanceState);
        p535rg.AAnYcst.dUI84("fragment_onCreate", null, 2, null);
        if (savedInstanceState != null) {
            net.one97.paytm.oauth.sprint.login.handoff.MY3jR.zDWsfFRp.eszJ2B0a(getActivity());
        }
        this.phoneHintLauncher = new p596tg.XR9Xco(this, new Function2() { // from class: net.one97.paytm.oauth.sprint.login.host.Bv3FS
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PGzD6265.qi41xwp(this.njNibPNp, ((Integer) obj).intValue(), (Intent) obj2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.h5Warmup.zDWsfFRp(getActivity());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            QChIE25g.eszJ2B0a.eszJ2B0a(activity);
        }
        View view = getView();
        if (view != null) {
            UjGBKKw.eszJ2B0a.zDWsfFRp(view);
            CWlPQz9u.eszJ2B0a.rjljd6i(getActivity(), view);
        }
        p354lg.GU39Hcg.njNibPNp.osx7Pl0E();
        p354lg.Lx1jI.njNibPNp.osx7Pl0E();
        this.sprintHostApi = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        FragmentActivity activity;
        super.onResume();
        View view = getView();
        if (view == null || (activity = getActivity()) == null) {
            return;
        }
        UjGBKKw.eszJ2B0a.rjljd6i(view, activity);
        CWlPQz9u.eszJ2B0a.qLLw0g(activity, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        super.onStart();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            UvR31Td.eszJ2B0a.eszJ2B0a(activity2);
        }
        View view = getView();
        if (view == null || (activity = getActivity()) == null) {
            return;
        }
        UjGBKKw.eszJ2B0a.rjljd6i(view, activity);
        CWlPQz9u.eszJ2B0a.qLLw0g(activity, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        CWlPQz9u cWlPQz9u;
        View viewZPJpxWz;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        UjGBKKw.eszJ2B0a.ivfTYNl(view, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PGzD6265.hYBrF(this.njNibPNp);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity == null || (viewZPJpxWz = (cWlPQz9u = CWlPQz9u.eszJ2B0a).zPJpxWz(activity, view)) == null) {
            return;
        }
        cWlPQz9u.eLbhX59K(activity, viewZPJpxWz);
    }

    public final void qCGxj(int resultCode, Intent data) throws IOException {
        if (resultCode != -1) {
            this.autoProceedAfterHint = false;
            LoginMobileViewModel loginMobileViewModel = this.mobileViewModelRef;
            if (loginMobileViewModel != null) {
                loginMobileViewModel.kYt7w();
            }
            vpxfL5(true);
            return;
        }
        LoginMobileViewModel loginMobileViewModel2 = this.mobileViewModelRef;
        if (loginMobileViewModel2 == null) {
            return;
        }
        p596tg.H8UuVVi h8UuVVi = p596tg.H8UuVVi.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strEszJ2B0a = h8UuVVi.eszJ2B0a(resultCode, data, contextRequireContext, loginMobileViewModel2.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String());
        if (strEszJ2B0a == null) {
            return;
        }
        p685wg.MY3jR.eszJ2B0a.zPJpxWz();
        loginMobileViewModel2.hdY4U1I(strEszJ2B0a);
        if (this.autoProceedAfterHint && (loginMobileViewModel2.mbqfW() instanceof tg.U080F.AAnYcst)) {
            this.autoProceedAfterHint = false;
            DefaultStateProvider defaultStateProvider = this.stateProviderRef;
            FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            }
            jMuFaJ(loginMobileViewModel2, defaultStateProvider, activity);
        }
    }

    public final void vpxfL5(boolean allowRepeat) {
        if (!this.mobileFieldAutoFocusDone || allowRepeat) {
            SprintScreenHostApi sprintScreenHostApi = this.sprintHostApi;
            androidx.lifecycle.RkdvoZ rkdvoZ = (androidx.lifecycle.RkdvoZ) getViewLifecycleOwnerLiveData().getValue();
            if (sprintScreenHostApi == null || rkdvoZ == null) {
                this.pendingMobileFieldFocus = true;
            } else {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(rkdvoZ), null, null, new U080F(sprintScreenHostApi, null), 3, null);
            }
        }
    }

    public final boolean yCg4C59z(final LoginMobileViewModel mobileViewModel) {
        if (this.phoneHintLaunchAttempted || !p261ig.LNd998w.bsO5Vo().iQJlO() || !mobileViewModel.zqwV0()) {
            return false;
        }
        FragmentActivity activity = getActivity();
        p596tg.XR9Xco xR9Xco = null;
        if (activity == null) {
            activity = null;
        }
        if (activity == null || p685wg.RFQ3AA8.LOGIN_MOBILE_PICKER.isThreatDetected(activity)) {
            return false;
        }
        this.phoneHintLaunchAttempted = true;
        this.autoProceedAfterHint = true;
        p596tg.XR9Xco xR9Xco2 = this.phoneHintLauncher;
        if (xR9Xco2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoneHintLauncher");
        } else {
            xR9Xco = xR9Xco2;
        }
        xR9Xco.osx7Pl0E(activity, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PGzD6265.hmKWj3(mobileViewModel);
            }
        }, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PGzD6265.bglEEIR(this.njNibPNp);
            }
        });
        return true;
    }

    public static final DefaultStateProvider verQq(DefaultStateProvider defaultStateProvider) {
        return defaultStateProvider;
    }
}
