package Gb;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends ContinuationImpl {
    public LksRT6 ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ LksRT6 xqdx76rP;
    public List yDLVZ;
    public Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(LksRT6 lksRT6, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.xqdx76rP = lksRT6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.eszJ2B0a(null, null, null, this);
    }
}
