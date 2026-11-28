package Z9;

import android.content.Context;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class M9pTPo extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Response zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M9pTPo(Response response, Continuation continuation) {
        super(2, continuation);
        this.zhrt = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new M9pTPo(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new M9pTPo(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        this.zhrt.getVulnerabilityCode();
        this.zhrt.getRedirecturl();
        logUtil.getClass();
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Context contextYDLVZ = NVYHbAY.yDLVZ();
        String redirecturl = this.zhrt.getRedirecturl();
        Intrinsics.checkNotNull(redirecturl);
        ANa7XE.fJF5ikJ(contextYDLVZ, redirecturl);
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                Boxing.boxInt(stackTraceElement.getLineNumber());
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
        Context applicationContext = NVYHbAY.yDLVZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        nativeInteractor.dotoast496(applicationContext, nativeInteractor.ps(18));
        return Unit.INSTANCE;
    }
}
