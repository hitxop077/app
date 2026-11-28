package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FjjWA4N extends ContinuationImpl {
    public CPitRVD ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ CPitRVD xqdx76rP;
    public long yDLVZ;
    public String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FjjWA4N(CPitRVD cPitRVD, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.xqdx76rP = cPitRVD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.eLbhX59K(null, this);
    }
}
