package fe722t;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EY5bX extends ContinuationImpl {
    public /* synthetic */ Object IIO011l0l1;
    public final /* synthetic */ GMtmhHQ IIllllIO;
    public p349lb.MY3jR O010OlO1O1;
    public Object OI0Ol00lIIll;
    public int OIII1llI0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY5bX(GMtmhHQ gMtmhHQ, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.IIllllIO = gMtmhHQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IIO011l0l1 = obj;
        this.OIII1llI0 |= Integer.MIN_VALUE;
        return this.IIllllIO.ivfTYNl(null, this);
    }
}
