package fe722t;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QwG7ExJ extends ContinuationImpl {
    public p349lb.MY3jR IIO011l0l1;
    public KPH7ZX6 IIllllIO;
    public Function2 O010OlO1O1;
    public RNKsLmd OI0Ol00lIIll;
    public /* synthetic */ Object OIII1llI0;
    public final /* synthetic */ RNKsLmd l01OO00l11l1;
    public int l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QwG7ExJ(RNKsLmd rNKsLmd, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l01OO00l11l1 = rNKsLmd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.OIII1llI0 = obj;
        this.l1IIOI011llI |= Integer.MIN_VALUE;
        return RNKsLmd.qLLw0g(this.l01OO00l11l1, null, this);
    }
}
