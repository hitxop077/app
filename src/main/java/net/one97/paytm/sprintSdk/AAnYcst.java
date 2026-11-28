package net.one97.paytm.sprintSdk;

import Z1.RXa.UMYqOM;
import android.app.Activity;
import android.content.Context;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements SprintCustomActionables {
    public final String aXYSYCVY;
    public final Map eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.sprintSdk.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2035AAnYcst extends SuspendLambda implements Function3 {
        int label;

        public C2035AAnYcst(Continuation<? super C2035AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            return AAnYcst.this.new C2035AAnYcst(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ResponseResult.INSTANCE.success(p497q7.LNd998w.d3penA(AAnYcst.this.eszJ2B0a));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(continuation);
            rfq3aa8.L$0 = platformContext;
            return rfq3aa8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ResponseResult responseResult;
            ResponseResult responseResultSuccess;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PlatformContext platformContext = (PlatformContext) this.L$0;
                responseResult = null;
                Context androidContext = platformContext != null ? platformContext.getAndroidContext() : null;
                Activity activity = androidContext instanceof Activity ? (Activity) androidContext : null;
                if (activity != null) {
                    this.label = 1;
                    obj = net.one97.paytm.sprintSdk.RFQ3AA8.eszJ2B0a(activity, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return (responseResult != null || (responseResultSuccess = ResponseResult.INSTANCE.success(responseResult)) == null) ? ResponseResult.INSTANCE.failure(new IllegalStateException("Applocking failed")) : responseResultSuccess;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            responseResult = (ResponseResult) obj;
            if (responseResult != null) {
            }
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "auth";
        this.eLbhX59K = MapsKt.mapOf(TuplesKt.to(p497q7.SFMiYa.OAUTH_LOGOUT, new MY3jR(null)), TuplesKt.to("getSsoToken", new C2035AAnYcst(null)), TuplesKt.to("appLock", new RFQ3AA8(null)));
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public String getDelegateKey() {
        return this.aXYSYCVY;
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public Map getMethodHandlers() {
        return this.eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.L$0 = platformContext;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ResponseResult responseResult;
            Context androidContext;
            Activity activity;
            ResponseResult responseResultSuccess;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException(UMYqOM.ojr);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PlatformContext platformContext = (PlatformContext) this.L$0;
                responseResult = null;
                if (platformContext != null) {
                    androidContext = platformContext.getAndroidContext();
                } else {
                    androidContext = null;
                }
                if (androidContext instanceof Activity) {
                    activity = (Activity) androidContext;
                } else {
                    activity = null;
                }
                if (activity != null) {
                    this.label = 1;
                    obj = net.one97.paytm.sprintSdk.RFQ3AA8.aXYSYCVY(activity, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (responseResult == null && (responseResultSuccess = ResponseResult.INSTANCE.success(responseResult)) != null) {
                    return responseResultSuccess;
                }
                return ResponseResult.INSTANCE.failure(new IllegalStateException("Logout failed"));
            }
            responseResult = (ResponseResult) obj;
            if (responseResult == null) {
            }
            return ResponseResult.INSTANCE.failure(new IllegalStateException("Logout failed"));
        }
    }
}
