package p704x5;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ p733y5.MY3jR zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(p733y5.MY3jR mY3jR, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MY3jR mY3jR = new MY3jR(this.zzzipaab, continuation);
        mY3jR.zzzipaaa = obj;
        return mY3jR;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MY3jR mY3jR = new MY3jR(this.zzzipaab, (Continuation) obj2);
        mY3jR.zzzipaaa = (List) obj;
        return mY3jR.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zzzipaab.eszJ2B0a((List) this.zzzipaaa);
    }
}
