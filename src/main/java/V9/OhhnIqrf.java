package V9;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class OhhnIqrf extends ContinuationImpl {
    public int g7XfShe;
    public AjKBk ihueSqAL;
    public Object jy5Wq;
    public final /* synthetic */ AjKBk qrcgs;
    public /* synthetic */ Object xqdx76rP;
    public Ref.LongRef yDLVZ;
    public List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OhhnIqrf(AjKBk ajKBk, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.qrcgs = ajKBk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.xqdx76rP = obj;
        this.g7XfShe |= Integer.MIN_VALUE;
        return this.qrcgs.eLbhX59K(this);
    }
}
