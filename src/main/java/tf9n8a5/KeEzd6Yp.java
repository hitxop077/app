package tf9n8a5;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class KeEzd6Yp extends ContinuationImpl {
    public String ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ H8UuVVi xqdx76rP;
    public String yDLVZ;
    public Object[] zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeEzd6Yp(H8UuVVi h8UuVVi, Continuation continuation) {
        super(continuation);
        this.xqdx76rP = h8UuVVi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.eszJ2B0a(null, null, null, this);
    }
}
