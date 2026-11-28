package Gb;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf extends ContinuationImpl {
    public LksRT6 ihueSqAL;
    public final /* synthetic */ LksRT6 jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(LksRT6 lksRT6, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = lksRT6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.aXYSYCVY(null, this);
    }
}
