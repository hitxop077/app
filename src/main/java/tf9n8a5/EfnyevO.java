package tf9n8a5;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EfnyevO extends SuspendLambda implements Function2 {
    public final /* synthetic */ Lambda ihueSqAL;
    public final /* synthetic */ Bu.CWlPQz9u zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EfnyevO(Function1 function1, Bu.CWlPQz9u cWlPQz9u, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = (Lambda) function1;
        this.zhrt = cWlPQz9u;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EfnyevO(this.ihueSqAL, this.zhrt, continuation);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new EfnyevO(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            this.ihueSqAL.invoke(this.zhrt);
        } catch (Throwable th2) {
            LogUtil.INSTANCE.error("InternetChecker", "listener failed: " + th2, th2 instanceof Exception ? th2 : null);
        }
        return Unit.INSTANCE;
    }
}
