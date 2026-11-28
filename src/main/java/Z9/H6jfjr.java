package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H6jfjr extends SuspendLambda implements Function2 {
    public p349lb.MY3jR ihueSqAL;
    public final /* synthetic */ int jy5Wq;
    public int yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H6jfjr(int i10, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new H6jfjr(this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new H6jfjr(this.jy5Wq, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        p349lb.MY3jR mY3jR;
        int i10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.yDLVZ;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = MwFCYRl.ivfTYNl;
            int i12 = this.jy5Wq;
            this.ihueSqAL = mY3jR;
            this.zhrt = i12;
            this.yDLVZ = 1;
            if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i10 = i12;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.zhrt;
            mY3jR = this.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        try {
            try {
                NativeInteractor.INSTANCE.zq41vt(i10);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "DataHelper", e10.toString(), null, 4, null);
            }
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }
}
