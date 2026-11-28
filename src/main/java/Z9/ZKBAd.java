package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd extends ContinuationImpl {
    public Ncz6mJ ihueSqAL;
    public final /* synthetic */ Ncz6mJ jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZKBAd(Ncz6mJ ncz6mJ, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = ncz6mJ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.u4hrVG5i(null, this);
    }
}
