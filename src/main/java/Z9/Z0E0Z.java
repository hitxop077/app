package Z9;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Z0E0Z extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0E0Z(Context context, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Z0E0Z z0e0z = new Z0E0Z(this.yDLVZ, continuation);
        z0e0z.zhrt = obj;
        return z0e0z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Z0E0Z z0e0z = new Z0E0Z(this.yDLVZ, (Continuation) obj2);
        z0e0z.zhrt = (kotlinx.coroutines.QLaNltKD) obj;
        return z0e0z.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM429constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.yDLVZ;
                Result.Companion companion = Result.INSTANCE;
                String str = XcQi3GR2.eszJ2B0a;
                this.ihueSqAL = 1;
                obj = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new GYgUjW6(context, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM429constructorimpl = Result.m429constructorimpl((String) obj);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            return null;
        }
        return objM429constructorimpl;
    }
}
