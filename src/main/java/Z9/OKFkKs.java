package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class OKFkKs extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public int yDLVZ;
    public final /* synthetic */ B7jyquGm zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OKFkKs(B7jyquGm b7jyquGm, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zhrt = b7jyquGm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.yDLVZ |= Integer.MIN_VALUE;
        return this.zhrt.aXYSYCVY(null, this);
    }
}
