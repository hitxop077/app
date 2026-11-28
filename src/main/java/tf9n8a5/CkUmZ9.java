package tf9n8a5;

import android.content.Context;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CkUmZ9 extends ContinuationImpl {
    public Context ihueSqAL;
    public final /* synthetic */ O4Wup9pT jy5Wq;
    public int xqdx76rP;
    public /* synthetic */ Object yDLVZ;
    public p349lb.MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CkUmZ9(O4Wup9pT o4Wup9pT, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.jy5Wq = o4Wup9pT;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.xqdx76rP |= Integer.MIN_VALUE;
        return this.jy5Wq.aXYSYCVY(null, this);
    }
}
