package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Db8eU7XV extends ContinuationImpl {
    public CPitRVD ihueSqAL;
    public final /* synthetic */ CPitRVD jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Db8eU7XV(CPitRVD cPitRVD, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = cPitRVD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.dUI84(this);
    }
}
