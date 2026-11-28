package V9;

import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa extends ContinuationImpl {
    public int g7XfShe;
    public AjKBk ihueSqAL;
    public p349lb.MY3jR jy5Wq;
    public final /* synthetic */ AjKBk qrcgs;
    public /* synthetic */ Object xqdx76rP;
    public ArrayList yDLVZ;
    public Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(AjKBk ajKBk, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.qrcgs = ajKBk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.xqdx76rP = obj;
        this.g7XfShe |= Integer.MIN_VALUE;
        return this.qrcgs.aXYSYCVY(null, this);
    }
}
