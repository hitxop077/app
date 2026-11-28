package Bu;

import V9.AjKBk;
import V9.ZIAa4n;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class PGzD6265 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Response zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PGzD6265(Response response, Continuation continuation) {
        super(2, continuation);
        this.zhrt = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PGzD6265(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new PGzD6265(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEszJ2B0a;
        AjKBk ajKBk;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Response response = this.zhrt;
            String cachedB3 = NativeInteractor.INSTANCE.getCachedB3();
            this.ihueSqAL = 1;
            ZIAa4n zIAa4n = ZIAa4n.eLbhX59K;
            if (zIAa4n == null || (ajKBk = zIAa4n.eszJ2B0a) == null || (objEszJ2B0a = V9.U080F.eszJ2B0a(ajKBk, response, cachedB3, this)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objEszJ2B0a = Unit.INSTANCE;
            }
            if (objEszJ2B0a == coroutine_suspended) {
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
}
