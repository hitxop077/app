package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public int yDLVZ;
    public final /* synthetic */ OTtpwH zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(OTtpwH oTtpwH, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zhrt = oTtpwH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.yDLVZ |= Integer.MIN_VALUE;
        return this.zhrt.aXYSYCVY(null, 0, this);
    }
}
