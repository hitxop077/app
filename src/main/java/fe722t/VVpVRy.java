package fe722t;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy extends SuspendLambda implements Function2 {
    public final /* synthetic */ RNKsLmd OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(RNKsLmd rNKsLmd, Continuation continuation) {
        super(2, continuation);
        this.OI0Ol00lIIll = rNKsLmd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VVpVRy(this.OI0Ol00lIIll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VVpVRy(this.OI0Ol00lIIll, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.OI0Ol00lIIll.oZ7qYn);
    }
}
