package xu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XbU7b extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ N1vNRFSd zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(N1vNRFSd n1vNRFSd, Continuation continuation) {
        super(2, continuation);
        this.zhrt = n1vNRFSd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        XbU7b xbU7b = new XbU7b(this.zhrt, continuation);
        xbU7b.ihueSqAL = obj;
        return xbU7b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        XbU7b xbU7b = new XbU7b(this.zhrt, (Continuation) obj2);
        xbU7b.ihueSqAL = (String) obj;
        return xbU7b.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer vulnerabilityCode;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        int iIndexOf = this.zhrt.fdmP9GD.indexOf((String) this.ihueSqAL);
        if (iIndexOf != -1 && (vulnerabilityCode = this.zhrt.vo5p9AUA.getVulnerabilityCode()) != null) {
            N1vNRFSd n1vNRFSd = this.zhrt;
            if (vulnerabilityCode.intValue() != 215) {
                n1vNRFSd.fdmP9GD.remove(iIndexOf);
                n1vNRFSd.notifyItemRemoved(iIndexOf);
            }
        }
        return Unit.INSTANCE;
    }
}
