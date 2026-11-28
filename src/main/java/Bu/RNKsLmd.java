package Bu;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RNKsLmd extends ContinuationImpl {
    public NVYHbAY ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ NVYHbAY yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNKsLmd(NVYHbAY nVYHbAY, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = nVYHbAY;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.ihueSqAL(this);
    }
}
