package Gq;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public int yDLVZ;
    public final /* synthetic */ MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(MY3jR mY3jR, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zhrt = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.yDLVZ |= Integer.MIN_VALUE;
        return this.zhrt.aXYSYCVY(null, this);
    }
}
