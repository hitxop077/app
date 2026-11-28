package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QeEV5ji extends ContinuationImpl {
    public p349lb.MY3jR ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ CPitRVD yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QeEV5ji(CPitRVD cPitRVD, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = cPitRVD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.zDWsfFRp(this);
    }
}
