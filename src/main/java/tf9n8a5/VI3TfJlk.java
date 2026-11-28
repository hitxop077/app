package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk extends ContinuationImpl {
    public IDClkQ0 ihueSqAL;
    public final /* synthetic */ CPitRVD jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public p349lb.MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(CPitRVD cPitRVD, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = cPitRVD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.ivfTYNl(null, this);
    }
}
