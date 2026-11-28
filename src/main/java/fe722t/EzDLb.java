package fe722t;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EzDLb extends SuspendLambda implements Function2 {
    public /* synthetic */ Object OI0Ol00lIIll;

    public EzDLb(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EzDLb ezDLb = new EzDLb(continuation);
        ezDLb.OI0Ol00lIIll = obj;
        return ezDLb;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EzDLb ezDLb = new EzDLb((Continuation) obj2);
        ezDLb.OI0Ol00lIIll = (androidx.datastore.preferences.core.RFQ3AA8) obj;
        return ezDLb.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((androidx.datastore.preferences.core.RFQ3AA8) this.OI0Ol00lIIll).osx7Pl0E();
        return Unit.INSTANCE;
    }
}
