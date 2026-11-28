package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Mck3C6 extends ContinuationImpl {
    public Object ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ ANa7XE xqdx76rP;
    public Rule yDLVZ;
    public Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mck3C6(ANa7XE aNa7XE, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.xqdx76rP = aNa7XE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.q1ORKN(null, null, this);
    }
}
