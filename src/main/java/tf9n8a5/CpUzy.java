package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CpUzy extends ContinuationImpl {
    public int ihueSqAL;
    public int jy5Wq;
    public /* synthetic */ Object yDLVZ;
    public p349lb.MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpUzy(ContinuationImpl continuationImpl) {
        super(continuationImpl);
        CPitRVD cPitRVD = CPitRVD.eszJ2B0a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return CPitRVD.eszJ2B0a(0, this);
    }
}
