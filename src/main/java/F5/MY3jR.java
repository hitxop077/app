package F5;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends SuspendLambda implements Function1 {
    public final /* synthetic */ HicDZW zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(HicDZW hicDZW, Continuation continuation) {
        super(1, continuation);
        this.zzzipaaa = hicDZW;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new MY3jR(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new MY3jR(this.zzzipaaa, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        H5.MY3jR mY3jR = (H5.MY3jR) this.zzzipaaa.zPJpxWz.getValue();
        return mY3jR != null ? mY3jR.eszJ2B0a() : new Pair(Boxing.boxBoolean(false), "other_instance_null");
    }
}
