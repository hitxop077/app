package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MkXy0K3 extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public int yDLVZ;
    public final /* synthetic */ ANa7XE zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MkXy0K3(ANa7XE aNa7XE, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zhrt = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.yDLVZ |= Integer.MIN_VALUE;
        return this.zhrt.rJCQt16(null, this);
    }
}
