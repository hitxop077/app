package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends ContinuationImpl {
    public p349lb.MY3jR ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ TEyEX yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(TEyEX tEyEX, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = tEyEX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.eLbhX59K(this);
    }
}
