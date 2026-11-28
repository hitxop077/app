package Z9;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class F0vTb extends ContinuationImpl {
    public Rule ihueSqAL;
    public final /* synthetic */ PURLX jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public p349lb.MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0vTb(PURLX purlx, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = purlx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.zDWsfFRp(null, this);
    }
}
