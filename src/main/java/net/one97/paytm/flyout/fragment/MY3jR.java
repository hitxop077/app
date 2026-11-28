package net.one97.paytm.flyout.fragment;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements SprintCustomActionables {
    public final String aXYSYCVY;
    public final Map eLbhX59K;
    public final LeftFlyoutViewModel eszJ2B0a;
    public static final C1625MY3jR zDWsfFRp = new C1625MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<Unit>> continuation) {
            return MY3jR.this.new AAnYcst(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.eszJ2B0a.i8UtiT(true);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<Unit>> continuation) {
            return MY3jR.this.new LNd998w(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LeftFlyoutViewModel.p5ixf7A(MY3jR.this.eszJ2B0a, p229he.W7Cnq5.ln_profile_signup, null, 2, null);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.flyout.fragment.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1625MY3jR {
        public /* synthetic */ C1625MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1625MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<Unit>> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LeftFlyoutViewModel.p5ixf7A(MY3jR.this.eszJ2B0a, p229he.W7Cnq5.ln_profile_login, null, 2, null);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    public MY3jR(LeftFlyoutViewModel leftFlyoutViewModel) {
        Intrinsics.checkNotNullParameter(leftFlyoutViewModel, "leftFlyoutViewModel");
        this.eszJ2B0a = leftFlyoutViewModel;
        this.aXYSYCVY = p497q7.SFMiYa.URL_TYPE_FLYOUT;
        this.eLbhX59K = MapsKt.mapOf(TuplesKt.to("closeDrawer", new AAnYcst(null)), TuplesKt.to("login", new RFQ3AA8(null)), TuplesKt.to("signup", new LNd998w(null)));
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public String getDelegateKey() {
        return this.aXYSYCVY;
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public Map getMethodHandlers() {
        return this.eLbhX59K;
    }
}
