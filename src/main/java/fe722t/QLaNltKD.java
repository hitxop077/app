package fe722t;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD extends ContinuationImpl {
    public int IIO011l0l1;
    public final /* synthetic */ GMtmhHQ O010OlO1O1;
    public /* synthetic */ Object OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(GMtmhHQ gMtmhHQ, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.O010OlO1O1 = gMtmhHQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.OI0Ol00lIIll = obj;
        this.IIO011l0l1 |= Integer.MIN_VALUE;
        return this.O010OlO1O1.uTIfLNK0(null, this);
    }
}
