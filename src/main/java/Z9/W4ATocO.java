package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W4ATocO extends ContinuationImpl {
    public String ihueSqAL;
    public final /* synthetic */ B7jyquGm jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public boolean zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W4ATocO(B7jyquGm b7jyquGm, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = b7jyquGm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.ivfTYNl(null, this);
    }
}
