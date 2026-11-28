package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI extends ContinuationImpl {
    public Object ihueSqAL;
    public final /* synthetic */ ANa7XE jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(ANa7XE aNa7XE, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.iH2Sq1o7(null, null, this);
    }
}
