package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XxnYoM8 extends ContinuationImpl {
    public ANa7XE ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ ANa7XE yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XxnYoM8(ANa7XE aNa7XE, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.jAM6dcNA(this);
    }
}
