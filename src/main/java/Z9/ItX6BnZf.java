package Z9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf extends SuspendLambda implements Function2 {
    public final /* synthetic */ PYjlD ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(PYjlD pYjlD, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = pYjlD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ItX6BnZf(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ItX6BnZf(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.ihueSqAL.eLbhX59K.invoke("CALL_MONITOR", "Connected");
        Rule rule = this.ihueSqAL.oZ7qYn;
        if (rule != null) {
            this.ihueSqAL.eszJ2B0a.invoke(rule, "Active Voice Call Connected");
        }
        return Unit.INSTANCE;
    }
}
